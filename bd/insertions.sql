-- SAE S3.01 - Pokéd'Aix : insertions

-- La majorité des insertions sont générées par IA par soucis de rapidité.
-- Les insertions faites à la main sont les licences, une partie des marques, les catégories, une partie des regroupements et un ou deux clients
-- Les lignes de commande sont insérées avant les commandes, et les clients après
-- (pour que montantTotal et pointsFidelite soient calculés par SQL) :
-- les clés étrangères sont désactivées le temps du script.
SET FOREIGN_KEY_CHECKS = 0;

-- Licences
INSERT INTO Licence (idLicence, nomLicence) VALUES
(1, 'Pokémon'),
(2, 'One Piece'),
(3, 'Lorcana'),
(4, 'Magic'),
(5, 'Yu-Gi-Oh');

-- Marques
INSERT INTO Marque (idMarque, nomMarque) VALUES
(1,  'The Pokémon Company'),
(2,  'Bandai'),
(3,  'Ravensburger'),
(4,  'Wizards of the Coast'),
(5,  'Konami'),
(6,  'Ultra Pro'),
(7,  'Dragon Shield'),
(8,  'Gamegenic'),
(9,  'Jazwares'),
(10, 'Pokéd''Aix Créations'),
(11, 'Atelier Sainte-Victoire');

-- Catégories
INSERT INTO Categorie (idCategorie, nomCategorie, idCategorieParent) VALUES
(1, 'Produits scellés', NULL),
(2, 'Cartes à l''unité', NULL),
(3, 'Accessoires', NULL),
(4, 'Produits dérivés', NULL),
(5, 'Lots', NULL);

-- Sous-catégories
INSERT INTO Categorie (idCategorie, nomCategorie, idCategorieParent) VALUES
(6,  'Boosters', 1),
(7,  'Displays', 1),
(8,  'Coffrets Dresseur d''Élite (ETB)', 1),
(9,  'Coffrets collection', 1),
(10, 'Decks préconstruits', 1),
(11, 'Tins', 1),
(12, 'Communes et peu communes', 2),
(13, 'Rares', 2),
(14, 'Ultra-rares et illustrations alternatives', 2),
(15, 'Cartes gradées', 2),
(16, 'Protège-cartes', 3),
(17, 'Classeurs', 3),
(18, 'Deck box', 3),
(19, 'Tapis de jeu', 3),
(20, 'Toploaders et protections rigides', 3),
(21, 'Dés et marqueurs', 3),
(22, 'Peluches', 4),
(23, 'Figurines', 4),
(24, 'Textile', 4),
(25, 'Goodies', 4),
(26, 'Packs et kits', 5);

-- Regroupements
INSERT INTO Regroupement (idRegroupement, nomRegroupement) VALUES
(1, 'Nouveautés'),
(2, 'À paraître'),
(3, 'Meilleures ventes'),
(4, 'Soldes'),
(5, 'Made in France'),
(6, 'Coups de cœur de la boutique'),
(7, 'Spécial 30 ans'),
(8, 'Idées cadeaux');

-- Produits : 56 au total
-- extension : NULL pour les accessoires, les dérivés et les lots
-- scelle    : 1 pour les produits scellés, 0 sinon

-- Produits scellés (1 à 12)
INSERT INTO Produit (idProduit, nomProduit, description, extension, scelle, idMarque, idCategorie, idLicence) VALUES
(1,  'Booster Flammes Provençales', 'Booster de 10 cartes de l''extension Flammes Provençales, dont au moins une rare.', 'Flammes Provençales', 1, 1, 6, 1),
(2,  'Booster Mistral Éternel', 'Booster de 10 cartes de l''extension Mistral Éternel.', 'Mistral Éternel', 1, 1, 6, 1),
(3,  'Booster One Piece Vents du Sud', 'Booster de 12 cartes du jeu One Piece Card Game.', 'Vents du Sud', 1, 2, 6, 2),
(4,  'Booster Lorcana Rivages Enchantés', 'Booster de 12 cartes du jeu Disney Lorcana.', 'Rivages Enchantés', 1, 3, 6, 3),
(5,  'Display 36 boosters Flammes Provençales', 'Display scellée de 36 boosters de 10 cartes.', 'Flammes Provençales', 1, 1, 7, 1),
(6,  'Display 36 boosters Lavande Cosmique', 'Display scellée de 36 boosters. Sortie le 15/01/2027, limite 2 par client.', 'Lavande Cosmique', 1, 1, 7, 1),
(7,  'Coffret Dresseur d''Élite Flammes Provençales', '9 boosters, 65 protège-cartes, dés et marqueurs.', 'Flammes Provençales', 1, 1, 8, 1),
(8,  'Coffret Dresseur d''Élite Mistral Éternel', '9 boosters, 65 protège-cartes, dés et marqueurs.', 'Mistral Éternel', 1, 1, 8, 1),
(9,  'Coffret collection Spécial 30 ans', '6 boosters, une carte promo et un pin''s anniversaire.', 'Mistral Éternel', 1, 1, 9, 1),
(10, 'Deck préconstruit Dracaufeu', 'Deck de 60 cartes prêt à jouer, idéal pour débuter.', 'Flammes Provençales', 1, 1, 10, 1),
(11, 'Deck préconstruit Pikachu', 'Deck de 60 cartes prêt à jouer, idéal pour débuter.', 'Flammes Provençales', 1, 1, 10, 1),
(12, 'Tin Évoli', 'Boîte métallique avec 4 boosters et une carte promo.', 'Mistral Éternel', 1, 1, 11, 1);

