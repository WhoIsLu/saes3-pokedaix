<?php require_once('./include/head.php'); ?>
<?php require_once('./include/connexion.php'); // fournit $pdo ?>
<?php
// Fiche d'un produit : ficheProduit.php?id=21

$erreur = null;

if (!isset($_GET['id'])) {
    $erreur = 'Aucun produit choisi.';
} else {
    $idProduit = (int) $_GET['id'];

    // Le produit, avec sa marque et sa catégorie
    // LEFT JOIN Carte : numéro et rareté valent NULL si ce n'est pas une carte
    $requete = $pdo->prepare(
        'SELECT p.*, m.nomMarque, c.nomCategorie, ca.numeroCarte, ca.rarete
         FROM Produit p
         JOIN Marque m ON m.idMarque = p.idMarque
         JOIN Categorie c ON c.idCategorie = p.idCategorie
         LEFT JOIN Carte ca ON ca.idProduit = p.idProduit
         WHERE p.idProduit = ?'
    );
    $requete->execute([$idProduit]);
    $produit = $requete->fetch(PDO::FETCH_ASSOC); // false si pas trouvé

    if ($produit === false) {
        $erreur = "Ce produit n'existe pas.";
    } else {
        // Les déclinaisons du produit (langue, état... chacune a son prix et son stock)
        $requete = $pdo->prepare('SELECT * FROM Declinaison WHERE idProduit = ? ORDER BY prix');
        $requete->execute([$idProduit]);
        $declinaisons = $requete->fetchAll(PDO::FETCH_ASSOC);

        // La déclinaison choisie : celle de l'URL (&decli=...), sinon la première
        $choisie = $declinaisons[0];
        foreach ($declinaisons as $declinaison) {
            if (isset($_GET['decli']) && $declinaison['idDeclinaison'] == $_GET['decli']) {
                $choisie = $declinaison;
            }
        }

        // Stock de la déclinaison choisie, donné par la procédure getStockDeclinaison
        // stock est une variable qui reçoit le résultat (paramètre OUT de la procédure)
        $requete = $pdo->prepare('CALL getStockDeclinaison(?, @stock)');
        $requete->execute([$choisie['idDeclinaison']]);
        $requete->closeCursor(); // termine le CALL pour pouvoir lancer la requête suivante
        $stock = (int) $pdo->query('SELECT @stock')->fetchColumn();

        // Quantité maximale qu'on peut ajouter : le stock, sans dépasser la limite par client
        // 5 : même valeur que LIMITE_PAR_CLIENT dans include/panier.php (changer les deux ensemble)
        $quantiteMax = min($stock, 5);

        // Les photos de la déclinaison choisie (recto / verso)
        $requete = $pdo->prepare('SELECT url FROM Photo WHERE idDeclinaison = ?');
        $requete->execute([$choisie['idDeclinaison']]);
        $photos = $requete->fetchAll(PDO::FETCH_ASSOC);

        // Les avis du produit
        $requete = $pdo->prepare('SELECT note, commentaire FROM Avis WHERE idProduit = ?');
        $requete->execute([$idProduit]);
        $avis = $requete->fetchAll(PDO::FETCH_ASSOC);

        // Note moyenne arrondie (0 s'il n'y a pas d'avis) : somme des notes / nombre d'avis
        $moyenne = empty($avis) ? 0 : (int) round(array_sum(array_column($avis, 'note')) / count($avis));

        // 4 autres produits de la même catégorie
        // + leur prix le plus bas et leur première photo (sous-requêtes : NULL s'il n'y en a pas)
        $requete = $pdo->prepare(
            'SELECT p.idProduit, p.nomProduit,
                    (SELECT MIN(d.prix) FROM Declinaison d WHERE d.idProduit = p.idProduit) AS prixMin,
                    (SELECT ph.url FROM Photo ph
                     JOIN Declinaison d ON d.idDeclinaison = ph.idDeclinaison
                     WHERE d.idProduit = p.idProduit
                     ORDER BY ph.idPhoto LIMIT 1) AS photo
             FROM Produit p
             WHERE p.idCategorie = ? AND p.idProduit <> ?
             LIMIT 4'
        );
        $requete->execute([$produit['idCategorie'], $idProduit]);
        $associes = $requete->fetchAll(PDO::FETCH_ASSOC);
    }
}
?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4">
        <?php if ($erreur !== null) { ?>
            <h1>Produit introuvable</h1>
            <p><?php echo $erreur; ?></p>
        <?php } else { ?>
            <!-- bouton retour : on revient à la page de la catégorie -->
             <a href="produits.php?categorie=<?php echo $produit['idCategorie']; ?>" class="btn btn-outline-secondary mb-3">
                ‹ Retour à <?php echo htmlspecialchars($produit['nomCategorie']); ?>
            </a>
            <div class="row">
                <!-- Colonne gauche : galerie photo (la grande photo + les miniatures) -->
                <div class="col-md-6 mb-4">
                    <?php if (!empty($photos)) { ?>
                        <!-- position-relative : les flèches et le compteur se placent par rapport à ce bloc -->
                        <div class="position-relative mb-2">
                            <img id="grandePhoto" src="<?php echo $photos[0]['url']; ?>" alt="photo du produit" class="fiche-photo w-100">

                            <?php if (count($photos) > 1) { ?>
                                <button type="button" class="fiche-fleche fiche-fleche-gauche" onclick="afficherPhoto(numero - 1)">‹</button>
                                <button type="button" class="fiche-fleche fiche-fleche-droite" onclick="afficherPhoto(numero + 1)">›</button>
                            <?php } ?>
                            <span id="compteur" class="fiche-compteur">1 / <?php echo count($photos); ?></span>
                        </div>

                        <!-- miniatures : un clic affiche la photo n°$i en grand ; la 1re est active au départ -->
                        <?php foreach ($photos as $i => $photo) { ?>
                            <img src="<?php echo $photo['url']; ?>" alt="miniature" onclick="afficherPhoto(<?php echo $i; ?>)"
                                 class="fiche-miniature <?php if ($i == 0) { echo 'active'; } ?>">
                        <?php } ?>

                        <script>
                            // liste des adresses des photos, donnée par PHP (json_encode la transforme en tableau JavaScript)
                            let photos = <?php echo json_encode(array_column($photos, 'url')); ?>;
                            let numero = 0; // numéro de la photo affichée en grand

                            function afficherPhoto(n) {
                                // le % fait tourner en boucle : après la dernière photo on revient à la première
                                numero = (n + photos.length) % photos.length;
                                document.getElementById('grandePhoto').src = photos[numero];
                                document.getElementById('compteur').textContent = (numero + 1) + ' / ' + photos.length;

                                // on entoure seulement la miniature de la photo affichée
                                let miniatures = document.querySelectorAll('.fiche-miniature');
                                for (let i = 0; i < miniatures.length; i++) {
                                    miniatures[i].classList.toggle('active', i == numero);
                                }
                            }
                        </script>
                    <?php } ?>
                </div>

                <!-- Colonne droite : titre, prix, infos, achat, description -->
                <div class="col-md-6">
                    <h2><?php echo htmlspecialchars($produit['nomProduit']); ?></h2>
                    <p class="h3 font-weight-bold m-0"><?php echo $choisie['prix']; ?> €</p>
                    <span class="badge badge-info"><?php echo htmlspecialchars($produit['nomCategorie']); ?></span>
                    <?php if ($stock === 0) { ?>
                        <span class="badge badge-danger">Rupture de stock</span>
                    <?php } elseif ($stock <= 3) { ?>
                        <span class="badge badge-warning">Plus que <?php echo $stock; ?> exemplaire(s)</span>
                    <?php } else { ?>
                        <span class="badge badge-success">En stock</span>
                    <?php } ?>

                    <!-- étoiles : str_repeat répète le caractère, ★ pleines puis ☆ vides jusqu'à 5 -->
                    <div class="text-warning"><?php echo str_repeat('★', $moyenne) . str_repeat('☆', 5 - $moyenne); ?> <small class="text-muted">(<?php echo count($avis); ?> avis)</small></div>

                    <!-- Infos clés : on n'affiche que celles qui existent -->
                    <ul class="small mt-3">
                        <li>Marque : <?php echo htmlspecialchars($produit['nomMarque']); ?></li>
                        <?php if ($produit['extension'] !== null) { ?><li>Extension : <?php echo htmlspecialchars($produit['extension']); ?></li><?php } ?>
                        <?php if ($produit['numeroCarte'] !== null) { ?><li>Numéro : <?php echo $produit['numeroCarte']; ?></li><?php } ?>
                        <?php if ($produit['rarete'] !== null) { ?><li>Rareté : <?php echo $produit['rarete']; ?></li><?php } ?>
                    </ul>

                    <!-- Choix de la déclinaison : la page se recharge avec &decli=... -->
                    <form method="GET" action="ficheProduit.php">
                        <input type="hidden" name="id" value="<?php echo $idProduit; ?>">
                        <select name="decli" class="form-control" onchange="this.form.submit()">
                            <?php foreach ($declinaisons as $declinaison) { ?>
                                <option value="<?php echo $declinaison['idDeclinaison']; ?>"
                                    <?php if ($declinaison['idDeclinaison'] == $choisie['idDeclinaison']) { echo 'selected'; } ?>>
                                    <?php echo $declinaison['langue'] . ' ' . $declinaison['etat'] . ' ' . $declinaison['taille'] . ' - ' . $declinaison['prix'] . ' €'; ?>
                                </option>
                            <?php } ?>
                        </select>
                    </form>

                    <!-- Message d'erreur laissé par ajoutPanier.php (stock insuffisant, limite...), affiché une seule fois -->
                    <?php if (isset($_SESSION['erreurPanier'])) { ?>
                        <div class="alert alert-danger mt-2"><?php echo htmlspecialchars($_SESSION['erreurPanier']); ?></div>
                        <?php unset($_SESSION['erreurPanier']); ?>
                    <?php } ?>

                    <?php if ($stock === 0) { ?>
                        <!-- Rupture de stock : bouton "Me prévenir", le message s'affiche en dessous au clic -->
                        <button type="button" class="btn btn-recherche btn-prevenir w-100 mt-2"
                                onclick="document.getElementById('messagePrevenir').classList.remove('d-none')">
                            Me prévenir
                        </button>
                        <p id="messagePrevenir" class="d-none text-success small mt-2 ml-0">Vous serez prévenu dès le retour en stock</p>
                    <?php } else { ?>
                        <!-- Ajout au panier : on envoie le produit, la déclinaison et la quantité à ajoutPanier.php -->
                        <form method="POST" action="ajoutPanier.php" class="d-flex mt-2">
                            <input type="hidden" name="idProduit" value="<?php echo $idProduit; ?>">
                            <input type="hidden" name="declinaison" value="<?php echo $choisie['idDeclinaison']; ?>">
                            <input type="number" name="quantite" value="1" min="1" max="<?php echo $quantiteMax; ?>" class="form-control w-25 mr-2">
                            <button type="submit" class="btn btn-recherche flex-grow-1">Ajouter au panier</button>
                        </form>
                    <?php } ?>

                    <p class="ml-0"><?php echo htmlspecialchars($produit['description']); ?></p>
                </div>
            </div>

            <h3 class="mt-4">Avis</h3>
            <?php foreach ($avis as $unAvis) { ?>
                <div class="card p-2 mb-2"><span class="text-warning"><?php echo str_repeat('★', $unAvis['note']) . str_repeat('☆', 5 - $unAvis['note']); ?></span><?php echo htmlspecialchars($unAvis['commentaire']); ?></div>
            <?php } ?>

            <!-- Produits associés : même affichage que produits.php -->
            <h3 class="mt-4">Produits associés</h3>
            <div class="row">
                <?php foreach ($associes as $associe) { ?>
                    <div class="col-md-3 mb-4">
                        <!-- toute la carte est cliquable : photo à gauche, nom et prix à droite -->
                        <a href="ficheProduit.php?id=<?php echo $associe['idProduit']; ?>" class="card associe-carte p-3 h-100 d-flex flex-row align-items-center">
                            <?php if ($associe['photo'] !== null) { ?>
                                <img src="<?php echo $associe['photo']; ?>" alt="photo du produit" class="associe-photo mr-3">
                            <?php } ?>
                            <div>
                                <h5 class="associe-nom"><?php echo htmlspecialchars($associe['nomProduit']); ?></h5>
                                <?php if ($associe['prixMin'] !== null) { ?>
                                    <p class="h5 font-weight-bold m-0"><?php echo $associe['prixMin']; ?> €</p>
                                <?php } ?>
                            </div>
                        </a>
                    </div>
                <?php } ?>
            </div>

        <?php } ?>
    </main>

<?php require_once('./include/footer.php'); ?>
