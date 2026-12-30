<?php
// US12 : consulter l'historique et le statut de mes commandes
// commandes.php        : liste des commandes du client connecté
// commandes.php?id=3   : détail de la commande n°3
require_once('./include/connexion.php');
require_once('./include/auth.php');
require_once('./include/panier.php'); // pour formaterPrix() et libelleDeclinaison()

exigerConnexion(); // redirige vers connexion.php si personne n'est connecté

// Texte et couleur (badge Bootstrap) de chaque statut
$statuts = [
    'EN_ATTENTE_PAIEMENT' => ['En attente de paiement', 'warning'],
    'PAYEE'               => ['Payée', 'info'],
    'EN_PREPARATION'      => ['En préparation', 'primary'],
    'EXPEDIEE'            => ['Expédiée', 'secondary'],
    'LIVREE'              => ['Livrée', 'success'],
    'ANNULEE'             => ['Annulée', 'danger'],
];

$idClient = utilisateur()['id'];
$commandes = [];
$detail = null;    // la commande dont on affiche le détail
$lignes = [];      // ses articles

if (estClient()) {
    // Nombre de commandes, donné par la procédure stockée de Lucie
    $requete = $pdo->prepare('CALL getNbCommandesClient(?, @nbCommandes)');
    $requete->execute([$idClient]);
    $requete->closeCursor();
    $nbCommandes = (int) $pdo->query('SELECT @nbCommandes')->fetchColumn();

    // Toutes les commandes du client, de la plus récente à la plus ancienne
    $requete = $pdo->prepare(
        'SELECT c.idCommande, c.dateCommande, c.statut, c.montantTotal, c.fraisLivraison,
                c.numeroSuivi, m.libelle AS modeLivraison
         FROM Commande c
         JOIN ModeLivraison m ON m.idModeLivraison = c.idModeLivraison
         WHERE c.idClient = ?
         ORDER BY c.dateCommande DESC, c.idCommande DESC'
    );
    $requete->execute([$idClient]);
    $commandes = $requete->fetchAll(PDO::FETCH_ASSOC);

    // Détail d'une commande : on vérifie qu'elle appartient bien au client connecté
    if (isset($_GET['id'])) {
        foreach ($commandes as $commande) {
            if ($commande['idCommande'] == $_GET['id']) {
                $detail = $commande;
            }
        }

        if ($detail) {
            $requete = $pdo->prepare(
                'SELECT p.idProduit, p.nomProduit, d.langue, d.etat, d.taille, d.couleur,
                        l.quantite, l.prixUnitaire
                 FROM LigneCommande l
                 JOIN Declinaison d ON d.idDeclinaison = l.idDeclinaison
                 JOIN Produit p ON p.idProduit = d.idProduit
                 WHERE l.idCommande = ?'
            );
            $requete->execute([$detail['idCommande']]);
            $lignes = $requete->fetchAll(PDO::FETCH_ASSOC);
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

    <main class="container my-4">
        <h1 class="mb-4">Mes commandes</h1>

        <?php if (!estClient()): ?>
            <div class="alert alert-info">L'historique des commandes est réservé aux clients.</div>

        <?php elseif ($nbCommandes === 0): ?>
            <p>Vous n'avez encore passé aucune commande.</p>

        <?php else: ?>
            <p>Vous avez passé <?= $nbCommandes ?> commande(s). Cliquez sur une commande pour voir son détail.</p>

            <table class="table table-hover">
                <thead>
                    <tr>
                        <th>N°</th>
                        <th>Date</th>
                        <th>Statut</th>
                        <th>Livraison</th>
                        <th>Montant</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($commandes as $commande): ?>
                        <?php $statut = $statuts[$commande['statut']]; ?>
                        <tr>
                            <td><a href="commandes.php?id=<?= (int) $commande['idCommande'] ?>">Commande n°<?= (int) $commande['idCommande'] ?></a></td>
                            <td><?= date('d/m/Y', strtotime($commande['dateCommande'])) ?></td>
                            <td><span class="badge badge-<?= $statut[1] ?>"><?= $statut[0] ?></span></td>
                            <td><?= htmlspecialchars($commande['modeLivraison']) ?></td>
                            <td><?= formaterPrix($commande['montantTotal']) ?></td>
                        </tr>
                    <?php endforeach; ?>
                </tbody>
            </table>

            <?php if (isset($_GET['id']) && !$detail): ?>
                <div class="alert alert-warning">Cette commande n'existe pas dans votre historique.</div>
            <?php endif; ?>

            <?php if ($detail): ?>
                <h2 class="h4 mt-4">Détail de la commande n°<?= (int) $detail['idCommande'] ?></h2>
                <p>
                    Passée le <?= date('d/m/Y', strtotime($detail['dateCommande'])) ?>
                    · <?= htmlspecialchars($detail['modeLivraison']) ?>
                    <?php if ($detail['numeroSuivi']): ?>
                        · N° de suivi : <?= htmlspecialchars($detail['numeroSuivi']) ?>
                    <?php endif; ?>
                </p>

                <table class="table">
                    <thead>
                        <tr>
                            <th>Article</th>
                            <th>Prix unitaire</th>
                            <th>Quantité</th>
                            <th>Sous-total</th>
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
                                <td><?= (int) $ligne['quantite'] ?></td>
                                <td><?= formaterPrix($ligne['prixUnitaire'] * $ligne['quantite']) ?></td>
                            </tr>
                        <?php endforeach; ?>
                    </tbody>
                </table>

                <p class="text-right">
                    Frais de livraison : <?= formaterPrix($detail['fraisLivraison']) ?><br>
                    <strong>Total : <?= formaterPrix($detail['montantTotal']) ?></strong>
                </p>
            <?php endif; ?>
        <?php endif; ?>
    </main>

<?php require_once('./include/footer.php'); ?>