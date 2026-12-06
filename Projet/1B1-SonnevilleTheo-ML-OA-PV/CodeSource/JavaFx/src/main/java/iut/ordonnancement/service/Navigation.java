package iut.ordonnancement.service;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Service pour naviguer entre les vues de l'application.
 *
 * @author Vincent Pacoret
 */
public final class Navigation {

    private Navigation() {
        // classe utilitaire
    }

    /**
     * Navigue vers une nouvelle vue en remplaçant la scène de la fenêtre courante.
     *
     * @param source   la source de l'événement (MenuItem, Node, etc.)
     * @param fxmlPath chemin du FXML (ex: "/iut/ordonnancement/fxml/ConfigurationView.fxml")
     * @param title    titre de la fenêtre
     */
    public static void naviguer(Node sourceNode, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(Navigation.class.getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = (Stage) sourceNode.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
