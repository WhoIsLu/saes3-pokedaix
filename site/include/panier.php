<?php
// Fonctions du panier (US16 et US17)
// Le panier est gardé dans la session : $_SESSION['panier'][idDeclinaison] = quantité
require_once __DIR__ . '/auth.php';

// Nombre maximum d'exemplaires d'un même article pour un client
define('LIMITE_PAR_CLIENT', 5);

/**
 * Retourne le contenu du panier (idDeclinaison => quantité).
 */
function panier(): array
{
    return $_SESSION['panier'] ?? [];
}

/**
 * Retourne le stock disponible d'une déclinaison,
 * en appelant la procédure stockée getStockDeclinaison.
 */
function stockDisponible(PDO $pdo, int $idDeclinaison): int
{
    $requete = $pdo->prepare('CALL getStockDeclinaison(:id, @stock)');
    $requete->execute(['id' => $idDeclinaison]);
    $requete->closeCursor();

    return (int) $pdo->query('SELECT @stock')->fetchColumn();
}

/**
 * Vérifie qu'une quantité est autorisée pour une déclinaison.
 * Retourne null si elle est autorisée, sinon le message qui explique le blocage.
 */
function verifierQuantite(PDO $pdo, int $idDeclinaison, int $quantite): ?string
{
    if ($quantite < 1) {
        return 'La quantité doit être au moins de 1.';
    }
    if ($quantite > LIMITE_PAR_CLIENT) {
        return 'Vous ne pouvez pas prendre plus de ' . LIMITE_PAR_CLIENT . ' exemplaires d\'un même article.';
    }

    $stock = stockDisponible($pdo, $idDeclinaison);
    if ($stock === 0) {
        return 'Cet article est en rupture de stock.';
    }
    if ($quantite > $stock) {
        return 'Il ne reste que ' . $stock . ' exemplaire(s) en stock.';
    }

    return null;
}

/**
 * Texte qui décrit une déclinaison (langue, état, taille, couleur).
 */
function libelleDeclinaison(array $declinaison): string
{
    $morceaux = [];
    foreach (['langue', 'etat', 'taille', 'couleur'] as $champ) {
        if (!empty($declinaison[$champ])) {
            $morceaux[] = $declinaison[$champ];
        }
    }
    return empty($morceaux) ? 'Modèle unique' : implode(' - ', $morceaux);
}

/**
 * Affiche un prix au format français : 12,90 €
 */
function formaterPrix(float $prix): string
{
    return number_format($prix, 2, ',', ' ') . ' €';
}