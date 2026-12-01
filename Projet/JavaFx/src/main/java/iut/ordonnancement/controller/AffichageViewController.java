package iut.ordonnancement.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import iut.ordonnancement.model.ProcessusAffichage;

public class AffichageViewController {

    @FXML
    private TableView<ProcessusAffichage> processusTable;

    @FXML
    private TableColumn<ProcessusAffichage, String> idColumn;

    @FXML
    private TableColumn<ProcessusAffichage, Integer> soumissionColumn;

    @FXML
    private TableColumn<ProcessusAffichage, Integer> debutColumn;

    @FXML
    private TableColumn<ProcessusAffichage, Integer> finColumn;

    @FXML
    private TableColumn<ProcessusAffichage, Integer> ramColumn;

    @FXML
    private TableColumn<ProcessusAffichage, Integer> dureeColumn;

    @FXML
    private ComboBox<String> algorithmeCombo;

    private final ObservableList<ProcessusAffichage> listeProcessus = FXCollections.observableArrayList();

    private static final String DOSSIER_RESULTATS = "Projet/python/Outputs/";


    @FXML
    public void initialize() {

        configurerColonnes();

        processusTable.setItems(listeProcessus);

        // Liste des algorithmes disponibles
        algorithmeCombo.setItems(FXCollections.observableArrayList("FIFO","Round Robin"));

        algorithmeCombo.setValue("FIFO");

        chargerProcessus();
    }

    private void configurerColonnes() {

        idColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getId()));

        soumissionColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getSoumission()).asObject());

        debutColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDebut()).asObject());

        finColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getFin()).asObject());

        ramColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getRam()).asObject());

        dureeColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDuree()).asObject());
    }


    @FXML
    private void chargerProcessus() {

        listeProcessus.clear();

        String algorithme = algorithmeCombo.getValue();

        if (algorithme == null) {
            return;
        }

        String fichier = DOSSIER_RESULTATS + "resultats_" + algorithme.toLowerCase() + "_global.csv";

        try (BufferedReader lecteur = new BufferedReader(new FileReader(fichier))) {

            String ligne;

            // Ignorer l'en-tête
            lecteur.readLine();

            while ((ligne = lecteur.readLine()) != null) {

                String[] valeurs = ligne.split(",");

                if (valeurs.length < 5) {
                    continue;
                }

                String id = valeurs[0];
                int soumission = Integer.parseInt(valeurs[1]);
                int debut = Integer.parseInt(valeurs[2]);
                int fin = Integer.parseInt(valeurs[3]);
                int ram = Integer.parseInt(valeurs[4]);

                int duree = fin - debut;

                listeProcessus.add(new ProcessusAffichage(id,soumission,debut,fin,ram,duree));
            }

        } catch (IOException e) {

            System.err.println("Impossible de lire : " + fichier);
            e.printStackTrace();
        }
    }

    @FXML
    private void actualiserProcessus() {
        chargerProcessus();
    }

}