-- Cartes à l'unité (13 à 28)
INSERT INTO Produit (idProduit, nomProduit, description, extension, scelle, idMarque, idCategorie, idLicence) VALUES
(13, 'Pikachu', 'Carte commune.', 'Flammes Provençales', 0, 1, 12, 1),
(14, 'Salamèche', 'Carte commune.', 'Flammes Provençales', 0, 1, 12, 1),
(15, 'Carapuce', 'Carte peu commune.', 'Flammes Provençales', 0, 1, 12, 1),
(16, 'Bulbizarre', 'Carte peu commune.', 'Flammes Provençales', 0, 1, 12, 1),
(17, 'Ronflex holo', 'Carte rare holographique.', 'Mistral Éternel', 0, 1, 13, 1),
(18, 'Lucario holo', 'Carte rare holographique.', 'Mistral Éternel', 0, 1, 13, 1),
(19, 'Ectoplasma holo', 'Carte rare holographique.', 'Mistral Éternel', 0, 1, 13, 1),
(20, 'Mewtwo holo', 'Carte rare holographique.', 'Flammes Provençales', 0, 1, 13, 1),
(21, 'Dracaufeu ex illustration spéciale', 'Carte ultra-rare en illustration spéciale. Photos recto et verso de l''exemplaire vendu.', 'Flammes Provençales', 0, 1, 14, 1),
(22, 'Mew ex illustration spéciale', 'Carte ultra-rare en illustration spéciale.', 'Flammes Provençales', 0, 1, 14, 1),
(23, 'Évoli illustration alternative', 'Carte ultra-rare en illustration alternative.', 'Mistral Éternel', 0, 1, 14, 1),
(24, 'Rayquaza ex illustration spéciale', 'Carte ultra-rare en illustration spéciale.', 'Mistral Éternel', 0, 1, 14, 1),
(25, 'Dracaufeu holo gradée PSA 10', 'Carte gradée PSA 10, boîtier scellé par l''organisme.', 'Flammes Provençales', 0, 1, 15, 1),
(26, 'Pikachu illustration spéciale gradée PCA 9', 'Carte gradée PCA 9.', 'Flammes Provençales', 0, 1, 15, 1),
(27, 'Mewtwo ex gradée PSA 9', 'Carte gradée PSA 9.', 'Flammes Provençales', 0, 1, 15, 1),
(28, 'Léviator ex gradée PSA 10', 'Carte gradée PSA 10.', 'Mistral Éternel', 0, 1, 15, 1);

-- Accessoires (29 à 40)
INSERT INTO Produit (idProduit, nomProduit, description, extension, scelle, idMarque, idCategorie, idLicence) VALUES
(29, 'Protège-cartes Dragon Shield Matte x100', '100 protège-cartes au format standard, finition mate.', NULL, 0, 7, 16, 1),
(30, 'Protège-cartes Ultra Pro Pikachu x65', '65 protège-cartes illustrés Pikachu.', NULL, 0, 6, 16, 1),
(31, 'Classeur 9 cases Ultra Pro', 'Classeur de 20 pages, 360 cartes.', NULL, 0, 6, 17, 1),
(32, 'Classeur 9 cases cuir Sainte-Victoire', 'Classeur en cuir fabriqué à Aix-en-Provence.', NULL, 0, 11, 17, 1),
(33, 'Deck box Dragon Shield Strongbox 100+', 'Boîte de rangement pour 100 cartes protégées.', NULL, 0, 7, 18, 1),
(34, 'Deck box Gamegenic Squire 100+', 'Boîte de rangement avec compartiment à dés.', NULL, 0, 8, 18, 1),
(35, 'Tapis de jeu Gamegenic Calanques', 'Tapis de jeu 61 x 35 cm, dessous antidérapant.', NULL, 0, 8, 19, 1),
(36, 'Tapis de jeu Champs de lavande', 'Tapis de jeu fabriqué en France par notre artisan partenaire.', NULL, 0, 11, 19, 1),
(37, 'Toploaders Ultra Pro x25', '25 protections rigides pour cartes de valeur.', NULL, 0, 6, 20, 1),
(38, 'Protection magnétique Ultra Pro One-Touch', 'Boîtier magnétique pour une carte rare.', NULL, 0, 6, 20, 1),
(39, 'Set de dés Gamegenic', '6 dés et un jeton pile ou face.', NULL, 0, 8, 21, 1),
(40, 'Marqueurs de dégâts Pokéd''Aix', '40 marqueurs de dégâts en bois.', NULL, 0, 10, 21, 1);

-- Produits dérivés (41 à 52)
INSERT INTO Produit (idProduit, nomProduit, description, extension, scelle, idMarque, idCategorie, idLicence) VALUES
(41, 'Peluche Pikachu', 'Peluche douce, dès 3 ans.', NULL, 0, 9, 22, 1),
(42, 'Peluche Évoli', 'Peluche douce, dès 3 ans.', NULL, 0, 9, 22, 1),
(43, 'Peluche Ronflex', 'Grande peluche, dès 3 ans.', NULL, 0, 9, 22, 1),
(44, 'Figurine Dracaufeu', 'Figurine peinte à la main.', NULL, 0, 9, 23, 1),
(45, 'Figurine Mewtwo', 'Figurine peinte à la main.', NULL, 0, 9, 23, 1),
(46, 'Figurine Lucario', 'Figurine peinte à la main.', NULL, 0, 9, 23, 1),
(47, 'T-shirt Aix Trainer Club', 'T-shirt original de la boutique.', NULL, 0, 10, 24, 1),
(48, 'Sweat Team Mistral', 'Sweat à capuche original de la boutique.', NULL, 0, 10, 24, 1),
(49, 'Casquette Dresseur de Provence', 'Casquette brodée, taille réglable.', NULL, 0, 10, 24, 1),
(50, 'Mug Pikachu Fontaine de la Rotonde', 'Mug illustré par un artiste aixois.', NULL, 0, 10, 25, 1),
(51, 'Poster Sainte-Victoire', 'Poster illustré par un artiste aixois.', NULL, 0, 10, 25, 1),
(52, 'Porte-clés Évoli', 'Porte-clés émaillé.', NULL, 0, 10, 25, 1);

-- Lots (53 à 56) : leur composition est dans la table Composer (CDCFT 1.6)
INSERT INTO Produit (idProduit, nomProduit, description, extension, scelle, idMarque, idCategorie, idLicence) VALUES
(53, 'Kit Dresseur débutant', '1 deck préconstruit, 65 protège-cartes et 1 deck box.', NULL, 0, 10, 26, 1),
(54, 'Pack Collectionneur', '1 classeur 9 cases, 2 boosters et 25 toploaders.', NULL, 0, 10, 26, 1),
(55, 'Pack Tournoi', '1 tapis de jeu, 1 set de dés et 100 protège-cartes.', NULL, 0, 10, 26, 1),
(56, 'Coffret Anniversaire', '1 peluche 20 cm, 3 boosters et 1 mug.', NULL, 0, 10, 26, 1);

