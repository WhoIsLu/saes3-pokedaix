<?php require_once('./include/head.php'); ?>
<?php require_once('./include/connexion.php');  ?>

<?php

$erreur = null;

if (!isset($_GET['licence'])){

    $erreur = "Aucune licence choisie.";

}else{


    //on récupère l'id de la licence
    $idLicence = (int)$_GET['licence'];

    // On récupère la licence sélectionnée
    $requete = $pdo->prepare("SELECT idLicence, nomLicence FROM Licence WHERE idLicence = ?");
    $requete->execute([$idLicence]);

    $licenceAffichee = $requete->fetch(PDO::FETCH_ASSOC);

    if (!$licenceAffichee) {
        $erreur = "Cette licence n'existe pas.";
    } else{
        // On récupère les produits de la licence
        $requete = $pdo->prepare("SELECT p.idProduit, p.nomProduit, MIN(d.prix) AS prixMin, MIN(d.prixSolde) AS prixSolde, SUM(d.stock) AS stockTotal,
            (SELECT ph.url FROM Photo ph JOIN Declinaison d2 ON d2.idDeclinaison = ph.idDeclinaison WHERE d2.idProduit = p.idProduit
            ORDER BY ph.idPhoto LIMIT 1) AS photo FROM Produit p
            LEFT JOIN Declinaison d ON d.idProduit = p.idProduit
            WHERE p.idLicence = ?

            GROUP BY p.idProduit, p.nomProduit

            ORDER BY p.nomProduit"
        );

        $requete->execute([$idLicence]);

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

    <h1>Licence introuvable</h1>
    <p><?php echo $erreur; ?></p>

<?php } else { ?>

    <h1><?php echo htmlspecialchars($licenceAffichee['nomLicence']); ?></h1>

    <!-- Liste des produits -->
    <?php if (empty($produits)) { ?>
        <p>Aucun produit pour cette licence.</p>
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