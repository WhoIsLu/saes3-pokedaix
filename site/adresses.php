<?php
// adresses.php
require_once('./include/connexion.php'); // $pdo
require_once('./include/auth.php');

exigerConnexion();

// Seuls les clients ont des adresses de livraison
if (!estClient()) {
    header('Location: compte.php');
    exit;
}

$idClient = (int) utilisateur()['id'];

// Jeton CSRF
if (empty($_SESSION['csrf_adresses'])) {
    $_SESSION['csrf_adresses'] = bin2hex(random_bytes(32));
}
$csrf = $_SESSION['csrf_adresses'];

// Message affiché une seule fois après redirection 
$message = $_SESSION['flash_adresses'] ?? '';
unset($_SESSION['flash_adresses']);

$erreurs = [];

// Valeurs du formulaire
$idEdition = 0; // 0 = ajout, sinon identifiant de l'adresse en cours de modification
$rue = '';
$codePostal = '';
$ville = '';

/**
 * Valide les champs d'une adresse et retourne la liste des erreurs.
 */
function validerAdresse(string $rue, string $codePostal, string $ville): array
{
    $erreurs = [];
    if ($rue === '' || strlen($rue) > 100) {
        $erreurs[] = 'La rue est obligatoire (100 caractères maximum).';
    }
    if (!preg_match('/^[0-9]{5}$/', $codePostal)) {
        $erreurs[] = 'Le code postal doit contenir 5 chiffres.';
    }
    if ($ville === '' || strlen($ville) > 50) {
        $erreurs[] = 'La ville est obligatoire (50 caractères maximum).';
    }
    return $erreurs;
}

// Traitement des formulaires (POST)
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $action = $_POST['action'] ?? '';
    $idPost = (int) ($_POST['idAdresse'] ?? 0);

    if (!hash_equals($csrf, (string) ($_POST['csrf'] ?? ''))) {
        http_response_code(403);
        $erreurs[] = 'Requête invalide. Merci de recharger la page et de réessayer.';
    } elseif ($action === 'ajouter' || $action === 'modifier') {
        $rue        = trim($_POST['rue'] ?? '');
        $codePostal = trim($_POST['codePostal'] ?? '');
        $ville      = trim($_POST['ville'] ?? '');
        $idEdition  = $action === 'modifier' ? $idPost : 0;

        $erreurs = validerAdresse($rue, $codePostal, $ville);

        if (empty($erreurs)) {
            try {
                if ($action === 'ajouter') {
                    // Même méthode que pour les clients : prochain identifiant libre
                    $pdo->beginTransaction();
                    $nouvelId = (int) $pdo->query('SELECT COALESCE(MAX(idAdresse), 0) + 1 FROM Adresse')->fetchColumn();
                    $requete = $pdo->prepare(
                        'INSERT INTO Adresse (idAdresse, rue, codePostal, ville, idClient)
                         VALUES (:id, :rue, :cp, :ville, :client)'
                    );
                    $requete->execute([
                        'id'     => $nouvelId,
                        'rue'    => $rue,
                        'cp'     => $codePostal,
                        'ville'  => $ville,
                        'client' => $idClient,
                    ]);
                    $pdo->commit();
                    $_SESSION['flash_adresses'] = 'Adresse ajoutée.';
                } else {
                    // Le AND idClient garantit qu'on ne modifie que ses propres adresses
                    $requete = $pdo->prepare(
                        'UPDATE Adresse SET rue = :rue, codePostal = :cp, ville = :ville
                         WHERE idAdresse = :id AND idClient = :client'
                    );
                    $requete->execute([
                        'rue'    => $rue,
                        'cp'     => $codePostal,
                        'ville'  => $ville,
                        'id'     => $idPost,
                        'client' => $idClient,
                    ]);
                    $_SESSION['flash_adresses'] = 'Adresse modifiée.';
                }
                header('Location: adresses.php');
                exit;
            } catch (PDOException $e) {
                if ($pdo->inTransaction()) {
                    $pdo->rollBack();
                }
                $erreurs[] = "Une erreur est survenue, l'adresse n'a pas été enregistrée.";
            }
        }
    } elseif ($action === 'supprimer') {
        try {
            $requete = $pdo->prepare('DELETE FROM Adresse WHERE idAdresse = :id AND idClient = :client');
            $requete->execute(['id' => $idPost, 'client' => $idClient]);
            $_SESSION['flash_adresses'] = $requete->rowCount() > 0 ? 'Adresse supprimée.' : "Cette adresse n'existe pas.";
            header('Location: adresses.php');
            exit;
        } catch (PDOException $e) {
            // Clé étrangère : l'adresse est rattachée à une commande existante
            if ($e->getCode() === '23000') {
                $erreurs[] = 'Cette adresse ne peut pas être supprimée car elle est utilisée par une commande.';
            } else {
                $erreurs[] = "Une erreur est survenue, l'adresse n'a pas été supprimée.";
            }
        }
    }
}