-- Informations propres aux cartes (rareté, numéro, gradation)
INSERT INTO Carte (idProduit, numeroCarte, rarete, gradation) VALUES
(13, '025/165', 'COMMUNE', NULL),
(14, '004/165', 'COMMUNE', NULL),
(15, '007/165', 'PEU_COMMUNE', NULL),
(16, '001/165', 'PEU_COMMUNE', NULL),
(17, '143/180', 'RARE', NULL),
(18, '098/180', 'RARE', NULL),
(19, '094/180', 'RARE', NULL),
(20, '150/165', 'RARE', NULL),
(21, '199/165', 'ULTRA_RARE', NULL),
(22, '205/165', 'ULTRA_RARE', NULL),
(23, '188/180', 'ULTRA_RARE', NULL),
(24, '201/180', 'ULTRA_RARE', NULL),
(25, '006/165', 'RARE', 'PSA 10'),
(26, '173/165', 'ULTRA_RARE', 'PCA 9'),
(27, '183/165', 'ULTRA_RARE', 'PSA 9'),
(28, '196/180', 'ULTRA_RARE', 'PSA 10');

-- Informations propres aux produits dérivés (matière, dimensions)
INSERT INTO ProduitDerive (idProduit, matiere, dimensions) VALUES
(41, 'Polyester', '20, 30 ou 60 cm'),
(42, 'Polyester', '30 cm'),
(43, 'Polyester', '60 cm'),
(44, 'PVC', '15 cm'),
(45, 'PVC', '15 cm'),
(46, 'PVC', '12 cm'),
(47, '100 % coton bio', 'Tailles S à XXL'),
(48, '80 % coton bio, 20 % polyester', 'Tailles S à XXL'),
(49, '100 % coton', 'Taille unique réglable'),
(50, 'Céramique', '350 ml'),
(51, 'Papier 250 g', '40 x 60 cm'),
(52, 'Métal émaillé', '5 cm');

-- Déclinaisons : chacune a son prix et son stock (RG04, RG05)
-- prixSolde < prix, ou NULL si le produit n'est pas soldé (RG16)
-- langue et etat : NULL sauf pour les cartes (et la langue des scellés)
-- Cartes : stockMin = 0 et stockMax entre 1 et 4 (RG05)

-- Produits scellés
INSERT INTO Declinaison (idDeclinaison, prix, prixSolde, stock, stockMin, stockMax, langue, etat, taille, couleur, idProduit) VALUES
(1,  6.90,   NULL,  120, 50, 300, 'FR', NULL, NULL, NULL, 1),
(2,  5.90,   NULL,  60,  20, 150, 'JP', NULL, NULL, NULL, 1),
(3,  6.90,   NULL,  90,  50, 300, 'FR', NULL, NULL, NULL, 2),
(4,  5.50,   NULL,  40,  20, 100, 'FR', NULL, NULL, NULL, 3),
(5,  6.50,   NULL,  35,  20, 100, 'FR', NULL, NULL, NULL, 4),
(6,  189.90, NULL,  24,  10, 60,  'FR', NULL, NULL, NULL, 5),
(7,  199.90, NULL,  0,   0,  40,  'FR', NULL, NULL, NULL, 6),
(8,  59.90,  NULL,  15,  5,  30,  'FR', NULL, NULL, NULL, 7),
(9,  59.90,  49.90, 8,   5,  30,  'FR', NULL, NULL, NULL, 8),
(10, 39.90,  NULL,  12,  5,  25,  'FR', NULL, NULL, NULL, 9),
(11, 14.90,  NULL,  20,  10, 40,  'FR', NULL, NULL, NULL, 10),
(12, 14.90,  NULL,  18,  10, 40,  'FR', NULL, NULL, NULL, 11),
(13, 24.90,  NULL,  10,  5,  25,  'FR', NULL, NULL, NULL, 12);

-- Cartes à l'unité
INSERT INTO Declinaison (idDeclinaison, prix, prixSolde, stock, stockMin, stockMax, langue, etat, taille, couleur, idProduit) VALUES
(14, 0.50,   NULL, 4, 0, 4, 'FR', 'NEAR_MINT', NULL, NULL, 13),
(15, 0.80,   NULL, 2, 0, 4, 'JP', 'MINT',      NULL, NULL, 13),
(16, 0.50,   NULL, 3, 0, 4, 'FR', 'NEAR_MINT', NULL, NULL, 14),
(17, 0.30,   NULL, 4, 0, 4, 'FR', 'EXCELLENT', NULL, NULL, 15),
(18, 0.40,   NULL, 4, 0, 4, 'FR', 'NEAR_MINT', NULL, NULL, 16),
(19, 4.90,   NULL, 2, 0, 3, 'FR', 'NEAR_MINT', NULL, NULL, 17),
(20, 6.90,   NULL, 1, 0, 2, 'EN', 'MINT',      NULL, NULL, 18),
(21, 3.90,   NULL, 1, 0, 2, 'FR', 'GOOD',      NULL, NULL, 19),
(22, 12.90,  9.90, 2, 0, 3, 'FR', 'NEAR_MINT', NULL, NULL, 20),
(23, 89.90,  NULL, 1, 0, 1, 'FR', 'NEAR_MINT', NULL, NULL, 21),
(24, 74.90,  NULL, 0, 0, 1, 'JP', 'MINT',      NULL, NULL, 21),
(25, 64.90,  NULL, 1, 0, 1, 'FR', 'NEAR_MINT', NULL, NULL, 22),
(26, 49.90,  NULL, 1, 0, 1, 'JP', 'MINT',      NULL, NULL, 23),
(27, 39.90,  NULL, 0, 0, 1, 'FR', 'EXCELLENT', NULL, NULL, 24),
(28, 549.90, NULL, 1, 0, 1, 'FR', 'MINT',      NULL, NULL, 25),
(29, 219.90, NULL, 1, 0, 1, 'JP', 'MINT',      NULL, NULL, 26),
(30, 179.90, NULL, 1, 0, 1, 'FR', 'MINT',      NULL, NULL, 27),
(31, 249.90, NULL, 0, 0, 1, 'EN', 'MINT',      NULL, NULL, 28);

