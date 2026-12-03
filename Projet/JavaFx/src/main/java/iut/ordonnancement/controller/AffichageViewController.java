package iut.ordonnancement.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import iut.ordonnancement.model.Processus;
import iut.ordonnancement.service.GanttProcessusService;

public class AffichageViewController {

    @FXML
    private TableView<Processus> processusTable;

    @FXML
    private TableColumn<Processus, String> idColumn;

    @FXML
    private TableColumn<Processus, Integer> soumissionColumn;

    @FXML
    private TableColumn<Processus, Integer> debutColumn;

    @FXML
    private TableColumn<Processus, Integer> finColumn;

    @FXML
    private TableColumn<Processus, Integer> ramColumn;

    @FXML
    private TableColumn<Processus, Integer> dureeColumn;

    @FXML
    private ComboBox<String> algorithmeCombo;

    @FXML
    private Pane ganttProcessusPane;

    @FXML
    private ComboBox<String> processusCombo;

    private final GanttProcessusService ganttService = new GanttProcessusService();

    private final ObservableList<Processus> listeProcessus = FXCollections.observableArrayList();

    private static final String DOSSIER_RESULTATS = "Projet/python/Outputs/";


    @FXML
    public void initialize() {

        configurerColonnes();

        processusTable.setItems(listeProcessus);

        // Liste des algorithmes disponibles
        algorithmeCombo.setItems(FXCollections.observableArrayList("FIFO","Round Robin"));

        algorithmeCombo.setValue("FIFO");

        chargerProcessus();

        //Gantt
        processusCombo.setItems(FXCollections.observableArrayList("Tous les processus","P1","P2","P3"));
        processusCombo.setValue("Tous les processus");
        processusCombo.setOnAction(event -> actualiserGantt());

        actualiserGantt();

    }

    private void configurerColonnes() {

        idColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getIdProcessus()));

        soumissionColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDateSoumission()).asObject());

        debutColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDateDebut()).asObject());

        finColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDateFin()).asObject());

        ramColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getRamNecessaire()).asObject());

        dureeColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getDuree()).asObject());
    }


    @FXML
    private void chargerProcessus() {

        listeProcessus.clear();

        String algorithme = algorithmeCombo.getValue();

        if (algorithme == null) {
            return;
        } else if (algorithme.equals("Round Robin")){
            algorithme="roundrobin";
        }

        String fichier = DOSSIER_RESULTATS + "resultats_" + algorithme.toLowerCase().trim() + "_global.csv";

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

                listeProcessus.add(new Processus(id,soumission,debut,fin,ram));
            }

        } catch (IOException e) {

            System.err.println("Impossible de lire : " + fichier);
            e.printStackTrace();
        }
    }

    @FXML
    private void actualiserProcessus() {
        chargerProcessus();
        actualiserGantt();
    }

    @FXML
    private void actualiserGantt() {

        String selection = processusCombo.getValue();

        if (selection == null) {
            return;
        }

        List<Processus> processusAffiches = listeProcessus.stream().filter(p -> selection.equals("Tous les processus") || p.getIdProcessus().equals(selection)).map(p -> new Processus(
            p.getIdProcessus(),
            p.getDateSoumission(),
            p.getDateDebut(),
            p.getDateFin(),
            p.getRamNecessaire()
        )).toList();

        ganttService.dessinerGantt(ganttProcessusPane, processusAffiches);
    }


}