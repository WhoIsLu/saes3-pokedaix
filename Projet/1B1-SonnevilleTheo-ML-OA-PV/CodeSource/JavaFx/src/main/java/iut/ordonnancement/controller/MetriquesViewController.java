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

/**
 * Controleur de l'onglet Métriques.
 *
 * @author Lucie Machiavelli
 */
public class MetriquesViewController {

    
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

    private Map<String, Metriques> metriques = new HashMap<>();

    private final Path FICHIER_METRIQUES = Configuration.getDossierOutputs().resolve("metriques.csv");

    @FXML
    private void initialize() {
        chargerMetriques();
    }

    /**
     * Reçoit la combo des algorithmes depuis AffichageViewController.
     * 
     * @author Lucie Machiavelli
     */
    public void setAlgorithmeCombo(ComboBox<String> algorithmeCombo) {
        this.algorithmeCombo = algorithmeCombo;
        algorithmeCombo.setOnAction(e -> {
            afficherMetriques();
            afficherComparaison();
        });
    }

    /**
     * Charge les métriques à partir du fichier CSV.
     * 
     * @author Lucie Machiavelli
     */
    private void chargerMetriques() {
        try {
            metriques = LectureMetriques.lireMetriques(FICHIER_METRIQUES);
        } catch (IOException e) {
            System.err.println("Fichier introuvable");

        }

    }

    /**
     * Affiche les métriques pour l'algorithme sélectionné.
     * 
     * @author Lucie Machiavelli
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

    /**
     * Affiche la comparaison des algorithmes.
     * 
     * @author  Lucie Machiavelli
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

}
