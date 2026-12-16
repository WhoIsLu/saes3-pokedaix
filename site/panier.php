<?php
require_once('./include/connexion.php');
require_once('./include/panier.php');

$erreur = '';
$message = '';

if (isset($_GET['ajout'])) {
    $message = 'L\'article a été ajouté à votre panier.';
}

// Modification d'une quantité ou retrait d'un article (US17)
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $idDeclinaison = (int) ($_POST['id'] ?? 0);
    $action = $_POST['action'] ?? '';

    if (isset(panier()[$idDeclinaison])) {
        if ($action === 'retirer') {
            unset($_SESSION['panier'][$idDeclinaison]);
            $message = 'L\'article a été retiré de votre panier.';
        } elseif ($action === 'modifier') {
            $quantite = (int) ($_POST['quantite'] ?? 0);
            $erreur = verifierQuantite($pdo, $idDeclinaison, $quantite) ?? '';

            if ($erreur === '') {
                $_SESSION['panier'][$idDeclinaison] = $quantite;
                $message = 'La quantité a été mise à jour.';
            }
        }
    }
}

// Lignes du panier, avec les informations de chaque déclinaison
$requete = $pdo->prepare(
    'SELECT d.idDeclinaison, d.prix, d.prixSolde, d.langue, d.etat, d.taille, d.couleur,
            p.idProduit, p.nomProduit
     FROM Declinaison d
     JOIN Produit p ON p.idProduit = d.idProduit
     WHERE d.idDeclinaison = :id'
);

$lignes = [];
$total = 0;
foreach (panier() as $idDeclinaison => $quantite) {
    $requete->execute(['id' => $idDeclinaison]);
    $ligne = $requete->fetch(PDO::FETCH_ASSOC);
    if ($ligne) {
        $ligne['quantite'] = $quantite;
        $ligne['prixUnitaire'] = (float) ($ligne['prixSolde'] ?? $ligne['prix']);
        $ligne['sousTotal'] = $ligne['prixUnitaire'] * $quantite;
        $total += $ligne['sousTotal'];
        $lignes[] = $ligne;
    }
}
?>
<?php require_once('./include/head.php'); ?>

<body>
    <div class="sticky-top">
        <?php require_once('./include/header.php'); ?>
        <?php require_once('./include/menu.php'); ?>
    </div>

    <main class="container my-4">
        <h1 class="mb-4">Mon panier</h1>

        <?php if ($message !== ''): ?>
            <div class="alert alert-success"><?= htmlspecialchars($message) ?></div>
        <?php endif; ?>
        <?php if ($erreur !== ''): ?>
            <div class="alert alert-danger"><?= htmlspecialchars($erreur) ?></div>
        <?php endif; ?>

        <?php if (empty($lignes)): ?>
            <p>Votre panier est vide.</p>
        <?php else: ?>
            <table class="table">
                <thead>
                    <tr>
                        <th>Article</th>
                        <th>Prix unitaire</th>
                        <th>Quantité</th>
                        <th>Sous-total</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($lignes as $ligne): ?>
                        <tr>
                            <td>
                                <a href="ficheProduit.php?id=<?= (int) $ligne['idProduit'] ?>"><?= htmlspecialchars($ligne['nomProduit']) ?></a><br>
                                <small><?= htmlspecialchars(libelleDeclinaison($ligne)) ?></small>
                            </td>
                            <td><?= formaterPrix($ligne['prixUnitaire']) ?></td>
                            <td>
                                <form method="post" action="panier.php" class="form-inline">
                                    <input type="hidden" name="id" value="<?= (int) $ligne['idDeclinaison'] ?>">
                                    <input type="hidden" name="action" value="modifier">
                                    <input type="number" class="form-control form-control-sm mr-2" name="quantite"
                                           min="1" value="<?= (int) $ligne['quantite'] ?>" style="width: 80px;">
                                    <button type="submit" class="btn btn-sm btn-outline-primary">Modifier</button>
                                </form>
                            </td>
                            <td><?= formaterPrix($ligne['sousTotal']) ?></td>
                            <td>
                                <form method="post" action="panier.php">
                                    <input type="hidden" name="id" value="<?= (int) $ligne['idDeclinaison'] ?>">
                                    <input type="hidden" name="action" value="retirer">
                                    <button type="submit" class="btn btn-sm btn-outline-danger">Retirer</button>
                                </form>
                            </td>
                        </tr>
                    <?php endforeach; ?>
                </tbody>
            </table>

            <p class="text-right h5">Total : <?= formaterPrix($total) ?></p>
        <?php endif; ?>
    </main>

<?php require_once('./include/footer.php'); ?>