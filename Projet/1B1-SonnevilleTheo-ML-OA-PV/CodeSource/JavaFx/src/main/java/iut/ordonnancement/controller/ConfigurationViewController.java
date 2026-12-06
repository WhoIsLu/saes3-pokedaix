package iut.ordonnancement.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import iut.ordonnancement.model.Configuration;
import iut.ordonnancement.service.PythonService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/** Contrôleur de la page de configuration (ConfigurationView.fxml). 
 * 
 * @author Theo Sonneville
*/
public class ConfigurationViewController {

    // Dossier du programme Python, à côté du dossier JavaFx/ d'où l'application est lancée. 
    private final Path DOSSIER_PYTHON = Configuration.getDossierPython();

    // différentes parties de l'interface graphique
    @FXML private TextField processusField, ressourcesField, energieField;
    @FXML private TextField globalFifoField, allocationsFifoField, globalRrField, allocationsRrField, metriquesField;
    @FXML private CheckBox fifoCheck, rrCheck;
    @FXML private Spinner<Integer> quantumSpinner;
    @FXML private Button lancerButton;
    @FXML private Label statusLabel;
    @FXML private TextArea sortiePythonArea;
    @FXML private ComboBox<String> testCombo;

    private Map<String, TextField> champs;

    /** 
     * Initialise le contrôleur. 
     * appelée automatiquement par JavaFX après que les champs ont été initialisés.
    */
    @FXML
    private void initialize() {
        // associe chaque clé de config.txt à un champ de texte
        champs = Map.of(
                Configuration.PROCESSUS, processusField,
                Configuration.RESSOURCES, ressourcesField,
                Configuration.ENERGIE, energieField,
                Configuration.GLOBAL_FIFO, globalFifoField,
                Configuration.ALLOCATIONS_FIFO, allocationsFifoField,
                Configuration.GLOBAL_RR, globalRrField,
                Configuration.ALLOCATIONS_RR, allocationsRrField,
                Configuration.METRIQUES, metriquesField);

        // configure le spinner pour le quantum (valeurs de 1 à 100, valeur provisoire 2)
        quantumSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 2));
        quantumSpinner.disableProperty().bind(rrCheck.selectedProperty().not()); // quantum utile seulement pour RR

        // choix du test : on recharge le config.txt du test choisi
        testCombo.getItems().setAll(Configuration.listerTests());
        testCombo.setValue(Configuration.getTest());
        testCombo.setOnAction(e -> {
            Configuration.setTest(testCombo.getValue());
            chargerConfiguration();
        });

        chargerConfiguration();
    }

    /** 
     * Charge la configuration à partir du fichier config.txt.
     */
    private void chargerConfiguration() {
        try {
            Configuration config = Configuration.lire(fichierConfig());
            // met à jour les champs de texte avec les valeurs lues
            champs.forEach((cle, champ) -> champ.setText(config.get(cle)));
            // coche les cases des algorithmes selon la configuration récupérée
            fifoCheck.setSelected(config.get(Configuration.ALGORITHMES).contains("FIFO"));
            rrCheck.setSelected(config.get(Configuration.ALGORITHMES).contains("RR"));
            // met à jour le spinner du quantum selon la configuration récupérée (valeur par défaut 2 si non définie)
            quantumSpinner.getValueFactory().setValue(Integer.parseInt(config.get(Configuration.QUANTUM)));
            afficherStatut("Configuration chargée.", false);
        } catch (IOException | NumberFormatException e) {
            afficherStatut("Impossible de lire config.txt : " + e.getMessage(), true);
        }
    }

    /** 
     * Écrit le contenu des champs dans config.txt. Renvoie false en cas de problème. 
     * 
     * @return true si la configuration a été sauvegardée avec succès, false sinon
    */
    private boolean sauvegarderConfiguration() {
        List<String> algorithmes = new ArrayList<>();
        if (fifoCheck.isSelected()) algorithmes.add("FIFO");
        if (rrCheck.isSelected()) algorithmes.add("RR");
        if (algorithmes.isEmpty()) {
            afficherStatut("Choisissez au moins un algorithme.", true);
            return false;
        }

        try {
            Configuration config = Configuration.lire(fichierConfig()); 
            // met à jour la configuration avec les valeurs entrées dans l'interface
            champs.forEach((cle, champ) -> config.set(cle, champ.getText().trim()));
            config.set(Configuration.ALGORITHMES, String.join(",", algorithmes));
            config.set(Configuration.QUANTUM, String.valueOf(quantumSpinner.getValue()));
            // écrit la configuration dans le fichier config.txt
            config.ecrire(fichierConfig());
            return true;
        } catch (IOException e) {
            afficherStatut("Impossible d'écrire config.txt : " + e.getMessage(), true);
            return false;
        }
    }


    /** 
     * Gère l'événement de clic sur le bouton "Enregistrer Configuration". 
     * 
     */
    @FXML
    private void enregistrerConfiguration() {
        if (sauvegarderConfiguration()) {
            afficherStatut("Configuration enregistrée dans " + fichierConfig(), false);
        }
    }

    /** 
     * Gère l'événement de clic sur le bouton "Lancer Python". 
     * 
     */
    @FXML
    private void lancerPython() {
        if (!sauvegarderConfiguration()) {
            return;
        }
        lancerButton.setDisable(true);
        afficherStatut("Exécution de Python en cours...", false);

        // On lance le python dans un autre thread pour ne pas figer la fenêtre
        new Thread(() -> {
            try {
                String sortie = PythonService.lancer(DOSSIER_PYTHON);
                // Platform.runLater sert à revenir dans le thread de JavaFX pour modifier l'interface.
                Platform.runLater(() -> finExecution(sortie, "Ordonnancement terminé, résultats dans Outputs/.", false));
            } catch (IOException | InterruptedException e) {
                Platform.runLater(() -> finExecution(e.getMessage(), "Échec de l'exécution de Python.", true));
            }
        }).start();
    }

    /** Termine l'exécution de Python et met à jour l'interface.
     * 
     * @param sortiePython le texte affiché par le programme Python
     * @param statut le message de statut à afficher
     * 
     * @param erreur true s'il y a eu une erreur, false sinon
     */
    private void finExecution(String sortiePython, String statut, boolean erreur) {
        sortiePythonArea.setText(sortiePython);
        afficherStatut(statut, erreur);
        lancerButton.setDisable(false);
    }

    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier de processus. 
     */
    @FXML private void choisirProcessus()       { choisirFichier(processusField, "Inputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier de ressources. 
     */
    @FXML private void choisirRessources()      { choisirFichier(ressourcesField, "Inputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier d'énergie. 
     */
    @FXML private void choisirEnergie()         { choisirFichier(energieField, "Inputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier global FIFO. 
     */
    @FXML private void choisirGlobalFifo()      { choisirFichier(globalFifoField, "Outputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier d'allocations FIFO. 
     */
    @FXML private void choisirAllocationsFifo() { choisirFichier(allocationsFifoField, "Outputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier global RoundRobin. 
     */
    @FXML private void choisirGlobalRr()        { choisirFichier(globalRrField, "Outputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier d'allocations RoundRobin. 
     */
    @FXML private void choisirAllocationsRr()   { choisirFichier(allocationsRrField, "Outputs"); }
    /** 
     * Gère l'événement de clic sur le bouton "Parcourir" pour choisir un fichier de métriques. 
     */
    @FXML private void choisirMetriques()       { choisirFichier(metriquesField, "Outputs"); }

    /**
     * Ouvre un sélecteur de fichier dans le sous dossier donné
     * puis écrit dans le champ le chemin du fichier relatif à ce dossier (ex : "Test01/processus.csv").
     * 
     * @param champ le champ de texte à remplir avec le chemin du fichier choisi
     * @param sousDossier le sous dossier de python/ à ouvrir 
     */
    private void choisirFichier(TextField champ, String sousDossier) {
        // le dossier à ouvrir est python/sousDossier/TestXX
        Path dossier = sousDossier.equals("Outputs") ? Configuration.getDossierOutputs() : Configuration.getDossierInputs();
        // le FileChooser ouvre une fenêtre de sélection de fichier
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(dossier.toFile());

        File fichier;
        if (sousDossier.equals("Outputs")) {
            // Un fichier de sortie n'existe pas forcément encore : fenêtre "Enregistrer sous"
            fichier = chooser.showSaveDialog(fenetre());
        } else {
            // Un fichier d'entrée doit exister : fenêtre "Ouvrir"
            fichier = chooser.showOpenDialog(fenetre());
        }
        // si un fichier a été choisi, on écrit son chemin relatif dans le champ de texte
        if (fichier != null) {
            champ.setText(dossier.relativize(fichier.toPath()).toString().replace('\\', '/'));
        }
    }


    /** 
     * Gère l'événement de clic sur le bouton "Retour à l'accueil". 
     */
    @FXML private void retourAccueil()      { changerVue("MainView.fxml"); }
    /** 
     * Gère l'événement de clic sur le bouton "Ouvrir affichage". 
     */
    @FXML private void ouvrirAffichage()    { changerVue("AffichageView.fxml"); }
    /** 
     * Gère l'événement de clic sur le bouton "Quitter l'application". 
     */
    @FXML private void quitterApplication() { Platform.exit(); }

    /** 
     * Gère l'événement de clic sur le bouton "À propos". 
     */
    @FXML
    private void afficherAPropos() {
        new Alert(Alert.AlertType.INFORMATION,
                "Choisissez les fichiers et les algorithmes, puis cliquez sur « Lancer Python ».").showAndWait();
    }

    /** 
     * Change la vue affichée dans la fenêtre principale.
     * 
     * @param nomFxml le nom du fichier FXML à charger (ex : "MainView.fxml")
     */
    private void changerVue(String nomFxml) {
        try {
            // charge le fichier FXML et remplace la scène de la fenêtre principale
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/iut/ordonnancement/fxml/" + nomFxml));
            fenetre().setScene(new Scene(loader.load()));
        } catch (IOException e) {
            afficherStatut("Impossible d'ouvrir " + nomFxml, true);
        }
    }

    
    /**
     * Retourne le chemin du fichier config.txt du test courant (python/Inputs/TestXX).
     * 
     * @return le chemin du fichier config.txt
     */
    private Path fichierConfig() {
        return Configuration.getDossierInputs().resolve("config.txt");
    }

    /**
     * Retourne la fenêtre principale de l'application.
     * 
     * @return la fenêtre principale
     */
    private Stage fenetre() {
        return (Stage) statusLabel.getScene().getWindow();
    }

    /** 
     * Affiche un message de statut dans la barre de statut.
     * 
     * @param message le message à afficher
     * @param erreur true si c'est un message d'erreur, false sinon
     */
    private void afficherStatut(String message, boolean erreur) {
        statusLabel.setText(message);
        // change la couleur du texte selon qu'il s'agit d'une erreur ou non
        statusLabel.setStyle(erreur ? "-fx-text-fill: #c0392b;" : "-fx-text-fill: #27ae60;");
    }
}
