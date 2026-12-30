<?php
// Données des sous-menus, lues dans la base
require_once __DIR__ . '/connexion.php'; // fournit $pdo

$licences = $pdo->query(
    'SELECT idLicence, nomLicence FROM Licence ORDER BY idLicence'
)->fetchAll(PDO::FETCH_ASSOC);

// Catégories principales uniquement (sans catégorie parente)
$categories = $pdo->query(
    'SELECT idCategorie, nomCategorie FROM Categorie
     WHERE idCategorieParent IS NULL ORDER BY idCategorie'
)->fetchAll(PDO::FETCH_ASSOC);

$regroupements = $pdo->query(
    'SELECT idRegroupement, nomRegroupement FROM Regroupement ORDER BY idRegroupement'
)->fetchAll(PDO::FETCH_ASSOC);
?>
<!-- Barre de navigation -->
<nav class="navbar">
    <div class="container-fluid flex-column px-3">
        <!-- Radios cachés pour gérer l'ouverture/fermeture exclusive sans JavaScript -->
        <input type="radio" name="menu-toggle" id="menu-none" class="menu-radio" checked>
        <input type="radio" name="menu-toggle" id="menu-1" class="menu-radio">
        <input type="radio" name="menu-toggle" id="menu-2" class="menu-radio">
        <input type="radio" name="menu-toggle" id="menu-3" class="menu-radio">
        <input type="radio" name="menu-toggle" id="menu-4" class="menu-radio">

        <ul class="nav nav-links nav-justified">
            <li class="nav-item px-1">
                <a href="index.php">Accueil</a>
            </li>
            <li class="nav-item px-1 menu-item-1">
                <label for="menu-1" class="menu-trigger menu-open">Univers/licence</label>
                <label for="menu-none" class="menu-trigger menu-close">Univers/licence</label>
            </li>
            <li class="nav-item px-1 menu-item-2">
                <label for="menu-2" class="menu-trigger menu-open">Catégories</label>
                <label for="menu-none" class="menu-trigger menu-close">Catégories</label>
            </li>
            <li class="nav-item px-1 menu-item-3">
                <label for="menu-3" class="menu-trigger menu-open">Regroupements</label>
                <label for="menu-none" class="menu-trigger menu-close">Regroupements</label>
            </li>
            <li class="nav-item px-1 menu-item-4">
                <label for="menu-4" class="menu-trigger menu-open">Informations</label>
                <label for="menu-none" class="menu-trigger menu-close">Informations</label>
            </li>
        </ul>

        <div class="submenu-wrapper">
            <div class="submenu-content submenu-1">
                <?php foreach ($licences as $licence): ?>
                    <a href="licence.php?licence=<?= (int) $licence['idLicence'] ?>"><?= htmlspecialchars($licence['nomLicence']) ?></a>
                <?php endforeach; ?>
            </div>
            <div class="submenu-content submenu-2">
                <?php foreach ($categories as $categorie): ?>
                    <a href="produits.php?categorie=<?= (int) $categorie['idCategorie'] ?>"><?= htmlspecialchars($categorie['nomCategorie']) ?></a>
                <?php endforeach; ?>
            </div>
            <div class="submenu-content submenu-3">
                <?php foreach ($regroupements as $regroupement): ?>
                    <a href="regroupement.php?regroupement=<?= (int) $regroupement['idRegroupement'] ?>"><?= htmlspecialchars($regroupement['nomRegroupement']) ?></a>
                <?php endforeach; ?>
            </div>
            <div class="submenu-content submenu-4">
                <a href="menu4_1.php">Evènements</a>
                <a href="menu4_2.php">La boutique</a>
                <a href="menu4_3.php">Garantie</a>
                <a href="menu4_4.php">Mentions légales</a>
                <a href="menu4_5.php">Confidentialité</a>
                <a href="menu4_6.php">Contact</a>
            </div>
        </div>
    </div>
</nav>
