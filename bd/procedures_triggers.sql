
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
