package iut.ordonnancement.controller;

import iut.ordonnancement.service.Navigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;

/**
 * Controleur de la vue principale.
 *
 * @author Vincent Pacoret
 */
public class MainViewController {

    @FXML 
    private BorderPane rootPane;

    @FXML
    private void ouvrirConfiguration(ActionEvent event) {
        Navigation.naviguer(rootPane,"/iut/ordonnancement/fxml/ConfigurationView.fxml","Configuration de l'ordonnanceur");
    }

    @FXML
    private void ouvrirAffichage(ActionEvent event) {
        Navigation.naviguer(rootPane,"/iut/ordonnancement/fxml/AffichageView.fxml","Affichage de l'ordonnanceur");
    }

    @FXML
    private void quitterApplication() {
        javafx.application.Platform.exit();
    }


    @FXML
    private void afficherAPropos() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("À propos");
        alert.setHeaderText("Visualisation des ordonnancements");

        alert.setContentText(
            "Application développée dans le cadre de la SAÉ S3.01.\n\n"
            + "Algorithmes : FIFO et Round Robin."
        );

        alert.showAndWait();
    }
}