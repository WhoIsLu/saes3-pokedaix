package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import iut.ordonnancement.model.Allocation;
import iut.ordonnancement.service.GanttProcesseurService;
import iut.ordonnancement.service.LectureAllocations;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;

/**
 * Controleur de l'onglet Gantt par processeur.
 *
 * @author Anas OUQUA
 */
public class GanttProcesseurViewController {

    private static final String DOSSIER = "../python/Outputs/";

    @FXML
    private Pane ganttProcesseurPane;

    private GanttProcesseurService service = new GanttProcesseurService();

    public void afficher(String algo) {
        String nom = algo.toLowerCase();
        if (algo.equals("RR")) {
            nom = "roundrobin";
        }

        Path fichier = Path.of(DOSSIER + "resultats_" + nom + "_allocations.csv");

        try {
            List<Allocation> allocations = LectureAllocations.lireAllocations(fichier);
            service.dessinerGantt(ganttProcesseurPane, allocations);
        } catch (IOException e) {
            System.out.println("Fichier introuvable : " + fichier);
        }
    }
}