package iut.ordonnancement;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import iut.ordonnancement.model.Configuration;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

/**
 * Classe principale de l'application.
 *
 * @author Theo Sonneville
 */
public class OrdonnancementApp extends Application{

	/**
	 * Point d'entrée de l'application.
	 *
	 * @param args les arguments de la ligne de commande
	 */
	public static void main2(String[] args) {
		Application.launch(args);
	}

	/**
	 * Démarre l'application JavaFX.
	 *
	 * @param primaryStage la fenêtre principale
	 * @throws Exception si une erreur survient lors du chargement de la vue
	 */
	@Override
	public void start(Stage primaryStage) throws Exception {
		// on demande le dossier python avant de charger les pages, car elles en ont besoin
		Path dossierPython = choisirDossierPython();
		if (dossierPython == null) {
			Platform.exit(); // l'utilisateur a annulé : on quitte
			return;
		}
		Configuration.setDossierPython(dossierPython);

		try {
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation( OrdonnancementApp.class.getResource("fxml/MainView.fxml"));
			BorderPane borderPane = loader.load();  // peut lever IOEXception

			Scene scene = new Scene(borderPane);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Ordonnancement App");
			primaryStage.show();

		} catch (IOException e) {
			System.out.println("Ressource FXML non disponible");
			e.printStackTrace(); // TODO à supprimer en prod
			System.exit(1);
		}
	}

	/**
	 * Demande à l'utilisateur de choisir le dossier python, jusqu'à ce qu'il choisisse un dossier valide.
	 * La fenêtre s'ouvre dans le dossier où se trouve le .jar.
	 * 
	 * @return le dossier python choisi, ou null si l'utilisateur annule
	 */
	private Path choisirDossierPython() {
		DirectoryChooser chooser = new DirectoryChooser();
		chooser.setTitle("Choisissez le dossier python du projet");
		chooser.setInitialDirectory(dossierDuJar());

		while (true) {
			File choix = chooser.showDialog(null);
			if (choix == null) {
				return null; // bouton Annuler
			}
			if (Configuration.estDossierPython(choix.toPath())) {
				return choix.toPath();
			}
			// mauvais dossier : on prévient et on redemande
			new Alert(Alert.AlertType.ERROR,
					"Ce dossier ne contient pas Code/main.py.\nChoisissez le dossier « python » du projet.").showAndWait();
		}
	}

	/**
	 * Retourne le dossier qui contient le .jar
	 * (ou target/ quand on lance avec Maven, car les classes sont alors dans target/classes).
	 * 
	 * @return le dossier du jar, ou null s'il est introuvable (la fenêtre s'ouvre alors au dossier par défaut)
	 */
	private File dossierDuJar() {
		try {
			// emplacement du .jar (ou de target/classes)
			File emplacement = new File(OrdonnancementApp.class.getProtectionDomain()
					.getCodeSource().getLocation().toURI());
			return emplacement.getParentFile();
		} catch (Exception e) {
			return null;
		}
	}

}
