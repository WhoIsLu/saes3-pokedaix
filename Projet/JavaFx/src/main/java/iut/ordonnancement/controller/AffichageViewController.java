package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.fx.ChartViewer;
import org.jfree.chart.renderer.category.CategoryItemRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import iut.ordonnancement.service.LectureMetriques;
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
    private GanttProcesseurViewController ganttProcesseurVueController;

    private Map<String, Metriques> metriques = new HashMap<>();

    private final static Path FICHIER_METRIQUES = Path.of("../python/Outputs/metriques.csv");

    @FXML
    private void initialize() {
        algorithmeCombo.getItems().addAll("FIFO", "RR");
        algorithmeCombo.setOnAction(e -> {
            ganttProcesseurVueController.afficher(algorithmeCombo.getValue());
            afficherMetriques();
            afficherComparaison();
        });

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
        if (m == null) {
            return;
        }
        attenteLabel.setText(String.valueOf(m.getTempsAttenteMoyen()));
        reponseLabel.setText(String.valueOf(m.getTempsReponseMoyen()));
        makespanLabel.setText(String.valueOf(m.getMakespan()));
        energieConsommeeLabel.setText(String.valueOf(m.getEnergieConsommeTotale()));
        energieDisponibleLabel.setText(String.valueOf(m.getEnergieDisponibleTotale()));
        tauxUtilisationLabel.setText(String.valueOf(m.getTauxUtilisation()));
    }

    private void afficherComparaison() {
        if (!comparaisonPane.getChildren().isEmpty()) {
            return;
        }
        String choix = algorithmeCombo.getValue();

        if (choix == null) {
            return;
        }
        DefaultCategoryDataset dcd = new DefaultCategoryDataset();

        for (Metriques m : metriques.values()) {
            dcd.addValue(m.getTempsAttenteMoyen(), m.getAlgorithme(), "Temps d'attente moyen");
            dcd.addValue(m.getTempsReponseMoyen(), m.getAlgorithme(), "Temps de réponse moyen");
            dcd.addValue(m.getMakespan(), m.getAlgorithme(), "Makespan");

        }

        JFreeChart graphique = ChartFactory.createBarChart("Comparaison des algorithmes", "Nom", "Valeurs", dcd);

        CategoryItemRenderer rend = graphique.getCategoryPlot().getRenderer();

        int indexFifo = dcd.getRowIndex("FIFO");
        rend.setSeriesPaint(indexFifo, Color.BLUE);

        int indexRR = dcd.getRowIndex("RR");
        rend.setSeriesPaint(indexRR, Color.ORANGE);

        ChartViewer vue = new ChartViewer(graphique);

        vue.prefWidthProperty().bind(comparaisonPane.widthProperty());
        vue.prefHeightProperty().bind(comparaisonPane.heightProperty());

        comparaisonPane.getChildren().add(vue);

    }

}
