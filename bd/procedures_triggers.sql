
DROP TRIGGER IF EXISTS t_ai_reception;

DELIMITER /
CREATE TRIGGER t_ai_reception
  AFTER INSERT ON Reception
  FOR EACH ROW
  BEGIN
    UPDATE Declinaison
    SET stock = stock + NEW.quantiteRecue
    WHERE idDeclinaison = NEW.idDeclinaison;
  END /
DELIMITER ;


DROP PROCEDURE IF EXISTS getNbCommandesClient;

DELIMITER /
CREATE PROCEDURE getNbCommandesClient (IN pIdClient INT, OUT pNbCommandes INT)
BEGIN
  SELECT COUNT(*) INTO pNbCommandes
  FROM Commande
  WHERE idClient = pIdClient;
END /
DELIMITER ;


DROP PROCEDURE IF EXISTS getStockDeclinaison;

DELIMITER /
CREATE PROCEDURE getStockDeclinaison (IN pIdDeclinaison INT, OUT pStock INT)
BEGIN
  SELECT COALESCE(MAX(stock), 0) INTO pStock
  FROM Declinaison
  WHERE idDeclinaison = pIdDeclinaison;
END /
DELIMITER ;


DROP TRIGGER IF EXISTS t_bi_lignecommande;

DELIMITER /
CREATE TRIGGER t_bi_lignecommande
  BEFORE INSERT ON LigneCommande
  FOR EACH ROW
  BEGIN
    DECLARE vStock INT;

    SELECT stock INTO vStock
    FROM Declinaison
    WHERE idDeclinaison = NEW.idDeclinaison;

    IF NEW.quantite > vStock THEN
      SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Quantité commandée supérieure au stock disponible';
    END IF;
  END /
DELIMITER ;
