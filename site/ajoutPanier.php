<?php
// Traitement du formulaire « Ajouter au panier » (US16)
require_once('./include/connexion.php');
require_once('./include/panier.php');

$idProduit = (int) ($_POST['idProduit'] ?? 0);
$idDeclinaison = (int) ($_POST['declinaison'] ?? 0);
$quantite = (int) ($_POST['quantite'] ?? 1);

// Page sans formulaire : retour à l'accueil
if ($_SERVER['REQUEST_METHOD'] !== 'POST' || $idProduit === 0) {
    header('Location: index.php');
    exit;
}

// La déclinaison choisie doit appartenir à ce produit
$requete = $pdo->prepare('SELECT COUNT(*) FROM Declinaison WHERE idDeclinaison = :idD AND idProduit = :idP');
$requete->execute(['idD' => $idDeclinaison, 'idP' => $idProduit]);

if ($requete->fetchColumn() == 0) {
    $erreur = 'Veuillez choisir une déclinaison avant d\'ajouter au panier.';
} else {
    // On additionne avec ce qui est déjà dans le panier
    $dejaDansPanier = panier()[$idDeclinaison] ?? 0;
    $erreur = verifierQuantite($pdo, $idDeclinaison, $dejaDansPanier + $quantite) ?? '';

    if ($erreur !== '' && $dejaDansPanier > 0) {
        $erreur .= ' Vous en avez déjà ' . $dejaDansPanier . ' dans votre panier.';
    }
}

if ($erreur === '') {
    $_SESSION['panier'][$idDeclinaison] = $dejaDansPanier + $quantite;
    header('Location: panier.php?ajout=1');
} else {
    // Retour à la fiche produit avec le message d'erreur
    $_SESSION['erreurPanier'] = $erreur;
    header('Location: ficheProduit.php?id=' . $idProduit);
}
exit;