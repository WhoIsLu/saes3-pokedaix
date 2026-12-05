package iut.ordonnancement.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.Processus;

public class AffichageViewController {

    @FXML
    private ComboBox<String> algorithmeCombo;

    private final List<Processus> listeProcessus = new ArrayList<>();

    private static final String DOSSIER_RESULTATS = "Projet/python/Outputs/";

    //controllers des onglets 
    @FXML
    private MetriquesViewController metriquesViewController;
    @FXML
    private ProcessusTabController       processusTabController;
    @FXML
    private GanttProcessusTabController  ganttProcessusTabController;

    @FXML
    private void initialize() {
        algorithmeCombo.getItems().addAll("FIFO", "RR");

        //on donne la combo à l'onglet Métriques
        metriquesViewController.setAlgorithmeCombo(algorithmeCombo);
    
        algorithmeCombo.setItems(FXCollections.observableArrayList("FIFO", "Round Robin"));
        algorithmeCombo.setValue("FIFO");
        algorithmeCombo.setOnAction(e -> {
            chargerProcessus();
            rafraichirOnglets();
        });
        chargerProcessus();
        rafraichirOnglets();
    }

    /** Pousse la liste courante vers les composants enfants. */
    private void rafraichirOnglets() {
        processusTabController.setProcessus(listeProcessus);
        ganttProcessusTabController.setProcessus(listeProcessus);
    }

    private void chargerProcessus() {
        listeProcessus.clear();

        String algorithme = algorithmeCombo.getValue();
        if (algorithme == null) {
            return;
        } else if (algorithme.equals("Round Robin")) {
            algorithme = "roundrobin";
        }

        String fichier = DOSSIER_RESULTATS + "resultats_"
                + algorithme.toLowerCase().trim() + "_global.csv";

        try (BufferedReader lecteur = new BufferedReader(new FileReader(fichier))) {
            lecteur.readLine(); // en-tête
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                String[] valeurs = ligne.split(",");
                if (valeurs.length < 5) continue;

                listeProcessus.add(new Processus(
                        valeurs[0],
                        Integer.parseInt(valeurs[1]),
                        Integer.parseInt(valeurs[2]),
                        Integer.parseInt(valeurs[3]),
                        Integer.parseInt(valeurs[4])));
            }
        } catch (IOException e) {
            System.err.println("Impossible de lire : " + fichier);
            e.printStackTrace();
        }
    }

    @FXML
    private void actualiserProcessus() {
        chargerProcessus();
        rafraichirOnglets();
    }
}