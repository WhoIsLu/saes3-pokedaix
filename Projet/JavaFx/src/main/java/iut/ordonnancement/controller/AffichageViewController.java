package iut.ordonnancement.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.Configuration;
import iut.ordonnancement.model.Processus;
import iut.ordonnancement.service.Navigation;

public class AffichageViewController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private ComboBox<String> algorithmeCombo;

    private final List<Processus> listeProcessus = new ArrayList<>();

    private final String DOSSIER_RESULTATS = Configuration.getDossierOutputs() + "/";

    // controllers des onglets
    @FXML
    private MetriquesViewController metriquesViewController;
    @FXML
    private ProcessusTabController processusTabController;
    @FXML
    private GanttProcessusTabController ganttProcessusTabController;
    @FXML
    private GanttProcesseurViewController ganttProcesseurVueController;

    @FXML
    private ComboBox<String> testCombo;

    @FXML
    private void initialize() {
        // choix du test : on recharge la page pour que tous les onglets relisent le bon dossier
        testCombo.getItems().setAll(Configuration.listerTests());
        testCombo.setValue(Configuration.getTest());
        testCombo.setOnAction(e -> {
            Configuration.setTest(testCombo.getValue());
            Navigation.naviguer(rootPane, "/iut/ordonnancement/fxml/AffichageView.fxml", "Résultats de l'ordonnancement");
        });

        algorithmeCombo.getItems().addAll("FIFO", "RR");

        // on donne la combo à l'onglet Métriques
        metriquesViewController.setAlgorithmeCombo(algorithmeCombo);
        algorithmeCombo.valueProperty().addListener((obs, ancien, nouveau) -> ganttProcesseurVueController.afficher(nouveau));
    }

    /** Pousse la liste courante vers les composants enfants. */
    private void rafraichirOnglets() {
        processusTabController.setProcessus(listeProcessus);
        ganttProcessusTabController.setProcessus(listeProcessus);
    }

    private void chargerProcessus() {
        listeProcessus.clear();

        String algorithme = algorithmeCombo.getValue();
        if (algorithme == null) {
            return;
        } else if (algorithme.equals("RR")) {
            algorithme = "roundrobin";
        }

        String fichier = DOSSIER_RESULTATS + "resultats_"
                + algorithme.toLowerCase().trim() + "_global.csv";

        try (BufferedReader lecteur = new BufferedReader(new FileReader(fichier))) {
            lecteur.readLine(); // en-tête
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                String[] valeurs = ligne.split(",");
                if (valeurs.length < 5)
                    continue;

                listeProcessus.add(new Processus(
                        valeurs[0],
                        Integer.parseInt(valeurs[1]),
                        Integer.parseInt(valeurs[2]),
                        Integer.parseInt(valeurs[3]),
                        Integer.parseInt(valeurs[4])));
            }
        } catch (IOException e) {
            System.err.println("Impossible de lire : " + fichier);
            e.printStackTrace();
        }
    }

    @FXML
    private void actualiserProcessus() {
        chargerProcessus();
        rafraichirOnglets();
    }

    @FXML
    private void ouvrirAccueil() {
        Navigation.naviguer(rootPane, "/iut/ordonnancement/fxml/MainView.fxml", "Configuration de l'ordonnanceur");
    }

    @FXML
    private void ouvrirConfiguration(ActionEvent event) {
        Navigation.naviguer(rootPane, "/iut/ordonnancement/fxml/ConfigurationView.fxml",
                "Configuration de l'ordonnanceur");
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
                        + "Algorithmes : FIFO et Round Robin.");

        alert.showAndWait();
    }

}