-- Accessoires
INSERT INTO Declinaison (idDeclinaison, prix, prixSolde, stock, stockMin, stockMax, langue, etat, taille, couleur, idProduit) VALUES
(32, 12.90, NULL, 30, 10, 60,  NULL, NULL, NULL, 'noir',  29),
(33, 12.90, NULL, 25, 10, 60,  NULL, NULL, NULL, 'rouge', 29),
(34, 12.90, NULL, 0,  10, 60,  NULL, NULL, NULL, 'bleu',  29),
(35, 7.90,  NULL, 40, 10, 80,  NULL, NULL, NULL, NULL,    30),
(36, 34.90, NULL, 15, 5,  30,  NULL, NULL, NULL, 'noir',  31),
(37, 44.90, NULL, 6,  2,  10,  NULL, NULL, NULL, 'ocre',  32),
(38, 29.90, NULL, 12, 5,  25,  NULL, NULL, NULL, 'noir',  33),
(39, 14.90, NULL, 20, 5,  40,  NULL, NULL, NULL, 'vert',  34),
(40, 29.90, NULL, 8,  3,  15,  NULL, NULL, NULL, NULL,    35),
(41, 39.90, NULL, 4,  2,  8,   NULL, NULL, NULL, NULL,    36),
(42, 4.90,  NULL, 50, 20, 100, NULL, NULL, NULL, NULL,    37),
(43, 6.90,  NULL, 3,  5,  30,  NULL, NULL, NULL, NULL,    38),
(44, 9.90,  NULL, 25, 10, 40,  NULL, NULL, NULL, NULL,    39),
(45, 7.90,  NULL, 18, 5,  30,  NULL, NULL, NULL, NULL,    40);

-- Produits dérivés
INSERT INTO Declinaison (idDeclinaison, prix, prixSolde, stock, stockMin, stockMax, langue, etat, taille, couleur, idProduit) VALUES
(46, 24.90, NULL,  10, 3, 20, NULL, NULL, '20 cm', NULL,           41),
(47, 34.90, NULL,  6,  2, 15, NULL, NULL, '30 cm', NULL,           41),
(48, 79.90, NULL,  2,  1, 5,  NULL, NULL, '60 cm', NULL,           41),
(49, 34.90, 29.90, 5,  2, 15, NULL, NULL, '30 cm', NULL,           42),
(50, 89.90, NULL,  1,  1, 4,  NULL, NULL, '60 cm', NULL,           43),
(51, 39.90, NULL,  5,  2, 10, NULL, NULL, NULL,    NULL,           44),
(52, 34.90, NULL,  4,  2, 10, NULL, NULL, NULL,    NULL,           45),
(53, 29.90, NULL,  0,  2, 10, NULL, NULL, NULL,    NULL,           46),
(54, 24.90, NULL,  8,  3, 20, NULL, NULL, 'M',     'ocre',         47),
(55, 24.90, NULL,  6,  3, 20, NULL, NULL, 'L',     'ocre',         47),
(56, 24.90, NULL,  5,  3, 20, NULL, NULL, 'M',     'bleu lavande', 47),
(57, 24.90, NULL,  4,  3, 20, NULL, NULL, 'XL',    'noir',         47),
(58, 44.90, NULL,  6,  2, 15, NULL, NULL, 'L',     'noir',         48),
(59, 19.90, NULL,  10, 3, 20, NULL, NULL, 'TU',    'ocre',         49),
(60, 12.90, NULL,  20, 5, 40, NULL, NULL, NULL,    NULL,           50),
(61, 9.90,  NULL,  15, 5, 30, NULL, NULL, NULL,    NULL,           51),
(62, 6.90,  4.90,  25, 10, 50, NULL, NULL, NULL,   NULL,           52);

-- Lots
INSERT INTO Declinaison (idDeclinaison, prix, prixSolde, stock, stockMin, stockMax, langue, etat, taille, couleur, idProduit) VALUES
(63, 29.90, NULL, 10, 2, 20, NULL, NULL, NULL, NULL, 53),
(64, 44.90, NULL, 6,  2, 15, NULL, NULL, NULL, NULL, 54),
(65, 49.90, NULL, 5,  2, 15, NULL, NULL, NULL, NULL, 55),
(66, 54.90, NULL, 4,  2, 10, NULL, NULL, NULL, NULL, 56);



