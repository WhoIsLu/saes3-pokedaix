<?php

// --- Session ---------------------------------------------------------
if (session_status() === PHP_SESSION_NONE) {
    session_set_cookie_params([
        'lifetime' => 0,
        'path'     => '/',
        'httponly' => true,       // inaccessible en JavaScript
        'samesite' => 'Lax',
        // 'secure' => true,      // à activer quand le site sera en HTTPS
    ]);
    session_start();
}

// --- Constantes ------------------------------------------------------
define('MAX_TENTATIVES', 5);      // blocage après 5 échecs
define('DUREE_BLOCAGE',  900);    // 15 minutes
define('COOKIE_PATH',    '/');
define('COOKIE_IDENT',   'pokedaix_identifiant'); // "se souvenir de moi"
define('COOKIE_BLOC',    'pokedaix_block');       // date de fin de blocage

// =====================================================================
//  Utilisateur connecté
// =====================================================================

function utilisateur(): ?array
{
    return $_SESSION['utilisateur'] ?? null;
}

function estConnecte(): bool
{
    return isset($_SESSION['utilisateur']);
}

function estClient(): bool
{
    return (utilisateur()['type'] ?? '') === 'client';
}

function estEmploye(): bool
{
    return (utilisateur()['type'] ?? '') === 'employe';
}

function estGerant(): bool
{
    return estEmploye() && (utilisateur()['role'] ?? '') === 'GERANT';
}

function estVendeur(): bool
{
    return estEmploye() && (utilisateur()['role'] ?? '') === 'VENDEUR';
}

/**
 * Redirige vers la page de connexion si l'utilisateur n'est pas connecté.
 */
function exigerConnexion(): void
{
    if (!estConnecte()) {
        $retour = urlencode($_SERVER['REQUEST_URI'] ?? 'index.php');
        header('Location: connexion.php?retour=' . $retour);
        exit;
    }
}

/**
 * Exige un des rôles donnés (CLIENT, GERANT, VENDEUR).
 * Redirection si l'accès est refusé.
 */
function exigerRole(array $roles): void
{
    exigerConnexion();
    if (!in_array(utilisateur()['role'] ?? '', $roles, true)) {
        header('Location: index.php?erreur=acces_refuse');
        exit;
    }
}

//  Mots de passe
function estHash(string $mdp): bool
{
    return strpos($mdp, '$2y$') === 0
        || strpos($mdp, '$2a$') === 0
        || strpos($mdp, '$2b$') === 0
        || strpos($mdp, '$argon2') === 0;
}

/**
 * Vérifie un mot de passe.
 * Gère aussi les mots de passe en clair des données de test
 * (ils sont re-hachés automatiquement à la connexion suivante).
 */
function verifierMotDePasse(string $saisi, string $stocke): bool
{
    if (estHash($stocke)) {
        return password_verify($saisi, $stocke);
    }
    return hash_equals($stocke, $saisi);
}

/**
 * Re-hache un mot de passe resté en clair après une connexion réussie.
 */
function mettreAJourHashSiBesoin(PDO $pdo, string $table, string $cle, int $id, string $mdp, string $stocke): void
{
    if (estHash($stocke)) {
        return;
    }
    $req = $pdo->prepare("UPDATE $table SET mdp = :mdp WHERE $cle = :id");
    $req->execute([
        'mdp' => password_hash($mdp, PASSWORD_DEFAULT),
        'id'  => $id,
    ]);
}

// =====================================================================
//  Authentification (client OU employé)
// =====================================================================

/**
 * @return array|null  Tableau utilisateur si succès, null sinon.
 */
