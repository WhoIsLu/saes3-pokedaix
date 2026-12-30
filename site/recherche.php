<?php require_once('./include/head.php'); ?>
<?php require_once('./include/connexion.php'); ?>

<?php

if (isset($_GET['q'])) {

    // On récupère le mot clé et on supprime les espaces au début et à la fin
    $motCle = trim($_GET['q']);


}else{

    // Si aucun mot clé n'est fourni, on initialise la variable à une chaîne vide
    $motCle = '';
}

$produits = [];

if ($motCle !== '') {

    //peu importe ce qu'il y a avant ou après le mot clé, on le prend en compte
    $motif = '%' . $motCle . '%';

    // On recherche dans le nom du produit, sa description et sa catégorie
    $requete = $pdo->prepare("SELECT p.idProduit, p.nomProduit, c.nomCategorie, MIN(d.prix) AS prixMin, MIN(d.prixSolde) AS prixSolde, SUM(d.stock) AS stockTotal,
        (SELECT ph.url FROM Photo ph JOIN Declinaison d2 ON d2.idDeclinaison = ph.idDeclinaison WHERE d2.idProduit = p.idProduit
        ORDER BY ph.idPhoto LIMIT 1) AS photo FROM Produit p JOIN Categorie c ON c.idCategorie = p.idCategorie
        LEFT JOIN Declinaison d ON d.idProduit = p.idProduit
        WHERE p.nomProduit LIKE ? OR p.description LIKE ? OR c.nomCategorie LIKE ?

        GROUP BY p.idProduit, p.nomProduit, c.nomCategorie

        ORDER BY p.nomProduit"
    );

    $requete->execute([$motif, $motif, $motif]);

    // On récupère les résultats
    $produits = $requete->fetchAll(PDO::FETCH_ASSOC);
}

?>

<body>

<div class="sticky-top">
    <?php require_once('./include/header.php'); ?>
    <?php require_once('./include/menu.php'); ?>
</div>


<main class="container my-4">

    <?php if ($motCle === '') { ?>

        <h1>Recherche</h1>
        <p>Saisis un mot-clé dans la barre de recherche.</p>

    <?php } else { ?>

        <h1>Résultats pour « <?php echo htmlspecialchars($motCle); ?> »</h1>

        <p><?php echo count($produits); ?> produit(s) trouvé(s)</p>

        <?php if (empty($produits)) { ?>
            <p>Aucun produit ne correspond à ta recherche.</p>
        <?php } ?>


        <div class="row">

            <?php foreach ($produits as $produit) { ?>

                <div class="col-md-3 mb-4">
                    <div class="card p-3 h-100">

                        <h5><?php echo htmlspecialchars($produit['nomProduit']); ?></h5>

                        <?php if ($produit['photo'] !== null) { ?>
                            <img class="img-fluid mb-2"
                                 src="<?php echo $produit['photo']; ?>"
                                 alt="photo du produit">
                        <?php } ?>

                        <p><?php echo htmlspecialchars($produit['nomCategorie']); ?></p>
                        <p>À partir de
                            <?php if ($produit['prixSolde'] !== null) { ?>
                                <del class="text-muted text-nowrap"><?php echo $produit['prixMin']; ?> €</del>
                                <strong class="text-danger text-nowrap"><?php echo $produit['prixSolde']; ?> €</strong>
                            <?php } else { ?>
                                <?php echo $produit['prixMin']; ?> €
                            <?php } ?>
                        </p>

                        <?php
                        if ($produit['stockTotal'] == 0) {
                        ?>
                            <a class="btn btn-danger"
                               href="ficheProduit.php?id=<?php echo $produit['idProduit']; ?>">
                                Rupture de stock
                            </a>
                        <?php
                        } else {
                        ?>
                            <a href="ficheProduit.php?id=<?php echo $produit['idProduit']; ?>">
                                Voir le produit
                            </a>
                        <?php } ?>

                    </div>
                </div>

            <?php } ?>

        </div>

    <?php } ?>

</main>

<?php require_once('./include/footer.php'); ?>