// Passage en mode modification (adresses.php?modifier=ID)
if ($_SERVER['REQUEST_METHOD'] === 'GET' && isset($_GET['modifier'])) {
    $requete = $pdo->prepare(
        'SELECT idAdresse, rue, codePostal, ville FROM Adresse WHERE idAdresse = :id AND idClient = :client'
    );
    $requete->execute(['id' => (int) $_GET['modifier'], 'client' => $idClient]);
    $aModifier = $requete->fetch(PDO::FETCH_ASSOC);

    if ($aModifier === false) {
        $erreurs[] = "Cette adresse n'existe pas.";
    } else {
        $idEdition  = (int) $aModifier['idAdresse'];
        $rue        = $aModifier['rue'];
        $codePostal = $aModifier['codePostal'];
        $ville      = $aModifier['ville'];
    }
}

//Liste des adresses du client
$requete = $pdo->prepare(
    'SELECT idAdresse, rue, codePostal, ville FROM Adresse WHERE idClient = :client ORDER BY idAdresse'
);
$requete->execute(['client' => $idClient]);
$adresses = $requete->fetchAll(PDO::FETCH_ASSOC);
?>
<?php require_once('./include/head.php'); ?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4" style="max-width: 700px;">
        <a class="btn btn-outline-secondary btn-sm mb-3" href="compte.php">← Mon compte</a>
        <h1 class="mb-4">Mes adresses de livraison</h1>

        <?php if ($message !== ''): ?>
            <div class="alert alert-success" role="alert"><?= htmlspecialchars($message) ?></div>
        <?php endif; ?>

        <?php if (!empty($erreurs)): ?>
            <div class="alert alert-danger" role="alert">
                <ul class="mb-0">
                    <?php foreach ($erreurs as $erreur): ?>
                        <li><?= htmlspecialchars($erreur) ?></li>
                    <?php endforeach; ?>
                </ul>
            </div>
        <?php endif; ?>

        <!-- Liste des adresses existantes -->
        <?php if (!empty($adresses)): ?>
            <div class="mb-4">
                <?php foreach ($adresses as $adresse): ?>
                    <div class="card p-3 mb-2<?= (int) $adresse['idAdresse'] === $idEdition ? ' border-primary' : '' ?>">
                        <div class="d-flex justify-content-between align-items-center flex-wrap">
                            <div class="mr-3">
                                <strong><?= htmlspecialchars($adresse['rue']) ?></strong><br>
                                <?= htmlspecialchars($adresse['codePostal']) ?> <?= htmlspecialchars($adresse['ville']) ?>
                            </div>
                            <div class="d-flex">
                                <a class="btn btn-outline-primary btn-sm mr-2"
                                   href="adresses.php?modifier=<?= (int) $adresse['idAdresse'] ?>">Modifier</a>
                                <form method="post" action="adresses.php" class="mb-0"
                                      onsubmit="return confirm('Supprimer cette adresse ?');">
                                    <input type="hidden" name="csrf" value="<?= htmlspecialchars($csrf) ?>">
                                    <input type="hidden" name="action" value="supprimer">
                                    <input type="hidden" name="idAdresse" value="<?= (int) $adresse['idAdresse'] ?>">
                                    <button type="submit" class="btn btn-outline-danger btn-sm">Supprimer</button>
                                </form>
                            </div>
                        </div>
                    </div>
                <?php endforeach; ?>
            </div>
        <?php endif; ?>

        <!-- Formulaire d'ajout / de modification -->
        <h2 class="h4 mb-3"><?= $idEdition > 0 ? 'Modifier l\'adresse' : 'Ajouter une adresse' ?></h2>

        <form method="post" action="adresses.php" novalidate>
            <input type="hidden" name="csrf" value="<?= htmlspecialchars($csrf) ?>">
            <input type="hidden" name="action" value="<?= $idEdition > 0 ? 'modifier' : 'ajouter' ?>">
            <?php if ($idEdition > 0): ?>
                <input type="hidden" name="idAdresse" value="<?= $idEdition ?>">
            <?php endif; ?>

            <div class="form-group">
                <label for="rue">Rue</label>
                <input type="text" class="form-control" id="rue" name="rue" maxlength="100" required
                       autocomplete="street-address" value="<?= htmlspecialchars($rue) ?>">
            </div>
            <div class="form-row">
                <div class="form-group col-md-4">
                    <label for="codePostal">Code postal</label>
                    <input type="text" class="form-control" id="codePostal" name="codePostal" maxlength="5"
                           inputmode="numeric" pattern="[0-9]{5}" required autocomplete="postal-code"
                           value="<?= htmlspecialchars($codePostal) ?>">
                </div>
                <div class="form-group col-md-8">
                    <label for="ville">Ville</label>
                    <input type="text" class="form-control" id="ville" name="ville" maxlength="50" required
                           autocomplete="address-level2" value="<?= htmlspecialchars($ville) ?>">
                </div>
            </div>

            <button type="submit" class="btn btn-primary">
                <?= $idEdition > 0 ? 'Enregistrer les modifications' : 'Ajouter l\'adresse' ?>
            </button>
            <?php if ($idEdition > 0): ?>
                <a class="btn btn-outline-secondary" href="adresses.php">Annuler</a>
            <?php endif; ?>
        </form>
    </main>

<?php require_once('./include/footer.php'); ?>