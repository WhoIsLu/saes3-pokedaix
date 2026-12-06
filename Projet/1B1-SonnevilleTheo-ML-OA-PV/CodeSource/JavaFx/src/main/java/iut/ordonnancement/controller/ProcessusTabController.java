package iut.ordonnancement.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;

import iut.ordonnancement.model.Processus;

/**
 * Controleur de l'onglet Liste des processus.
 *
 * @author Vincent Pacoret
 */
public class ProcessusTabController {

    @FXML private TableView<Processus> processusTable;
    @FXML private TableColumn<Processus, String>  idColumn;
    @FXML private TableColumn<Processus, Integer> soumissionColumn;
    @FXML private TableColumn<Processus, Integer> debutColumn;
    @FXML private TableColumn<Processus, Integer> finColumn;
    @FXML private TableColumn<Processus, Integer> ramColumn;
    @FXML private TableColumn<Processus, Integer> dureeColumn;

    private final ObservableList<Processus> listeProcessus = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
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

        processusTable.setItems(listeProcessus);
    }

    /** Appelée par le contrôleur parent pour (re)charger les données. */
    public void setProcessus(List<Processus> processus) {
        listeProcessus.setAll(processus);
    }
}