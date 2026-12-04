package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.fx.ChartViewer;
import org.jfree.chart.renderer.category.CategoryItemRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import iut.ordonnancement.service.CalculEnergie;
import iut.ordonnancement.service.LectureAllocations;
import iut.ordonnancement.service.LectureEnergie;
import iut.ordonnancement.service.LectureMetriques;
import iut.ordonnancement.service.LectureRessources;
import iut.ordonnancement.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import java.awt.Color;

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

    @FXML
    private Pane comparaisonPane;

    @FXML
    private Pane energiePane;

    private Map<String, Metriques> metriques = new HashMap<>();

    private final static Path FICHIER_METRIQUES = Path.of("../python/Outputs/metriques.csv");

    private List<Energie> energiesFifo = new ArrayList<>();
    private List<Energie> energiesRR = new ArrayList<>();

    private final static Path FICHIER_ENERGIE = Path.of("../python/Inputs/Test01/energie.csv");
    private final static Path FICHIER_RESSOURCES = Path.of("../python/Inputs/Test01/ressources.json");
    private final static Path ALLOCATIONS_FIFO = Path.of("../python/Outputs/resultats_fifo_allocations.csv");
    private final static Path ALLOCATIONS_RR = Path.of("../python/Outputs/resultats_roundrobin_allocations.csv");

    @FXML
    private void initialize() {
        algorithmeCombo.getItems().addAll("FIFO", "RR");
        algorithmeCombo.setOnAction(e -> {
            afficherMetriques();
            afficherComparaison();
        });

        chargerMetriques();

        chargerEnergie();
        afficherEnergie();
    }

    /*
     * Charge les métriques à partir du fichier CSV.
     * @author: Lucie Machiavelli
     */
    private void chargerMetriques() {
        try {
            metriques = LectureMetriques.lireMetriques(FICHIER_METRIQUES);
        } catch (IOException e) {
            System.err.println("Fichier introuvable");

        }

    }

    /*
     * Affiche les métriques pour l'algorithme sélectionné.
     * @author: Lucie Machiavelli
     */
    private void afficherMetriques() {

        String choix = algorithmeCombo.getValue();

        //si aucun algo n'est choisi, on ne fait rien
        if (choix == null) {
            return;
        }

        //si l'algo choisi n'est pas dans la map, on ne fait rien
        Metriques m = metriques.get(choix);
        
        //on affiche les métriques dans les labels
        attenteLabel.setText(String.valueOf(m.getTempsAttenteMoyen()));
        reponseLabel.setText(String.valueOf(m.getTempsReponseMoyen()));
        makespanLabel.setText(String.valueOf(m.getMakespan()));
        energieConsommeeLabel.setText(String.valueOf(m.getEnergieConsommeTotale()));
        energieDisponibleLabel.setText(String.valueOf(m.getEnergieDisponibleTotale()));
        tauxUtilisationLabel.setText(String.valueOf(m.getTauxUtilisation()));
    }

    /*
     * Affiche la comparaison des algorithmes.
     * @author: Lucie Machiavelli
     */
    private void afficherComparaison() {

        //si le pane de comparaison n'est pas vide, on ne fait rien
        if (!comparaisonPane.getChildren().isEmpty()) {
            return;
        }
        String choix = algorithmeCombo.getValue();

        if (choix == null) {
            return;
        }

        //on crée un dataset pour le graphique
        DefaultCategoryDataset dcd = new DefaultCategoryDataset();


        //on ajoute les valeurs des métriques pour chaque algorithme dans le dataset
        for (Metriques m : metriques.values()) {
            dcd.addValue(m.getTempsAttenteMoyen(), m.getAlgorithme(), "Temps d'attente moyen");
            dcd.addValue(m.getTempsReponseMoyen(), m.getAlgorithme(), "Temps de réponse moyen");
            dcd.addValue(m.getMakespan(), m.getAlgorithme(), "Makespan");

        }


        //on crée le graphique à barres avec le dataset
        JFreeChart graphique = ChartFactory.createBarChart("Comparaison des algorithmes", "Nom", "Valeurs", dcd);

        //on récupère le renderer du graphique pour changer les couleurs des barres
        CategoryItemRenderer rend = graphique.getCategoryPlot().getRenderer();

        //on change la couleur des barres pour chaque algorithme
        int indexFifo = dcd.getRowIndex("FIFO");
        rend.setSeriesPaint(indexFifo, Color.BLUE);

        int indexRR = dcd.getRowIndex("RR");
        rend.setSeriesPaint(indexRR, Color.ORANGE);


        //on crée une vue du graphique pour l'afficher dans le pane de comparaison
        ChartViewer vue = new ChartViewer(graphique);


        //on lie la taille de la vue à la taille du pane de comparaison pour que le graphique s'adapte à la taille du pane
        vue.prefWidthProperty().bind(comparaisonPane.widthProperty());
        vue.prefHeightProperty().bind(comparaisonPane.heightProperty());


        //on ajoute la vue du graphique au pane de comparaison
        comparaisonPane.getChildren().add(vue);

    }


    /*
     * Charge les énergies à partir du fichier CSV.
     * @author: Lucie Machiavelli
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

    /*
     * Affiche l'énergie disponible et consommée par pas de temps.
     * @author: Lucie Machiavelli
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
