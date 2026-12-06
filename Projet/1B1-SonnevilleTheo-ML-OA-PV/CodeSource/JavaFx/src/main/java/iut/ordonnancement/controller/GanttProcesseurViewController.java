package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.Allocation;
import iut.ordonnancement.model.Configuration;
import iut.ordonnancement.service.GanttProcesseurService;
import iut.ordonnancement.service.LectureAllocations;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

/**
 * Controleur de l'onglet Gantt par processeur.
 *
 * @author Anas OUQUA
 */
public class GanttProcesseurViewController {

    private final String DOSSIER = Configuration.getDossierOutputs() + "/";
    private static final String TOUS = "Tous les processeurs";

    @FXML
    private Pane ganttProcesseurPane;
    @FXML
    private ComboBox<String> processeurCombo;
    @FXML
    private TextField debutFenetreField;
    @FXML
    private TextField finFenetreField;

    private GanttProcesseurService service = new GanttProcesseurService();
    private List<Allocation> allocations = new ArrayList<>();

    /**
     * Initialise la vue.
     */
    @FXML
    private void initialize() {
        processeurCombo.setOnAction(e -> dessiner());
        debutFenetreField.setOnAction(e -> dessiner());
        finFenetreField.setOnAction(e -> dessiner());
    }

    /**
     * Affiche le Gantt de l'algorithme choisi.
     *
     * @param algo l'algorithme (FIFO ou RR)
     */
    public void afficher(String algo) {
        String nom = algo.toLowerCase();
        if (algo.equals("RR")) {
            nom = "roundrobin";
        }

        Path fichier = Path.of(DOSSIER + "resultats_" + nom + "_allocations.csv");

        try {
            allocations = LectureAllocations.lireAllocations(fichier);
        } catch (IOException e) {
            allocations = new ArrayList<>();
            System.out.println("Fichier introuvable : " + fichier);
        }

        remplirProcesseurs();
        dessiner();
    }

    /** Remplit la liste des processeurs avec "Tous" et chaque CPU. */
    private void remplirProcesseurs() {
        processeurCombo.getItems().clear();
        processeurCombo.getItems().add(TOUS);

        for (Allocation a : allocations) {
            if (!processeurCombo.getItems().contains(a.getProcesseur())) {
                processeurCombo.getItems().add(a.getProcesseur());
            }
        }
        processeurCombo.setValue(TOUS);
    }

    /** Redessine le Gantt avec le processeur et la fenêtre choisis. */
    private void dessiner() {
        String choix = processeurCombo.getValue();
        String processeur = null;
        if (choix != null && !choix.equals(TOUS)) {
            processeur = choix;
        }

        int debut = lireEntier(debutFenetreField, 0);
        int fin = lireEntier(finFenetreField, tempsMax());
        if (fin <= debut) {
            debut = 0;
            fin = tempsMax();
        }

        service.dessinerGantt(ganttProcesseurPane, allocations, processeur, debut, fin);
    }

    /** 
     *  Retourne la date de fin la plus grande parmi les allocations.
     * 
     * @return la date de fin la plus grande parmi les allocations 
     */
    private int tempsMax() {
        int max = 0;
        for (Allocation a : allocations) {
            if (a.getDateFin() > max) {
                max = a.getDateFin();
            }
        }
        return max;
    }

    /**
     * Lit un nombre dans un champ de texte.
     *
     * @param champ           le champ à lire
     * @param valeurParDefaut la valeur si le champ est vide ou invalide
     * @return le nombre lu
     */
    private int lireEntier(TextField champ, int valeurParDefaut) {
        String texte = champ.getText().trim();
        if (texte.isEmpty()) {
            return valeurParDefaut;
        }
        try {
            return Integer.parseInt(texte);
        } catch (NumberFormatException e) {
            return valeurParDefaut;
        }
    }
}