<?php require_once('./include/head.php'); ?> 
<?php require_once('./include/connexion.php'); ?> 
<?php


// $_GET (PHP) contient les paramètres de l'URL. isset() (PHP) vérifie que "q" existe.
// trim() (PHP) enlève les espaces au début et à la fin.
if (isset($_GET['q'])) {
    $motCle = trim($_GET['q']);
} else {
    $motCle = '';
}

// $produits : liste vide, remplie seulement si on a un mot-clé
$produits = [];

if ($motCle !== '') {
    $motif = '%' . $motCle . '%'; // 

    
    // JOIN : on relie chaque produit à sa catégorie, pour pouvoir chercher aussi dans le nom de la catégorie
    // LEFT JOIN Declinaison + MIN(d.prix) : le prix le plus bas parmi les déclinaisons du produit
    // GROUP BY : une seule ligne par produit 
    $requete = $pdo->prepare('SELECT p.idProduit, p.nomProduit, c.nomCategorie, MIN(d.prix) AS prixMin FROM Produit p JOIN Categorie c ON c.idCategorie = p.idCategorie
         LEFT JOIN Declinaison d ON d.idProduit = p.idProduit
         WHERE p.nomProduit LIKE ? OR p.description LIKE ? OR c.nomCategorie LIKE ?
         GROUP BY p.idProduit, p.nomProduit, c.nomCategorie
         ORDER BY p.nomProduit'
    );

    $requete->execute([$motif, $motif, $motif]);

   
    // chaque ligne est un tableau rangé par nom de colonne
    $produits = $requete->fetchAll(PDO::FETCH_ASSOC);
}
?>

<body>
    <div class="sticky-top"> 
        <?php require_once('./include/header.php'); ?> 
        <?php require_once('./include/menu.php'); ?> 
    </div>

    <main class="container my-4"> 

        <?php if ($motCle === '') { ?> <!-- rien de tapé dans la barre -->
            <h1>Recherche</h1>
            <p>Saisis un mot-clé dans la barre de recherche.</p>

        <?php } else { ?>
    
            <h1>Résultats pour « <?php echo htmlspecialchars($motCle); ?> »</h1>

            <!--nombre d'éléments dans la liste -->
            <p><?php echo count($produits); ?> produit(s) trouvé(s)</p>

            <!-- vrai si la liste est vide -->
            <?php if (empty($produits)) { ?>
                <p>Aucun produit ne correspond à ta recherche.</p>
            <?php } ?>

            <div class="row"> 
                <!-- chaque produit trouvé -->
                <?php foreach ($produits as $produit) { ?>
                    <div class="col-md-3 mb-4"> 
                        <div class="card p-3 h-100"> 
                            <h5><?php echo htmlspecialchars($produit['nomProduit']); ?></h5> <!-- nomProduit : colonne de notre table Produit -->
                            <p><?php echo htmlspecialchars($produit['nomCategorie']); ?></p> <!-- nomCategorie : colonne de notre table Categorie -->
                            <p>À partir de <?php echo $produit['prixMin']; ?> €</p> 
                            <!-- lien vers notre page ficheProduit.php, avec l'id du produit dans l'URL -->
                            <a href="ficheProduit.php?id=<?php echo $produit['idProduit']; ?>">Voir le produit</a>
                        </div>
                    </div>
                <?php } ?>
            </div>
        <?php } ?>
    </main>

<?php require_once('./include/footer.php'); ?> 
