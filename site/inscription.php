<?php
require_once('./include/connexion.php');

$erreurs = [];
$succes = false;

// Valeurs du formulaire
$nom = '';
$prenom = '';
$email = '';
$tel = '';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $nom = trim($_POST['nom'] ?? '');
    $prenom = trim($_POST['prenom'] ?? '');
    $email = trim($_POST['email'] ?? '');
    $tel = trim($_POST['tel'] ?? '');
    $mdp = $_POST['mdp'] ?? '';
    $mdpConfirmation = $_POST['mdp_confirmation'] ?? '';

    // Vérifications
    if ($nom === '' || $prenom === '') {
        $erreurs[] = 'Le nom et le prénom sont obligatoires.';
    }
    if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
        $erreurs[] = "L'adresse mail n'est pas valide.";
    }
    if ($tel !== '' && !preg_match('/^[0-9]{10}$/', $tel)) {
        $erreurs[] = 'Le téléphone doit contenir 10 chiffres.';
    }
    if (strlen($mdp) < 12) {
        $erreurs[] = 'Le mot de passe doit contenir au moins 12 caractères.';
    }
    if ($mdp !== $mdpConfirmation) {
        $erreurs[] = 'Les deux mots de passe ne sont pas identiques.';
    }
    if (!isset($_POST['rgpd'])) {
        $erreurs[] = 'Vous devez accepter la politique de confidentialité.';
    }

    // Mail unique : on regarde s'il existe déjà en base
    if (empty($erreurs)) {
        $requete = $pdo->prepare('SELECT COUNT(*) FROM Client WHERE email = :email');
        $requete->execute(['email' => $email]);
        if ($requete->fetchColumn() > 0) {
            $erreurs[] = 'Un compte existe déjà avec cette adresse mail.';
        }
    }

    // Création du compte
    if (empty($erreurs)) {
    
        $idClient = $pdo->query('SELECT COALESCE(MAX(idClient), 0) + 1 FROM Client')->fetchColumn();

        $requete = $pdo->prepare(
            'INSERT INTO Client (idClient, nom, prenom, email, mdp, tel)
             VALUES (:id, :nom, :prenom, :email, :mdp, :tel)'
        );
        $requete->execute([
            'id' => $idClient,
            'nom' => $nom,
            'prenom' => $prenom,
            'email' => $email,
            'mdp' => password_hash($mdp, PASSWORD_DEFAULT),
            'tel' => $tel === '' ? null : $tel,
        ]);
        $succes = true;
    }
}
?>
<?php require_once('./include/head.php'); ?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4" style="max-width: 600px;">
        <h1 class="mb-4">Créer un compte</h1>

        <?php if ($succes): ?>
            <div class="alert alert-success">Votre compte a été créé. Vous pouvez maintenant vous connecter.</div>
        <?php else: ?>

            <?php if (!empty($erreurs)): ?>
                <div class="alert alert-danger">
                    <ul class="mb-0">
                        <?php foreach ($erreurs as $erreur): ?>
                            <li><?= htmlspecialchars($erreur) ?></li>
                        <?php endforeach; ?>
                    </ul>
                </div>
            <?php endif; ?>

            <form method="post" action="inscription.php">
                <div class="form-group">
                    <label for="nom">Nom</label>
                    <input type="text" class="form-control" id="nom" name="nom" maxlength="50" required value="<?= htmlspecialchars($nom) ?>">
                </div>
                <div class="form-group">
                    <label for="prenom">Prénom</label>
                    <input type="text" class="form-control" id="prenom" name="prenom" maxlength="50" required value="<?= htmlspecialchars($prenom) ?>">
                </div>
                <div class="form-group">
                    <label for="email">Adresse mail</label>
                    <input type="email" class="form-control" id="email" name="email" maxlength="100" required value="<?= htmlspecialchars($email) ?>">
                </div>
                <div class="form-group">
                    <label for="tel">Téléphone (facultatif)</label>
                    <input type="tel" class="form-control" id="tel" name="tel" maxlength="10" value="<?= htmlspecialchars($tel) ?>">
                </div>
                <div class="form-group">
                    <label for="mdp">Mot de passe (12 caractères minimum)</label>
                    <input type="password" class="form-control" id="mdp" name="mdp" minlength="12" required>
                </div>
                <div class="form-group">
                    <label for="mdp_confirmation">Confirmer le mot de passe</label>
                    <input type="password" class="form-control" id="mdp_confirmation" name="mdp_confirmation" minlength="12" required>
                </div>
                <div class="form-group form-check">
                    <input type="checkbox" class="form-check-input" id="rgpd" name="rgpd">
                    <label class="form-check-label" for="rgpd">J'accepte que mes données soient utilisées pour gérer mon compte et mes commandes (politique de confidentialité).</label>
                </div>
                <button type="submit" class="btn btn-primary">Créer mon compte</button>
            </form>

        <?php endif; ?>
    </main>

<?php require_once('./include/footer.php'); ?>