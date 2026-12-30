<?php require_once('./include/head.php'); ?>
<?php require_once('./include/connexion.php'); // connexion à la BDD ?>

<?php

$erreur = null;


if (!isset($_GET['categorie'])){

    $erreur = "Aucune catégorie choisie.";

}else{

    //on récupère l'id de la catégorie
    $idCategorie = (int)$_GET['categorie'];

    // On récupère la catégorie sélectionnée
    $requete = $pdo->prepare("SELECT idCategorie, nomCategorie, idCategorieParent FROM Categorie WHERE idCategorie = ?");
    $requete->execute([$idCategorie]);

    $categorieAffichee = $requete->fetch(PDO::FETCH_ASSOC);

    if (!$categorieAffichee) {
        $erreur = "Cette catégorie n'existe pas.";
    } else{
        // Récupération des sous catégories
        $requete = $pdo->prepare("SELECT idCategorie, nomCategorie FROM Categorie WHERE idCategorieParent = ? ORDER BY idCategorie");
        $requete->execute([$idCategorie]);
        $sousCategories = $requete->fetchAll(PDO::FETCH_ASSOC);

        // Produits de la catégorie
        $requete = $pdo->prepare( "SELECT p.idProduit, p.nomProduit, MIN(d.prix) AS prixMin, MIN(d.prixSolde) AS prixSolde, SUM(d.stock) AS stockTotal,
            (SELECT ph.url FROM Photo ph JOIN Declinaison d2 ON d2.idDeclinaison = ph.idDeclinaison WHERE d2.idProduit = p.idProduit
            ORDER BY ph.idPhoto LIMIT 1) AS photo FROM Produit p LEFT JOIN Declinaison d ON d.idProduit = p.idProduit
            WHERE p.idCategorie = ? OR p.idCategorie IN ( SELECT idCategorie FROM Categorie WHERE idCategorieParent = ?)

            GROUP BY p.idProduit, p.nomProduit

            ORDER BY p.nomProduit"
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

    <?php if ($categorieAffichee['idCategorieParent'] !== null) { ?>
        <a href="produits.php?categorie=<?php echo $categorieAffichee['idCategorieParent']; ?>"
           class="btn btn-outline-secondary btn-sm mb-3">Retour</a>
    <?php } ?>

    <h1><?php echo htmlspecialchars($categorieAffichee['nomCategorie']); ?></h1>

    <!-- Affichage des sous-catégories -->
    <div class="mb-4">

        <?php foreach ($sousCategories as $sousCategorie) { ?>

            <a href="produits.php?categorie=<?php echo $sousCategorie['idCategorie']; ?>"
               class="btn btn-outline-secondary m-1">
                <?php echo htmlspecialchars($sousCategorie['nomCategorie']); ?>
            </a>

        <?php } ?>

    </div>

    <?php if (empty($produits)) { ?>
        <p>Aucun produit dans cette catégorie.</p>
    <?php } ?>


    <!-- Liste des produits -->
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