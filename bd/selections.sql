-- =====================================================================
-- Pokéd'Aix - Affichage du contenu des tables
-- SAE S3.01 - Groupe 1B4
-- =====================================================================

USE pokedaix;

-- 1. Catalogue
SELECT * FROM Licence;
SELECT * FROM Marque;
SELECT * FROM Categorie;
SELECT * FROM Regroupement;
SELECT * FROM Produit;
SELECT * FROM Carte;
SELECT * FROM ProduitDerive;
SELECT * FROM Declinaison;
SELECT * FROM Photo;
SELECT * FROM Regrouper;
SELECT * FROM Apparenter;
SELECT * FROM Composer;

-- 2. Clients
SELECT * FROM Client;
SELECT * FROM Adresse;
SELECT * FROM CarteBancaire;
SELECT * FROM Favoris;

-- 3. Commandes
SELECT * FROM ModeLivraison;
SELECT * FROM Commande;
SELECT * FROM LigneCommande;
SELECT * FROM Reglement;

-- 4. Avis
SELECT * FROM Avis;
SELECT * FROM PhotoAvis;

-- 5. Boutique et stock interne
SELECT * FROM Employe;
SELECT * FROM Fournisseur;
SELECT * FROM Reception;
SELECT * FROM Inventaire;
SELECT * FROM VenteBoutique;