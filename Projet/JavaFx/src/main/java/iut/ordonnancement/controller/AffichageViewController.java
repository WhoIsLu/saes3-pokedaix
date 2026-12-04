package iut.ordonnancement.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AffichageViewController {

    @FXML
    private ComboBox<String> algorithmeCombo;

    //controller de l'onglet Métriques 
    @FXML
    private MetriquesViewController metriquesViewController;

    @FXML
    private void initialize() {
        algorithmeCombo.getItems().addAll("FIFO", "RR");

        //on donne la combo à l'onglet Métriques
        metriquesViewController.setAlgorithmeCombo(algorithmeCombo);
    }

}
