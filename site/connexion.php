<?php
// connexion.php — page de connexion (clients et employés)
require_once('./include/connexion.php'); // $pdo
require_once('./include/auth.php');

// Déjà connecté : on repart vers l'accueil
if (estConnecte()) {
    header('Location: index.php');
    exit;
}

$erreur          = '';
$identifiant     = $_COOKIE[COOKIE_IDENT] ?? '';
$souvenir        = isset($_COOKIE[COOKIE_IDENT]);
$retour          = $_GET['retour'] ?? ($_POST['retour'] ?? 'index.php');
if (!estCheminInterne($retour)) {
    $retour = 'index.php';
}

$secondesBlocage = secondesDeBlocage();

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $identifiant = trim($_POST['identifiant'] ?? '');
    $mdp         = (string) ($_POST['mdp'] ?? '');
    $souvenir    = isset($_POST['souvenir']);

    if ($secondesBlocage > 0) {
        // Blocage encore actif : on refuse même si le mot de passe est bon
        $erreur = 'Trop de tentatives échouées. Réessayez dans '
                . (int) ceil($secondesBlocage / 60) . ' minute(s).';
    } elseif ($identifiant === '' || $mdp === '') {
        $erreur = 'Merci de renseigner votre identifiant et votre mot de passe.';
    } else {
        try {
            $resultat = authentifier($pdo, $identifiant, $mdp);
        } catch (PDOException $e) {
            $resultat = null;
            $erreur   = 'Une erreur est survenue. Merci de réessayer plus tard.';
        }

        if ($resultat !== null) {
            // Connexion réussie
            reinitialiserTentatives();
            session_regenerate_id(true);          // anti fixation de session
            $_SESSION['utilisateur'] = $resultat;

            // Cookie « se souvenir de moi » : on ne stocke QUE l'identifiant
            if ($souvenir) {
                setcookie(COOKIE_IDENT, $identifiant, [
                    'expires'  => time() + 30 * 24 * 3600,
                    'path'     => COOKIE_PATH,
                    'httponly' => true,
                    'samesite' => 'Lax',
                ]);
            } else {
                setcookie(COOKIE_IDENT, '', [
                    'expires'  => time() - 3600,
                    'path'     => COOKIE_PATH,
                    'httponly' => true,
                    'samesite' => 'Lax',
                ]);
            }

            header('Location: ' . $retour);
            exit;
        }

        if ($erreur === '') {
            enregistrerEchec();
            $secondesBlocage = secondesDeBlocage();

            if ($secondesBlocage > 0) {
                $erreur = 'Trop de tentatives échouées. Compte bloqué pendant '
                        . (int) ceil($secondesBlocage / 60) . ' minute(s).';
            } else {
                // Message volontairement générique (US10)
                $erreur = 'Identifiant ou mot de passe incorrect.';
            }
        }
    }
}
?>
<?php require_once('./include/head.php'); ?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4" style="max-width: 480px;">
        <h1 class="mb-4 text-center">Connexion</h1>

        <?php if ($erreur !== ''): ?>
            <div class="alert alert-danger" role="alert">
                <?= htmlspecialchars($erreur) ?>
            </div>
        <?php endif; ?>

        <?php if ($secondesBlocage > 0): ?>
            <div class="alert alert-warning" role="alert">
                Pour votre sécurité, les tentatives de connexion sont temporairement bloquées.
            </div>
        <?php endif; ?>

        <form method="post" action="connexion.php" novalidate>
            <input type="hidden" name="retour" value="<?= htmlspecialchars($retour) ?>">

            <div class="form-group">
                <label for="identifiant">Adresse mail ou identifiant</label>
                <input type="text" class="form-control" id="identifiant" name="identifiant"
                       autocomplete="username" required
                       value="<?= htmlspecialchars($identifiant) ?>">
            </div>

            <div class="form-group">
                <label for="mdp">Mot de passe</label>
                <input type="password" class="form-control" id="mdp" name="mdp"
                       autocomplete="current-password" required>
            </div>

            <div class="form-group form-check">
                <input type="checkbox" class="form-check-input" id="souvenir" name="souvenir"
                       <?= $souvenir ? 'checked' : '' ?>>
                <label class="form-check-label" for="souvenir">Se souvenir de moi</label>
            </div>

            <button type="submit" class="btn btn-primary btn-block" <?= $secondesBlocage > 0 ? 'disabled' : '' ?>>
                Se connecter
            </button>
        </form>

        <p class="text-center mt-4 mb-0">
            Pas encore de compte client ?
            <a href="inscription.php">Créer un compte</a>
        </p>
    </main>

<?php require_once('./include/footer.php'); ?>