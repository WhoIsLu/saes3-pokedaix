<?php
// Formulaire « Ajouter au panier » (US16), à inclure dans la fiche produit :
//   $idProduit = (int) $_GET['id'];
//   require './include/formAjoutPanier.php';
require_once __DIR__ . '/panier.php';

$requete = $pdo->prepare(
    'SELECT idDeclinaison, prix, prixSolde, stock, langue, etat, taille, couleur
     FROM Declinaison
     WHERE idProduit = :id
     ORDER BY idDeclinaison'
);
$requete->execute(['id' => $idProduit]);
$declinaisonsPanier = $requete->fetchAll(PDO::FETCH_ASSOC);

// Message d'erreur laissé par ajoutPanier.php
$erreurPanier = $_SESSION['erreurPanier'] ?? '';
unset($_SESSION['erreurPanier']);
?>
<?php if ($erreurPanier !== ''): ?>
    <div class="alert alert-danger"><?= htmlspecialchars($erreurPanier) ?></div>
<?php endif; ?>

<?php if (empty($declinaisonsPanier)): ?>
    <div class="alert alert-warning">Ce produit n'est pas disponible à la vente.</div>
<?php else: ?>
    <form method="post" action="ajoutPanier.php">
        <input type="hidden" name="idProduit" value="<?= (int) $idProduit ?>">

        <?php if (count($declinaisonsPanier) === 1): ?>
            <!-- Une seule déclinaison : pas de choix à faire -->
            <?php $d = $declinaisonsPanier[0]; ?>
            <input type="hidden" name="declinaison" value="<?= (int) $d['idDeclinaison'] ?>">
            <p>
                <?= htmlspecialchars(libelleDeclinaison($d)) ?> :
                <strong><?= formaterPrix($d['prixSolde'] ?? $d['prix']) ?></strong>
                <?php if ((int) $d['stock'] === 0): ?>(rupture de stock)<?php endif; ?>
            </p>
        <?php else: ?>
            <!-- Plusieurs déclinaisons : le client doit en choisir une -->
            <div class="form-group">
                <label for="declinaison">Choisissez une déclinaison</label>
                <select class="form-control" id="declinaison" name="declinaison" required>
                    <option value="">-- Choisir --</option>
                    <?php foreach ($declinaisonsPanier as $d): ?>
                        <option value="<?= (int) $d['idDeclinaison'] ?>" <?= (int) $d['stock'] === 0 ? 'disabled' : '' ?>>
                            <?= htmlspecialchars(libelleDeclinaison($d)) ?> :
                            <?= formaterPrix($d['prixSolde'] ?? $d['prix']) ?>
                            <?= (int) $d['stock'] === 0 ? '(rupture de stock)' : '' ?>
                        </option>
                    <?php endforeach; ?>
                </select>
            </div>
        <?php endif; ?>

        <div class="form-group">
            <label for="quantite">Quantité</label>
            <input type="number" class="form-control" id="quantite" name="quantite"
                   min="1" max="<?= LIMITE_PAR_CLIENT ?>" value="1" required style="max-width: 120px;">
        </div>

        <button type="submit" class="btn btn-primary">Ajouter au panier</button>
    </form>
<?php endif; ?>