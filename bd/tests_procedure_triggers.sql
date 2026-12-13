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
