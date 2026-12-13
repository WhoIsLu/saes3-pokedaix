USE pokedaix;

SHOW TRIGGERS WHERE `Table` = 'Reception';
-- stock = 120
SELECT idDeclinaison, stock FROM Declinaison WHERE idDeclinaison = 1;

-- réception de 10 boosters (fournisseur 1 Asmodee, employé 2 Armand)
INSERT INTO Reception (idReception, dateReception, quantiteRecue, idFournisseur, idEmploye, idDeclinaison)
VALUES (6, CURDATE(), 10, 1, 2, 1);

-- stock après = 130 
SELECT idDeclinaison, stock FROM Declinaison WHERE idDeclinaison = 1;


SHOW PROCEDURE STATUS WHERE Db = DATABASE();
-- Commandes de Sophie Martin (client 1) = 3 lignes attendues (commandes 1, 6, 17)
SELECT idCommande, idClient, statut FROM Commande WHERE idClient = 1;

-- Appel = 3 attendu
CALL getNbCommandesClient(1, @nb);
SELECT @nb;

-- client 10, Antoine Faure = 1 attendu (1 commande)
CALL getNbCommandesClient(10, @nb);
SELECT @nb;

-- Client inexistant = 0 attendu
CALL getNbCommandesClient(99, @nb);
SELECT @nb;

-- ---------- Procédure getStockDeclinaison ----------
SHOW PROCEDURE STATUS WHERE Db = DATABASE() AND Name = 'getStockDeclinaison';

-- Déclinaison 9 (Coffret Dresseur d'Élite) : stock = 8
SELECT idDeclinaison, stock FROM Declinaison WHERE idDeclinaison = 9;
-- Appel = 8 attendu
CALL getStockDeclinaison(9, @stock);
SELECT @stock;

-- Déclinaison 7 (en rupture) = 0 attendu
CALL getStockDeclinaison(7, @stock);
SELECT @stock;

-- Déclinaison inexistante = 0 attendu
CALL getStockDeclinaison(999, @stock);
SELECT @stock;


-- ---------- Trigger de contrainte t_bi_lignecommande ----------
SHOW TRIGGERS WHERE `Table` = 'LigneCommande';

-- Cas accepté : 2 coffrets (déclinaison 9, stock 8) dans la commande 1
INSERT INTO LigneCommande (idCommande, idDeclinaison, quantite, prixUnitaire)
VALUES (1, 9, 2, 49.90);
-- 1 ligne attendue
SELECT idCommande, idDeclinaison, quantite FROM LigneCommande WHERE idCommande = 1 AND idDeclinaison = 9;

-- Cas refusé : 1 article de la déclinaison 7 (stock 0)
-- Erreur attendue : "Quantité commandée supérieure au stock disponible"
INSERT INTO LigneCommande (idCommande, idDeclinaison, quantite, prixUnitaire)
VALUES (1, 7, 1, 199.90);
-- 0 ligne attendue : l'insertion a été refusée
SELECT idCommande, idDeclinaison, quantite FROM LigneCommande WHERE idCommande = 1 AND idDeclinaison = 7;

-- Remise en état de la base (suppression de la ligne du cas accepté)
DELETE FROM LigneCommande WHERE idCommande = 1 AND idDeclinaison = 9;
