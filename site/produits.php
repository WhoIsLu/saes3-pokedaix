
<?php require_once('./include/head.php'); ?>
<?php require_once('./include/connexion.php'); // fournit $pdo ?>
<?php
// Page des produits d'une catégorie : produits.php?categorie=1

$erreur = null;

if (!isset($_GET['categorie'])) {
    $erreur = 'Aucune catégorie choisie.';
} else {
    // On convertit en entier pour avoir un nombre
    $idCategorie = (int) $_GET['categorie'];

    // La catégorie elle-même (son nom et sa catégorie parente)
    $requete = $pdo->prepare('SELECT idCategorie, nomCategorie, idCategorieParent FROM Categorie WHERE idCategorie = ?');

    $requete->execute([$idCategorie]);

    $categorieAffichee = $requete->fetch(PDO::FETCH_ASSOC); // false si pas de catégorie trouvée

    if ($categorieAffichee === false) {
        $erreur = "Cette catégorie n'existe pas.";
    } else {
        // Les sous-catégories
        $requete = $pdo->prepare('SELECT idCategorie, nomCategorie FROM Categorie WHERE idCategorieParent = ? ORDER BY idCategorie');
        $requete->execute([$idCategorie]);
        $sousCategories = $requete->fetchAll(PDO::FETCH_ASSOC); //fetch_assoc : tableau associatif (nom de colonne => valeur)

        // Les produits de la catégorie et de ses sous-catégories,
        // avec le prix le plus bas de leurs déclinaisons
        $requete = $pdo->prepare(
            'SELECT p.idProduit, p.nomProduit, MIN(d.prix) AS prixMin
             FROM Produit p
             LEFT JOIN Declinaison d ON d.idProduit = p.idProduit
             WHERE p.idCategorie = ?
                OR p.idCategorie IN (SELECT idCategorie FROM Categorie WHERE idCategorieParent = ?)
             GROUP BY p.idProduit, p.nomProduit
             ORDER BY p.nomProduit'
        );
        $requete->execute([$idCategorie, $idCategorie]);
        $produits = $requete->fetchAll(PDO::FETCH_ASSOC);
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
            <h1>Catégorie introuvable</h1>
            <p><?php echo $erreur; ?></p>
        <?php } else { ?>
            <!-- bouton retour, seulement pour une sous-catégorie -->
            <?php if ($categorieAffichee['idCategorieParent'] !== null) { ?>
                <a class="btn btn-outline-secondary btn-sm mb-3" href="produits.php?categorie=<?php echo $categorieAffichee['idCategorieParent']; ?>">← Retour</a>
            <?php } ?>

            <h1><?php echo htmlspecialchars($categorieAffichee['nomCategorie']); ?></h1>

            <!-- sous-catégories -->
            <div class="mb-4">
                <?php foreach ($sousCategories as $sousCategorie) { ?>
                    <a class="btn btn-outline-secondary m-1" href="produits.php?categorie=<?php echo $sousCategorie['idCategorie']; ?>"><?php echo htmlspecialchars($sousCategorie['nomCategorie']); ?></a>
                <?php } ?>
            </div>

            <!-- produits -->
            <?php if (empty($produits)) { ?>
                <p>Aucun produit dans cette catégorie.</p>
            <?php } ?>

            <div class="row">
                <?php foreach ($produits as $produit) { ?>
                    <div class="col-md-3 mb-4">
                        <div class="card p-3 h-100">
                            <h5><?php echo htmlspecialchars($produit['nomProduit']); ?></h5>
                            <p>À partir de <?php echo $produit['prixMin']; ?> €</p>
                            <a href="ficheProduit.php?id=<?php echo $produit['idProduit']; ?>">Voir le produit</a>
                        </div>
                    </div>
                <?php } ?>
            </div>
        <?php } ?>
    </main>

<?php require_once('./include/footer.php'); ?>