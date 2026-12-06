package iut.ordonnancement.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import iut.ordonnancement.model.Configuration;
import iut.ordonnancement.model.ProcessusEntree;
import iut.ordonnancement.service.LectureProcessusEntree;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controleur de l'onglet Liste des processus.
 *
 * @author Anas OUQUA
 */
public class ListeProcessusViewController {

    private final String DOSSIER_INPUTS = Configuration.getDossierInputs() + "/";

    @FXML
    private TableView<ProcessusEntree> listeProcessusTable;
    @FXML
    private TableColumn<ProcessusEntree, String> idColumn;
    @FXML
    private TableColumn<ProcessusEntree, Integer> soumissionColumn;
    @FXML
    private TableColumn<ProcessusEntree, Integer> dureeColumn;
    @FXML
    private TableColumn<ProcessusEntree, Integer> ramColumn;
    @FXML
    private TableColumn<ProcessusEntree, Integer> prioriteColumn;
    @FXML
    private TableColumn<ProcessusEntree, Integer> butoirColumn;

    /**
     * Initialise la vue.
     */
    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("idProcessus"));
        soumissionColumn.setCellValueFactory(new PropertyValueFactory<>("dateSoumission"));
        dureeColumn.setCellValueFactory(new PropertyValueFactory<>("dureeExecution"));
        ramColumn.setCellValueFactory(new PropertyValueFactory<>("ramNecessaire"));
        prioriteColumn.setCellValueFactory(new PropertyValueFactory<>("priorite"));
        butoirColumn.setCellValueFactory(new PropertyValueFactory<>("dateButoir"));

        afficher();
    }

    /**
     * Affiche les processus du fichier indiqué dans config.txt.
     */
    public void afficher() {
        try {
            Configuration config = Configuration.lire(Path.of(DOSSIER_INPUTS + "config.txt"));
            Path fichier = Path.of(DOSSIER_INPUTS + config.get(Configuration.PROCESSUS));

            List<ProcessusEntree> liste = LectureProcessusEntree.lireProcessus(fichier);
            listeProcessusTable.getItems().setAll(liste);
        } catch (IOException e) {
            System.out.println("Fichier des processus introuvable");
        }
    }
}