function authentifier(PDO $pdo, string $identifiant, string $mdp): ?array
{
    // 1) Employé : identifié par son login
    $req = $pdo->prepare(
        'SELECT idEmploye, nom, prenom, mdp, login, role
         FROM Employe WHERE login = :identifiant'
    );
    $req->execute(['identifiant' => $identifiant]);
    $employe = $req->fetch(PDO::FETCH_ASSOC);

    if ($employe && verifierMotDePasse($mdp, $employe['mdp'])) {
        mettreAJourHashSiBesoin($pdo, 'Employe', 'idEmploye', (int) $employe['idEmploye'], $mdp, $employe['mdp']);
        return [
            'id'          => (int) $employe['idEmploye'],
            'type'        => 'employe',
            'role'        => $employe['role'],         // GERANT ou VENDEUR
            'nom'         => $employe['nom'],
            'prenom'      => $employe['prenom'],
            'identifiant' => $employe['login'],
        ];
    }

    // 2) Client : identifié par son adresse mail
    $req = $pdo->prepare(
        'SELECT idClient, nom, prenom, email, mdp, pointsFidelite
         FROM Client WHERE email = :identifiant'
    );
    $req->execute(['identifiant' => $identifiant]);
    $client = $req->fetch(PDO::FETCH_ASSOC);

    if ($client && verifierMotDePasse($mdp, $client['mdp'])) {
        mettreAJourHashSiBesoin($pdo, 'Client', 'idClient', (int) $client['idClient'], $mdp, $client['mdp']);
        return [
            'id'             => (int) $client['idClient'],
            'type'           => 'client',
            'role'           => 'CLIENT',
            'nom'            => $client['nom'],
            'prenom'         => $client['prenom'],
            'identifiant'    => $client['email'],
            'email'          => $client['email'],
            'pointsFidelite' => (int) $client['pointsFidelite'],
        ];
    }

    return null;
}

// =====================================================================
//  Blocage temporaire (US10)
// =====================================================================

function lireTentatives(): array
{
    $etat = ['tentatives' => 0, 'bloque_jusqua' => 0];

    if (isset($_SESSION['login_attempts']) && is_array($_SESSION['login_attempts'])) {
        $etat = array_merge($etat, $_SESSION['login_attempts']);
    }

    // Le cookie permet de conserver le blocage même si la session est fermée
    if (isset($_COOKIE[COOKIE_BLOC])) {
        $fin = (int) $_COOKIE[COOKIE_BLOC];
        if ($fin > $etat['bloque_jusqua']) {
            $etat['bloque_jusqua'] = $fin;
        }
    }

    return $etat;
}

/**
 * Secondes de blocage restantes (0 si pas bloqué).
 */
function secondesDeBlocage(): int
{
    $restant = lireTentatives()['bloque_jusqua'] - time();
    return $restant > 0 ? $restant : 0;
}

function enregistrerEchec(): void
{
    $etat = lireTentatives();

    // La fenêtre de blocage est terminée : on repart à zéro
    if ($etat['bloque_jusqua'] > 0 && $etat['bloque_jusqua'] <= time()) {
        $etat = ['tentatives' => 0, 'bloque_jusqua' => 0];
    }

    $etat['tentatives']++;

    if ($etat['tentatives'] >= MAX_TENTATIVES) {
        $etat['bloque_jusqua'] = time() + DUREE_BLOCAGE;
        $etat['tentatives']    = 0;
    }

    $_SESSION['login_attempts'] = $etat;

    if ($etat['bloque_jusqua'] > 0) {
        setcookie(COOKIE_BLOC, (string) $etat['bloque_jusqua'], [
            'expires'  => $etat['bloque_jusqua'],
            'path'     => COOKIE_PATH,
            'httponly' => true,
            'samesite' => 'Lax',
        ]);
    }
}

function reinitialiserTentatives(): void
{
    unset($_SESSION['login_attempts']);
    setcookie(COOKIE_BLOC, '', [
        'expires'  => time() - 3600,
        'path'     => COOKIE_PATH,
        'httponly' => true,
        'samesite' => 'Lax',
    ]);
}

// =====================================================================
//  Divers
// =====================================================================

/**
 * Vérifie qu'une URL de retour reste interne au site (anti open-redirect).
 */
function estCheminInterne(string $chemin): bool
{
    if ($chemin === '') {
        return false;
    }
    if (strpos($chemin, '://') !== false) {
        return false;
    }
    if (strpos($chemin, '//') === 0) {
        return false;
    }
    if (strpos($chemin, '\\') !== false) {
        return false;
    }
    return (bool) preg_match('#^[A-Za-z0-9._/?=&%\-]+$#', $chemin);
}