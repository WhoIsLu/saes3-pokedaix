<?php
require_once('./include/connexion.php');
require_once('./include/auth.php');

exigerConnexion();          // redirige vers connexion.php si non connecté

$u = utilisateur();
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
            <p><a href="adresses.php">Gérer mes adresses de livraison</a></p>
        <?php else: ?>
            <p>Rôle : <?= htmlspecialchars($u['role']) ?></p>
        <?php endif; ?>

        <a href="deconnexion.php" class="btn btn-outline-secondary">Se déconnecter</a>
    </main>

<?php require_once('./include/footer.php'); ?>