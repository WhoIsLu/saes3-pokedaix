<?php
// Connexion à la base pokedaix avec PDO
$hote = 'localhost';
$base = 'pokedaix';
$utilisateur = 'root';
$motDePasse = 'root';

try {
    $pdo = new PDO("mysql:host=$hote;dbname=$base;charset=utf8mb4", $utilisateur, $motDePasse);
    // En cas d'erreur SQL, PDO lève une exception
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
} catch (PDOException $e) {
    die('Connexion à la base impossible.');
}