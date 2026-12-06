package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.fx.ChartViewer;
import org.jfree.chart.renderer.category.CategoryItemRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import iut.ordonnancement.service.CalculEnergie;
import iut.ordonnancement.service.LectureAllocations;
import iut.ordonnancement.service.LectureEnergie;
import iut.ordonnancement.service.LectureRessources;
import iut.ordonnancement.model.*;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import java.awt.Color;

/**
 * Controleur de l'onglet Énergie.
 *
 * @author Lucie Machiavelli
 */
public class EnergieViewController {

    @FXML
    private Pane energiePane;

    private List<Energie> energiesFifo = new ArrayList<>();
    private List<Energie> energiesRR = new ArrayList<>();

    private final Path FICHIER_ENERGIE = Configuration.getDossierInputs().resolve("energie.csv");
    private final Path FICHIER_RESSOURCES = Configuration.getDossierInputs().resolve("ressources.json");
    private final Path ALLOCATIONS_FIFO = Configuration.getDossierOutputs().resolve("resultats_fifo_allocations.csv");
    private final Path ALLOCATIONS_RR = Configuration.getDossierOutputs().resolve("resultats_roundrobin_allocations.csv");

    /**
     * Initialise la vue.
     * @author Lucie Machiavelli
     */
    @FXML
    private void initialize() {
        chargerEnergie();
        afficherEnergie();
    }

    /**
     * Charge les énergies à partir du fichier CSV.
     * @author Lucie Machiavelli
     */
    private void chargerEnergie() {

        //on lit l'énergie par processeur à partir du fichier JSON
        try {
            int parProc = LectureRessources.lireEnergieParProc(FICHIER_RESSOURCES);

            energiesFifo = LectureEnergie.lireEnergie(FICHIER_ENERGIE);
            energiesRR = LectureEnergie.lireEnergie(FICHIER_ENERGIE);

            List<Allocation> allocFifo = LectureAllocations.lireAllocations(ALLOCATIONS_FIFO);
            List<Allocation> allocRR = LectureAllocations.lireAllocations(ALLOCATIONS_RR);

            CalculEnergie.calculerConsommation(energiesFifo, allocFifo, parProc);
            CalculEnergie.calculerConsommation(energiesRR, allocRR, parProc);
        } catch (IOException e) {
            System.err.println("Fichier introuvable : " + e.getMessage());
            energiesFifo = new ArrayList<>();
            energiesRR = new ArrayList<>();
        }
    }

    /**
     * Affiche l'énergie disponible et consommée par pas de temps.
     * @author Lucie Machiavelli
     */
    private void afficherEnergie() {

        //si le pane d'énergie n'est pas vide, on ne fait rien
        if (!energiePane.getChildren().isEmpty()) {
            return;
        }
        //on crée un dataset pour le graphique
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();


        //on ajoute les valeurs de l'énergie disponible et consommée pour chaque instant dans le dataset
        for (int i = 0; i < energiesRR.size(); i++) {
            String instant = String.valueOf(energiesRR.get(i).getInstant());
            dataset.addValue(energiesRR.get(i).getEnergieDisponible(), "Disponible", instant);
            dataset.addValue(energiesFifo.get(i).getEnergieConsommee(), "FIFO", instant);
            dataset.addValue(energiesRR.get(i).getEnergieConsommee(), "RR", instant);
        }

        //on crée le graphique à lignes avec le dataset
        JFreeChart graphique = ChartFactory.createLineChart(
                "Énergie disponible et consommée par pas de temps", "Instant", "Énergie", dataset);

        //on récupère le renderer du graphique pour changer les couleurs des lignes
        CategoryItemRenderer rend = graphique.getCategoryPlot().getRenderer();


        //on change la couleur des lignes pour chaque série
        int indexDispo = dataset.getRowIndex("Disponible");
        rend.setSeriesPaint(indexDispo, new Color(0, 150, 0));

        int indexFifo = dataset.getRowIndex("FIFO");
        rend.setSeriesPaint(indexFifo, Color.BLUE);
        

        int indexRR = dataset.getRowIndex("RR");
        rend.setSeriesPaint(indexRR, Color.ORANGE);



        //on crée une vue du graphique pour l'afficher dans le pane d'énergie
        ChartViewer vue = new ChartViewer(graphique);
        vue.prefWidthProperty().bind(energiePane.widthProperty());
        vue.prefHeightProperty().bind(energiePane.heightProperty());

        //on ajoute la vue du graphique au pane d'énergie
        energiePane.getChildren().add(vue);
    }

}
