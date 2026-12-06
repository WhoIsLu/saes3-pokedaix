package iut.ordonnancement.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.Processus;
import iut.ordonnancement.service.GanttProcessusService;

/**
 * Controleur de l'onglet Gantt par processus.
 *
 * @author Vincent Pacoret
 */
public class GanttProcessusTabController {

    private static final String TOUS = "Tous les processus";

    @FXML private ComboBox<String> processusCombo;
    @FXML private Pane ganttProcessusPane;

    private final GanttProcessusService ganttService = new GanttProcessusService();
    private List<Processus> listeProcessus = new ArrayList<>();

    @FXML
    public void initialize() {
        processusCombo.setValue(TOUS);
        processusCombo.setOnAction(event -> actualiserGantt());
    }

    /** Appelée par le contrôleur parent quand la liste change. */
    public void setProcessus(List<Processus> processus) {
        this.listeProcessus = (processus == null) ? new ArrayList<>() : processus;

        List<String> options = new ArrayList<>();
        options.add(TOUS);
        for (Processus p : this.listeProcessus) {
            options.add(p.getIdProcessus());
        }

        processusCombo.setItems(FXCollections.observableArrayList(options));
        processusCombo.setValue(TOUS);

        actualiserGantt();
    }

    private void actualiserGantt() {
        String selection = processusCombo.getValue();
        if (selection == null) {
            return;
        }

        List<Processus> processusAffiches = listeProcessus.stream()
                .filter(p -> TOUS.equals(selection)
                        || p.getIdProcessus().equals(selection))
                .map(p -> new Processus(
                        p.getIdProcessus(),
                        p.getDateSoumission(),
                        p.getDateDebut(),
                        p.getDateFin(),
                        p.getRamNecessaire()))
                .toList();

        ganttService.dessinerGantt(ganttProcessusPane, processusAffiches);
    }
}