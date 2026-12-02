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
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/** Contrôleur de la page de configuration (ConfigurationView.fxml). */
public class ConfigurationViewController {

    /** Dossier du programme Python (Code/, Inputs/, Outputs/), à côté du dossier JavaFx/ d'où l'application est lancée. */
    private static final Path DOSSIER_PYTHON = Path.of("../python").toAbsolutePath().normalize();

    @FXML private TextField processusField, ressourcesField, energieField;
    @FXML private TextField globalFifoField, allocationsFifoField, globalRrField, allocationsRrField, metriquesField;
    @FXML private CheckBox fifoCheck, rrCheck;
    @FXML private Spinner<Integer> quantumSpinner;
    @FXML private Button lancerButton;
    @FXML private Label statusLabel;
    @FXML private TextArea sortiePythonArea;

    /** Chaque champ texte et la clé de config.txt qui lui correspond. */
    private Map<String, TextField> champs;

    @FXML
    private void initialize() {
        champs = Map.of(
                Configuration.PROCESSUS, processusField,
                Configuration.RESSOURCES, ressourcesField,
                Configuration.ENERGIE, energieField,
                Configuration.GLOBAL_FIFO, globalFifoField,
                Configuration.ALLOCATIONS_FIFO, allocationsFifoField,
                Configuration.GLOBAL_RR, globalRrField,
                Configuration.ALLOCATIONS_RR, allocationsRrField,
                Configuration.METRIQUES, metriquesField);

        quantumSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 2));
        quantumSpinner.disableProperty().bind(rrCheck.selectedProperty().not()); // quantum utile seulement pour RR

        chargerConfiguration();
    }

    // ---------- config.txt <-> champs ----------

    /** Remplit les champs avec le contenu de config.txt. */
    private void chargerConfiguration() {
        try {
            Configuration config = Configuration.lire(fichierConfig());
            champs.forEach((cle, champ) -> champ.setText(config.get(cle)));
            fifoCheck.setSelected(config.get(Configuration.ALGORITHMES).contains("FIFO"));
            rrCheck.setSelected(config.get(Configuration.ALGORITHMES).contains("RR"));
            quantumSpinner.getValueFactory().setValue(Integer.parseInt(config.get(Configuration.QUANTUM)));
            afficherStatut("Configuration chargée.", false);
        } catch (IOException | NumberFormatException e) {
            afficherStatut("Impossible de lire config.txt : " + e.getMessage(), true);
        }
    }

    /** Écrit le contenu des champs dans config.txt. Renvoie false en cas de problème. */
    private boolean sauvegarderConfiguration() {
        List<String> algorithmes = new ArrayList<>();
        if (fifoCheck.isSelected()) algorithmes.add("FIFO");
        if (rrCheck.isSelected()) algorithmes.add("RR");
        if (algorithmes.isEmpty()) {
            afficherStatut("Choisissez au moins un algorithme.", true);
            return false;
        }

        try {
            Configuration config = Configuration.lire(fichierConfig()); // garde les autres lignes du fichier
            champs.forEach((cle, champ) -> config.set(cle, champ.getText().trim()));
            config.set(Configuration.ALGORITHMES, String.join(",", algorithmes));
            config.set(Configuration.QUANTUM, String.valueOf(quantumSpinner.getValue()));
            config.ecrire(fichierConfig());
            return true;
        } catch (IOException e) {
            afficherStatut("Impossible d'écrire config.txt : " + e.getMessage(), true);
            return false;
        }
    }

    // ---------- Boutons ----------

    @FXML
    private void enregistrerConfiguration() {
        if (sauvegarderConfiguration()) {
            afficherStatut("Configuration enregistrée dans " + fichierConfig(), false);
        }
    }

    @FXML
    private void lancerPython() {
        if (!sauvegarderConfiguration()) {
            return;
        }
        lancerButton.setDisable(true);
        afficherStatut("Exécution de Python en cours...", false);

        // Python peut être long : on le lance dans un autre thread pour ne pas figer la fenêtre.
        // Platform.runLater sert à revenir dans le thread de JavaFX pour modifier l'interface.
        new Thread(() -> {
            try {
                String sortie = PythonService.lancer(DOSSIER_PYTHON);
                Platform.runLater(() -> finExecution(sortie, "Ordonnancement terminé, résultats dans Outputs/.", false));
            } catch (IOException | InterruptedException e) {
                Platform.runLater(() -> finExecution(e.getMessage(), "Échec de l'exécution de Python.", true));
            }
        }).start();
    }

    private void finExecution(String sortiePython, String statut, boolean erreur) {
        sortiePythonArea.setText(sortiePython);
        afficherStatut(statut, erreur);
        lancerButton.setDisable(false);
    }

    // ---------- Boutons "Parcourir" ----------

    @FXML private void choisirProcessus()       { choisirFichier(processusField, "Inputs"); }
    @FXML private void choisirRessources()      { choisirFichier(ressourcesField, "Inputs"); }
    @FXML private void choisirEnergie()         { choisirFichier(energieField, "Inputs"); }
    @FXML private void choisirGlobalFifo()      { choisirFichier(globalFifoField, "Outputs"); }
    @FXML private void choisirAllocationsFifo() { choisirFichier(allocationsFifoField, "Outputs"); }
    @FXML private void choisirGlobalRr()        { choisirFichier(globalRrField, "Outputs"); }
    @FXML private void choisirAllocationsRr()   { choisirFichier(allocationsRrField, "Outputs"); }
    @FXML private void choisirMetriques()       { choisirFichier(metriquesField, "Outputs"); }

    /**
     * Ouvre un sélecteur de fichier dans python/Inputs ou python/Outputs,
     * puis écrit dans le champ le chemin du fichier relatif à ce dossier (ex : "Test01/processus.csv").
     */
    private void choisirFichier(TextField champ, String sousDossier) {
        Path dossier = DOSSIER_PYTHON.resolve(sousDossier);
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(dossier.toFile());

        // Un fichier de sortie n'existe pas forcément encore : fenêtre "Enregistrer sous"
        File fichier = sousDossier.equals("Outputs") ? chooser.showSaveDialog(fenetre()) : chooser.showOpenDialog(fenetre());
        if (fichier != null) {
            champ.setText(dossier.relativize(fichier.toPath()).toString().replace('\\', '/'));
        }
    }

    // ---------- Menu ----------

    @FXML private void retourAccueil()      { changerVue("MainView.fxml"); }
    @FXML private void ouvrirAffichage()    { changerVue("AffichageView.fxml"); }
    @FXML private void quitterApplication() { Platform.exit(); }

    @FXML
    private void afficherAPropos() {
        new Alert(Alert.AlertType.INFORMATION,
                "Choisissez les fichiers et les algorithmes, puis cliquez sur « Lancer Python ».").showAndWait();
    }

    private void changerVue(String nomFxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/iut/ordonnancement/fxml/" + nomFxml));
            fenetre().setScene(new Scene(loader.load()));
        } catch (IOException e) {
            afficherStatut("Impossible d'ouvrir " + nomFxml, true);
        }
    }

    // ---------- Outils ----------

    private Path fichierConfig() {
        return DOSSIER_PYTHON.resolve("Inputs").resolve("config.txt");
    }

    private Stage fenetre() {
        return (Stage) statusLabel.getScene().getWindow();
    }

    private void afficherStatut(String message, boolean erreur) {
        statusLabel.setText(message);
        statusLabel.setStyle(erreur ? "-fx-text-fill: #c0392b;" : "-fx-text-fill: #27ae60;");
    }
}
