<?php
require_once('./include/connexion.php');
require_once('./include/auth.php');

exigerConnexion();          // redirige vers connexion.php si non connecté

$u = utilisateur();

// Nombre de commandes du client, donné par la procédure getNbCommandesClient
// (seulement pour un client : un employé n'a pas de commandes)
if (estClient()) {
    $requete = $pdo->prepare('CALL getNbCommandesClient(?, @nbCommandes)');
    $requete->execute([$u['id']]);
    $requete->closeCursor(); // termine le CALL pour pouvoir lancer la requête suivante
    $nbCommandes = (int) $pdo->query('SELECT @nbCommandes')->fetchColumn();
}
?>
<?php require_once('./include/head.php'); ?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4">
        <h1 class="mb-4">Mon compte</h1>
        <p>Bonjour <strong><?= htmlspecialchars($u['prenom'] . ' ' . $u['nom']) ?></strong>.</p>

        <?php if (estClient()): ?>
            <p>Identifiant : <?= htmlspecialchars($u['email']) ?></p>
            <p>Points de fidélité : <?= (int) $u['pointsFidelite'] ?></p>
            <p>Commandes passées : <?= $nbCommandes ?> · <a href="commandes.php">Voir mes commandes</a></p>            
            <p><a href="adresses.php">Gérer mes adresses de livraison</a></p>
        <?php else: ?>
            <p>Rôle : <?= htmlspecialchars($u['role']) ?></p>
        <?php endif; ?>

        <a href="deconnexion.php" class="btn btn-outline-secondary">Se déconnecter</a>
    </main>

<?php require_once('./include/footer.php'); ?>