-- Les images sont rangées dans site/images/<type de produit>/ (une paire recto/verso par produit,
-- ou par coloris quand les déclinaisons ont des couleurs différentes)
-- Photos : 2 par déclinaison, recto et verso
INSERT INTO Photo (idPhoto, url, idDeclinaison) VALUES
(1, 'images/booster/flammes_provencales_recto.png', 1), (2, 'images/booster/flammes_provencales_verso.png', 1),
(3, 'images/booster/flammes_provencales_recto.png', 2), (4, 'images/booster/flammes_provencales_verso.png', 2),
(5, 'images/booster/mistral_eternel_recto.png', 3), (6, 'images/booster/mistral_eternel_verso.png', 3),
(7, 'images/booster/one_piece_vents_du_sud_recto.png', 4), (8, 'images/booster/one_piece_vents_du_sud_verso.png', 4),
(9, 'images/booster/lorcana_rivages_enchantes_recto.png', 5), (10, 'images/booster/lorcana_rivages_enchantes_verso.png', 5),
(11, 'images/display/flammes_provencales_recto.png', 6), (12, 'images/display/flammes_provencales_verso.png', 6),
(13, 'images/display/lavande_cosmique_recto.png', 7), (14, 'images/display/lavande_cosmique_verso.png', 7),
(15, 'images/coffret_dresseur/flammes_provencales_recto.png', 8), (16, 'images/coffret_dresseur/flammes_provencales_verso.png', 8),
(17, 'images/coffret_dresseur/mistral_eternel_recto.png', 9), (18, 'images/coffret_dresseur/mistral_eternel_verso.png', 9),
(19, 'images/coffret_collection/coffret_collection_special_30_ans_recto.png', 10), (20, 'images/coffret_collection/coffret_collection_special_30_ans_verso.png', 10),
(21, 'images/deck/dracaufeu_recto.png', 11), (22, 'images/deck/dracaufeu_verso.png', 11),
(23, 'images/deck/pikachu_recto.png', 12), (24, 'images/deck/pikachu_verso.png', 12),
(25, 'images/tin/evoli_recto.png', 13), (26, 'images/tin/evoli_verso.png', 13),
(27, 'images/carte/pikachu_recto.png', 14), (28, 'images/carte/pikachu_verso.png', 14),
(29, 'images/carte/pikachu_recto.png', 15), (30, 'images/carte/pikachu_verso.png', 15),
(31, 'images/carte/salameche_recto.png', 16), (32, 'images/carte/salameche_verso.png', 16),
(33, 'images/carte/carapuce_recto.png', 17), (34, 'images/carte/carapuce_verso.png', 17),
(35, 'images/carte/bulbizarre_recto.png', 18), (36, 'images/carte/bulbizarre_verso.png', 18),
(37, 'images/carte/ronflex_holo_recto.png', 19), (38, 'images/carte/ronflex_holo_verso.png', 19),
(39, 'images/carte/lucario_holo_recto.png', 20), (40, 'images/carte/lucario_holo_verso.png', 20),
(41, 'images/carte/ectoplasma_holo_recto.png', 21), (42, 'images/carte/ectoplasma_holo_verso.png', 21),
(43, 'images/carte/mewtwo_holo_recto.png', 22), (44, 'images/carte/mewtwo_holo_verso.png', 22),
(45, 'images/carte/dracaufeu_ex_illustration_speciale_recto.png', 23), (46, 'images/carte/dracaufeu_ex_illustration_speciale_verso.png', 23),
(47, 'images/carte/dracaufeu_ex_illustration_speciale_recto.png', 24), (48, 'images/carte/dracaufeu_ex_illustration_speciale_verso.png', 24),
(49, 'images/carte/mew_ex_illustration_speciale_recto.png', 25), (50, 'images/carte/mew_ex_illustration_speciale_verso.png', 25),
(51, 'images/carte/evoli_illustration_alternative_recto.png', 26), (52, 'images/carte/evoli_illustration_alternative_verso.png', 26),
(53, 'images/carte/rayquaza_ex_illustration_speciale_recto.png', 27), (54, 'images/carte/rayquaza_ex_illustration_speciale_verso.png', 27),
(55, 'images/carte_gradee/dracaufeu_holo_gradee_psa_10_recto.png', 28), (56, 'images/carte_gradee/dracaufeu_holo_gradee_psa_10_verso.png', 28),
(57, 'images/carte_gradee/pikachu_illustration_speciale_gradee_pca_9_recto.png', 29), (58, 'images/carte_gradee/pikachu_illustration_speciale_gradee_pca_9_verso.png', 29),
(59, 'images/carte_gradee/mewtwo_ex_gradee_psa_9_recto.png', 30), (60, 'images/carte_gradee/mewtwo_ex_gradee_psa_9_verso.png', 30),
(61, 'images/carte_gradee/leviator_ex_gradee_psa_10_recto.png', 31), (62, 'images/carte_gradee/leviator_ex_gradee_psa_10_verso.png', 31),
(63, 'images/protege_cartes/dragon_shield_matte_x100_noir_recto.png', 32), (64, 'images/protege_cartes/dragon_shield_matte_x100_noir_verso.png', 32),
(65, 'images/protege_cartes/dragon_shield_matte_x100_rouge_recto.png', 33), (66, 'images/protege_cartes/dragon_shield_matte_x100_rouge_verso.png', 33),
(67, 'images/protege_cartes/dragon_shield_matte_x100_bleu_recto.png', 34), (68, 'images/protege_cartes/dragon_shield_matte_x100_bleu_verso.png', 34),
(69, 'images/protege_cartes/ultra_pro_pikachu_x65_recto.png', 35), (70, 'images/protege_cartes/ultra_pro_pikachu_x65_verso.png', 35),
(71, 'images/classeur/ultra_pro_recto.png', 36), (72, 'images/classeur/ultra_pro_verso.png', 36),
(73, 'images/classeur/cuir_sainte_victoire_recto.png', 37), (74, 'images/classeur/cuir_sainte_victoire_verso.png', 37),
(75, 'images/deck_box/dragon_shield_strongbox_100_recto.png', 38), (76, 'images/deck_box/dragon_shield_strongbox_100_verso.png', 38),
(77, 'images/deck_box/gamegenic_squire_100_recto.png', 39), (78, 'images/deck_box/gamegenic_squire_100_verso.png', 39),
(79, 'images/tapis/gamegenic_calanques_recto.png', 40), (80, 'images/tapis/gamegenic_calanques_verso.png', 40),
(81, 'images/tapis/champs_de_lavande_recto.png', 41), (82, 'images/tapis/champs_de_lavande_verso.png', 41),
(83, 'images/toploader/toploaders_ultra_pro_x25_recto.png', 42), (84, 'images/toploader/toploaders_ultra_pro_x25_verso.png', 42),
(85, 'images/toploader/protection_magnetique_ultra_pro_one_touch_recto.png', 43), (86, 'images/toploader/protection_magnetique_ultra_pro_one_touch_verso.png', 43),
(87, 'images/des_marqueurs/set_de_des_gamegenic_recto.png', 44), (88, 'images/des_marqueurs/set_de_des_gamegenic_verso.png', 44),
(89, 'images/des_marqueurs/marqueurs_de_degats_poked_aix_recto.png', 45), (90, 'images/des_marqueurs/marqueurs_de_degats_poked_aix_verso.png', 45),
(91, 'images/peluche/pikachu_recto.png', 46), (92, 'images/peluche/pikachu_verso.png', 46),
(93, 'images/peluche/pikachu_recto.png', 47), (94, 'images/peluche/pikachu_verso.png', 47),
(95, 'images/peluche/pikachu_recto.png', 48), (96, 'images/peluche/pikachu_verso.png', 48),
(97, 'images/peluche/evoli_recto.png', 49), (98, 'images/peluche/evoli_verso.png', 49),
(99, 'images/peluche/ronflex_recto.png', 50), (100, 'images/peluche/ronflex_verso.png', 50),
(101, 'images/figurine/dracaufeu_recto.png', 51), (102, 'images/figurine/dracaufeu_verso.png', 51),
(103, 'images/figurine/mewtwo_recto.png', 52), (104, 'images/figurine/mewtwo_verso.png', 52),
(105, 'images/figurine/lucario_recto.png', 53), (106, 'images/figurine/lucario_verso.png', 53),
(107, 'images/textile/t_shirt_aix_trainer_club_ocre_recto.png', 54), (108, 'images/textile/t_shirt_aix_trainer_club_ocre_verso.png', 54),
(109, 'images/textile/t_shirt_aix_trainer_club_ocre_recto.png', 55), (110, 'images/textile/t_shirt_aix_trainer_club_ocre_verso.png', 55),
(111, 'images/textile/t_shirt_aix_trainer_club_bleu_lavande_recto.png', 56), (112, 'images/textile/t_shirt_aix_trainer_club_bleu_lavande_verso.png', 56),
(113, 'images/textile/t_shirt_aix_trainer_club_noir_recto.png', 57), (114, 'images/textile/t_shirt_aix_trainer_club_noir_verso.png', 57),
(115, 'images/textile/sweat_team_mistral_recto.png', 58), (116, 'images/textile/sweat_team_mistral_verso.png', 58),
(117, 'images/textile/casquette_dresseur_de_provence_recto.png', 59), (118, 'images/textile/casquette_dresseur_de_provence_verso.png', 59),
(119, 'images/goodies/mug_pikachu_fontaine_de_la_rotonde_recto.png', 60), (120, 'images/goodies/mug_pikachu_fontaine_de_la_rotonde_verso.png', 60),
(121, 'images/goodies/poster_sainte_victoire_recto.png', 61), (122, 'images/goodies/poster_sainte_victoire_verso.png', 61),
(123, 'images/goodies/porte_cles_evoli_recto.png', 62), (124, 'images/goodies/porte_cles_evoli_verso.png', 62),
(125, 'images/lot/kit_dresseur_debutant_recto.png', 63), (126, 'images/lot/kit_dresseur_debutant_verso.png', 63),
(127, 'images/lot/pack_collectionneur_recto.png', 64), (128, 'images/lot/pack_collectionneur_verso.png', 64),
(129, 'images/lot/pack_tournoi_recto.png', 65), (130, 'images/lot/pack_tournoi_verso.png', 65),
(131, 'images/lot/coffret_anniversaire_recto.png', 66), (132, 'images/lot/coffret_anniversaire_verso.png', 66);

