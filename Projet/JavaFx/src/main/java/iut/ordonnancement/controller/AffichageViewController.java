package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import iut.ordonnancement.service.LectureMetriques;
import iut.ordonnancement.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AffichageViewController {

    @FXML
    private ComboBox<String> algorithmeCombo;

    @FXML
    private Label attenteLabel;

    @FXML
    private Label reponseLabel;

    @FXML
    private Label makespanLabel;

    @FXML
    private Label energieConsommeeLabel;

    @FXML
    private Label energieDisponibleLabel;

    @FXML
    private Label tauxUtilisationLabel;

    private Map<String, Metriques> metriques = new HashMap<>();

    private final static Path FICHIER_METRIQUES = Path.of("../python/Outputs/metriques.csv");

    @FXML
    private void initialize() {
        algorithmeCombo.getItems().addAll("FIFO", "RR");
        algorithmeCombo.setOnAction(e -> afficherMetriques());

        chargerMetriques();
    }

    private void chargerMetriques() {
        try {
            metriques = LectureMetriques.lireMetriques(FICHIER_METRIQUES);
        } catch (IOException e) {
            System.err.println("Fichier introuvable");

        }

    }

    private void afficherMetriques() {

        String choix = algorithmeCombo.getValue();

        if (choix == null) {
            return;
        }

        Metriques m = metriques.get(choix);
        if(m == null){
            return;
        }
        attenteLabel.setText(String.valueOf(m.getTempsAttenteMoyen()));
        reponseLabel.setText(String.valueOf(m.getTempsReponseMoyen()));
        makespanLabel.setText(String.valueOf(m.getMakespan()));
        energieConsommeeLabel.setText(String.valueOf(m.getEnergieConsommeTotale()));
        energieDisponibleLabel.setText(String.valueOf(m.getEnergieDisponibleTotale()));
        tauxUtilisationLabel.setText(String.valueOf(m.getTauxUtilisation()));
    }

}
