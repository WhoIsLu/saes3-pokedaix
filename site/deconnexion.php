<?php
require_once('./include/auth.php');

// Vide la session
$_SESSION = [];

// Supprime le cookie de session
if (ini_get('session.use_cookies')) {
    $params = session_get_cookie_params();
    setcookie(session_name(), '', [
        'expires'  => time() - 42000,
        'path'     => $params['path'],
        'domain'   => $params['domain'],
        'secure'   => $params['secure'],
        'httponly' => $params['httponly'],
        'samesite' => 'Lax',
    ]);
}

session_destroy();

// Le cookie « se souvenir de moi » peut rester : il ne contient que l'identifiant
header('Location: index.php');
exit;