-- Regroupements des produits
-- Tout produit soldé est dans « Soldes »
INSERT INTO Regrouper (idProduit, idRegroupement) VALUES
(5, 1), (6, 1),                     -- Nouveautés
(6, 2),                             -- À paraître
(1, 3), (2, 3), (21, 3), (47, 3),   -- Meilleures ventes
(8, 4), (20, 4), (42, 4), (52, 4),  -- Soldes
(32, 5), (36, 5),                   -- Made in France
(21, 6), (25, 6), (43, 6),          -- Coups de coeur de la boutique
(9, 7), (41, 7),                    -- Spécial 30 ans
(12, 8), (41, 8), (47, 8), (53, 8), (56, 8);  -- Idées cadeaux

-- Produits associés, affichés sur la fiche produit
INSERT INTO Apparenter (idProduit, idProduitApparente) VALUES
(5, 29),    -- une display propose les protège-cartes...
(5, 31),    -- ...et un classeur
(21, 37),   -- une carte ultra-rare propose des toploaders...
(21, 38),   -- ...et une protection magnétique
(25, 38),
(47, 49);   -- le t-shirt propose la casquette

-- Composition des lots
-- Prix à l'unité = SOMME(quantite x prix du composant), toujours supérieur au prix du lot
INSERT INTO Composer (idProduit, idDeclinaison, quantite) VALUES
(53, 11, 1), (53, 35, 1), (53, 39, 1),   -- Kit Dresseur débutant : 37,70 € à l'unité, lot à 29,90 €
(54, 36, 1), (54, 1, 2),  (54, 42, 1),   -- Pack Collectionneur   : 53,60 € à l'unité, lot à 44,90 €
(55, 40, 1), (55, 44, 1), (55, 32, 1),   -- Pack Tournoi          : 52,70 € à l'unité, lot à 49,90 €
(56, 46, 1), (56, 1, 3),  (56, 60, 1);   -- Coffret Anniversaire  : 58,50 € à l'unité, lot à 54,90 €




-- Adresses : codePostal sur 5 chiffres
INSERT INTO Adresse (idAdresse, rue, codePostal, ville, idClient) VALUES
(1,  '12 rue Espariat',          '13100', 'Aix-en-Provence', 1),
(2,  '5 avenue des Belges',      '13100', 'Aix-en-Provence', 1),
(3,  '8 rue de la République',   '69002', 'Lyon',            2),
(4,  '27 cours Julien',          '13006', 'Marseille',       3),
(5,  '14 rue Sainte-Catherine',  '33000', 'Bordeaux',        4),
(6,  '3 place du Capitole',      '31000', 'Toulouse',        5),
(7,  '45 boulevard Victor Hugo', '06000', 'Nice',            6),
(8,  '9 rue Nationale',          '59000', 'Lille',           7),
(9,  '22 rue de Siam',           '29200', 'Brest',           8),
(10, '16 rue des Carmes',        '45000', 'Orléans',         9),
(11, '7 rue Mazarine',           '75006', 'Paris',           10),
(12, '2 chemin des Vignes',      '13090', 'Aix-en-Provence', 3);

-- Cartes bancaires : seulement les 4 derniers chiffres et la date d'expiration MM/AA
INSERT INTO CarteBancaire (idCarte, titulaire, derniersChiffres, dateExp, idClient) VALUES
(1, 'SOPHIE MARTIN',  '4417', '09/28', 1),
(2, 'THOMAS BERNARD', '1234', '03/27', 2),
(3, 'INES HADDAD',    '9081', '11/29', 3),
(4, 'NICOLAS FABRE',  '5562', '06/28', 6);

-- Liste de souhaits
INSERT INTO Favoris (idClient, idProduit) VALUES
(1, 41), (1, 56),
(2, 25), (2, 26),
(3, 33), (3, 35),
(5, 47);




-- Modes de livraison
INSERT INTO ModeLivraison (idModeLivraison, libelle, tarif) VALUES
(1, 'Retrait en boutique', 0.00),
(2, 'Point relais',        4.90),
(3, 'Colissimo à domicile', 6.90);

-- Lignes de commande : prixUnitaire = prixSolde s'il existe, sinon prix
-- Insérées avant les commandes pour que montantTotal soit calculé à partir d'elles
INSERT INTO LigneCommande (idCommande, idDeclinaison, quantite, prixUnitaire) VALUES
(1,  63, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 63)),
(1,  46, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 46)),
(2,  23, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 23)),
(2,  42, 2, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 42)),
(3,  33, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 33)),
(3,  39, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 39)),
(3,  19, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 19)),
(4,  1,  6, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 1)),
(4,  35, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 35)),
(5,  54, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 54)),
(5,  60, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 60)),
(6,  47, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 47)),
(6,  3,  2, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 3)),
(7,  28, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 28)),
(8,  25, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 25)),
(8,  38, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 38)),
(9,  8,  1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 8)),
(9,  42, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 42)),
(10, 49, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 49)),
(10, 62, 2, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 62)),  -- prix soldés
(11, 6,  1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 6)),
(12, 26, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 26)),
(12, 20, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 20)),
(13, 40, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 40)),
(13, 44, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 44)),  -- retrait en boutique
(14, 11, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 11)),
(14, 12, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 12)),
(15, 58, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 58)),
(15, 59, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 59)),
(16, 22, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 22)),
(16, 21, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 21)),
(16, 17, 2, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 17)),  -- prix soldé
(17, 66, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 66)),  -- retrait en boutique
(18, 51, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 51)),
(19, 13, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 13)),
(19, 45, 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 45)),
(20, 9,  1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 9));  -- prix soldé

-- 20 commandes
-- fraisLivraison = 0 si les lignes atteignent 60 €, sinon le tarif du mode (0 pour un retrait en boutique)
-- montantTotal   = somme des lignes + fraisLivraison (placé après fraisLivraison pour pouvoir le réutiliser)
-- numeroSuivi    = rempli seulement pour les colis expédiés ou livrés (pas pour un retrait)
INSERT INTO Commande (idCommande, dateCommande, statut, numeroSuivi, idClient, idAdresse, idModeLivraison, fraisLivraison, montantTotal) VALUES
(1, '2026-09-14', 'LIVREE', NULL, 1, 1, 1,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 1) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 1) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 1) + fraisLivraison),
(2, '2026-09-22', 'LIVREE', '6A10000000001', 2, 3, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 2) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 2) + fraisLivraison),
(3, '2026-10-03', 'LIVREE', '6A10000000002', 3, 4, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 3) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 3) + fraisLivraison),
(4, '2026-10-11', 'LIVREE', '6A10000000003', 4, 5, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 4) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 4) + fraisLivraison),
(5, '2026-10-19', 'LIVREE', '6A10000000004', 5, 6, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 5) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 5) + fraisLivraison),
(6, '2026-10-27', 'LIVREE', '6A10000000005', 1, 2, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 6) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 6) + fraisLivraison),
(7, '2026-11-04', 'LIVREE', '6A10000000006', 6, 7, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 7) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 7) + fraisLivraison),
(8, '2026-11-08', 'LIVREE', '6A10000000007', 2, 3, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 8) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 8) + fraisLivraison),
(9, '2026-11-16', 'EXPEDIEE', '6A10000000008', 7, 8, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 9) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 9) + fraisLivraison),
(10, '2026-11-20', 'EXPEDIEE', '6A10000000009', 8, 9, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 10) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 10) + fraisLivraison),
(11, '2026-11-24', 'EXPEDIEE', '6A10000000010', 9, 10, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 11) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 11) + fraisLivraison),
(12, '2026-11-27', 'EN_PREPARATION', NULL, 10, 11, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 12) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 12) + fraisLivraison),
(13, '2026-11-29', 'EN_PREPARATION', NULL, 3, 12, 1,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 13) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 1) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 13) + fraisLivraison),
(14, '2026-11-30', 'EN_PREPARATION', NULL, 4, 5, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 14) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 14) + fraisLivraison),
(15, '2026-12-01', 'PAYEE', NULL, 5, 6, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 15) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 15) + fraisLivraison),
(16, '2026-12-02', 'PAYEE', NULL, 6, 7, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 16) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 16) + fraisLivraison),
(17, '2026-12-02', 'PAYEE', NULL, 1, 1, 1,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 17) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 1) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 17) + fraisLivraison),
(18, '2026-12-03', 'EN_ATTENTE_PAIEMENT', NULL, 7, 8, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 18) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 18) + fraisLivraison),
(19, '2026-12-03', 'EN_ATTENTE_PAIEMENT', NULL, 8, 9, 3,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 19) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 3) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 19) + fraisLivraison),
(20, '2026-11-12', 'ANNULEE', NULL, 9, 10, 2,
    CASE WHEN (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 20) >= 60 THEN 0 ELSE (SELECT tarif FROM ModeLivraison WHERE idModeLivraison = 2) END,
    (SELECT SUM(quantite * prixUnitaire) FROM LigneCommande WHERE idCommande = 20) + fraisLivraison);

-- Règlements : un par commande payée, montant = montantTotal
-- Pas de règlement pour les commandes en attente de paiement ou annulées
INSERT INTO Reglement (idReglement, montant, typeReglement, idCommande) VALUES
(1,  (SELECT montantTotal FROM Commande WHERE idCommande = 1), 'CB',               1),
(2,  (SELECT montantTotal FROM Commande WHERE idCommande = 2), 'PAYPAL',           2),
(3,  (SELECT montantTotal FROM Commande WHERE idCommande = 3), 'CB',               3),
(4,  (SELECT montantTotal FROM Commande WHERE idCommande = 4), 'APPLE_GOOGLE_PAY', 4),
(5,  (SELECT montantTotal FROM Commande WHERE idCommande = 5), 'CB',               5),
(6,  (SELECT montantTotal FROM Commande WHERE idCommande = 6), 'CB',               6),
(7,  (SELECT montantTotal FROM Commande WHERE idCommande = 7), 'CB',               7),
(8,  (SELECT montantTotal FROM Commande WHERE idCommande = 8), 'PAYPAL',           8),
(9,  (SELECT montantTotal FROM Commande WHERE idCommande = 9), 'APPLE_GOOGLE_PAY', 9),
(10, (SELECT montantTotal FROM Commande WHERE idCommande = 10), 'CB',               10),
(11, (SELECT montantTotal FROM Commande WHERE idCommande = 11), 'PAYPAL',           11),
(12, (SELECT montantTotal FROM Commande WHERE idCommande = 12), 'CB',               12),
(13, (SELECT montantTotal FROM Commande WHERE idCommande = 13), 'CB',               13),
(14, (SELECT montantTotal FROM Commande WHERE idCommande = 14), 'APPLE_GOOGLE_PAY', 14),
(15, (SELECT montantTotal FROM Commande WHERE idCommande = 15), 'CB',               15),
(16, (SELECT montantTotal FROM Commande WHERE idCommande = 16), 'PAYPAL',           16),
(17, (SELECT montantTotal FROM Commande WHERE idCommande = 17), 'CB',               17);

-- Clients : insérés après les commandes, car pointsFidelite en dépend
-- pointsFidelite = 1 point par euro entier de montantTotal des commandes payées (qui ont un règlement)
INSERT INTO Client (idClient, nom, prenom, email, mdp, tel, pointsFidelite) VALUES
(1,  'Martin',  'Sophie',  'sophie.martin@exemple.fr',   'Pikachu!Aix13', '0612345678', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 1)),
(2,  'Bernard', 'Thomas',  'thomas.bernard@exemple.fr',  'Dracaufeu#2026', '0623456789', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 2)),
(3,  'Haddad',  'Inès',    'ines.haddad@exemple.fr',     'Evoli_Lavande7', '0634567890', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 3)),
(4,  'Roux',    'Julien',  'julien.roux@exemple.fr',     'Ronflex*Dort42', NULL,         
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 4)),
(5,  'Garcia',  'Camille', 'camille.garcia@exemple.fr',  'Salameche&Feu9', '0645678901', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 5)),
(6,  'Fabre',   'Nicolas', 'nicolas.fabre@exemple.fr',   'Mewtwo$Psy151', '0656789012', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 6)),
(7,  'Blanc',   'Emma',    'emma.blanc@exemple.fr',      'Rondoudou~Chante3', NULL,         
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 7)),
(8,  'Mercier', 'Hugo',    'hugo.mercier@exemple.fr',    'Carapuce_Bulle88', '0667890123', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 8)),
(9,  'Lambert', 'Chloé',   'chloe.lambert@exemple.fr',   'Lokhlass@Mer24', '0678901234', 
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 9)),
(10, 'Faure',   'Antoine', 'antoine.faure@exemple.fr',   'Ectoplasma%Nuit6', NULL,         
    (SELECT COALESCE(SUM(FLOOR(co.montantTotal)), 0) FROM Commande co JOIN Reglement r ON r.idCommande = co.idCommande WHERE co.idClient = 10));




-- Avis seulement sur un produit d'une commande LIVREE du même client,
-- et un seul avis par client et par produit
INSERT INTO Avis (idAvis, note, commentaire, dateAvis, reponse, idClient, idProduit) VALUES
(1,  5, 'Kit parfait pour mon fils, tout y est.',          '2026-09-18', 'Merci pour votre retour !', 1, 53),  -- commande 1
(2,  5, 'Peluche très douce, il ne la quitte plus.',       '2026-09-18', NULL,                        1, 41),  -- commande 1
(3,  5, 'Carte en parfait état, envoi soigné.',            '2026-09-27', 'Merci pour votre retour !', 2, 21),  -- commande 2
(4,  4, 'Bonne deck box, solide.',                         '2026-10-08', NULL,                        3, 34),  -- commande 3
(5,  4, NULL,                                              '2026-10-08', NULL,                        3, 17),  -- commande 3
(6,  3, 'Pas de chance dans les boosters, mais livraison rapide.', '2026-10-16', NULL,                4, 1),   -- commande 4
(7,  5, 'T-shirt de belle qualité, taille bien.',          '2026-10-24', NULL,                        5, 47),  -- commande 5
(8,  4, 'Boosters bien reçus.',                            '2026-11-01', NULL,                        1, 2),   -- commande 6
(9,  5, 'Magnifique carte, boîtier impeccable.',           '2026-11-10', 'Merci, profitez bien de cette pièce !', 6, 25),  -- commande 7
(10, 4, 'Très belle illustration.',                        '2026-11-13', NULL,                        2, 22),  -- commande 8
(11, 2, 'Le couvercle de la deck box ferme mal.',          '2026-11-13', 'Désolés, contactez-nous pour un échange.', 2, 33);  -- commande 8

-- Photos jointes aux avis : à changer, les chemins sont des exemples
INSERT INTO PhotoAvis (idPhotoAvis, url, idAvis) VALUES
(1, 'img/avis/3_1.jpg',  3),
(2, 'img/avis/9_1.jpg',  9),
(3, 'img/avis/11_1.jpg', 11);



-- Employés : rôle GERANT ou VENDEUR
INSERT INTO Employe (idEmploye, nom, prenom, mdp, login, role) VALUES
(1, 'Delas-Paillusson', 'Maxens', 'SainteVictoire#13', 'mdelas',  'GERANT'),
(2, 'Armand',           'Mathis', 'Calisson&Cartes21', 'marmand', 'VENDEUR'),
(3, 'Dumas',            'Léa',    'Mistral!Booster5', 'ldumas',  'VENDEUR'),
(4, 'Benali',           'Karim',  'Cigale_Deck2026', 'kbenali', 'VENDEUR');

-- Fournisseurs
INSERT INTO Fournisseur (idFournisseur, nomFournisseur, email) VALUES
(1, 'Asmodee',               'commandes@fournisseur.fr'),
(2, 'Distrib''Cartes Sud',   'contact@distribcartes-sud.fr'),
(3, 'Atelier Sainte-Victoire', 'atelier@sainte-victoire.fr');

-- Réceptions des livraisons fournisseurs
INSERT INTO Reception (idReception, dateReception, quantiteRecue, idFournisseur, idEmploye, idDeclinaison) VALUES
(1, '2026-11-02', 100, 1, 2, 1),    -- boosters Flammes Provençales
(2, '2026-11-02', 24,  1, 2, 6),    -- displays Flammes Provençales
(3, '2026-11-15', 30,  2, 3, 32),   -- protège-cartes noirs
(4, '2026-11-20', 4,   3, 2, 37),   -- classeurs cuir
(5, '2026-11-20', 6,   3, 2, 41);   -- tapis Champs de lavande

-- Inventaires : stockReel est le stock actuel de la déclinaison
INSERT INTO Inventaire (idInventaire, dateInventaire, stockAvant, stockReel, idEmploye, idDeclinaison) VALUES
(1, '2026-11-30', 4, 3, 1, 43),
(2, '2026-11-30', 2, 1, 1, 21),
(3, '2026-11-30', 1, 0, 1, 34);

-- Ventes en boutique : prixUnitaire = prixSolde s'il existe, sinon prix
INSERT INTO VenteBoutique (idVente, dateVente, quantite, prixUnitaire, idEmploye, idDeclinaison) VALUES
(1, '2026-11-25', 3, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 1), 2, 1),
(2, '2026-11-25', 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 11), 3, 11),
(3, '2026-11-28', 2, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 42), 2, 42),
(4, '2026-12-01', 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 54), 4, 54),
(5, '2026-12-02', 1, (SELECT COALESCE(prixSolde, prix) FROM Declinaison WHERE idDeclinaison = 20), 3, 20);

SET FOREIGN_KEY_CHECKS = 1;
