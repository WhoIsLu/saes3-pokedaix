package iut.ordonnancement.service;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.util.List;

import iut.ordonnancement.model.Processus;

public class GanttProcessusService {

        private static final double LARGEUR_UNITE = 30;
        private static final double HAUTEUR_BARRE = 25;
        private static final double ESPACEMENT = 35;

        private static final Color COULEUR_ATTENTE = Color.web("#F39C12");

        private static final Color COULEUR_EXECUTION = Color.web("#27AE60");

        public void dessinerGantt(Pane pane,List<Processus> processus) {
                        pane.getChildren().clear();

                        if (processus == null || processus.isEmpty()) {
                                pane.getChildren().add(new Text(20, 30,"Aucun processus disponible."));
                                return;
                        }

                        int tempsMax = processus.stream().mapToInt(Processus::getDateFin).max().orElse(0);

                        // Axe temporel
                        for (int t = 0; t <= tempsMax; t++) {
                                double x = 130 + t * LARGEUR_UNITE;
                                Text temps = new Text(x, 20, String.valueOf(t));
                                pane.getChildren().add(temps);
                        }

                int ligne = 0;

                for (Processus p : processus) {

                        double y = 45 + ligne * ESPACEMENT;

                        // Nom du processus
                        Text nom = new Text(15,y + HAUTEUR_BARRE - 5,p.getIdProcessus());

                        pane.getChildren().add(nom);

                        // Période d'attente
                        if (p.getDateDebut() > p.getDateSoumission()) {
                                ajouterRectangle(pane,130 + p.getDateSoumission() * LARGEUR_UNITE,y,(p.getDateDebut() - p.getDateSoumission()) * LARGEUR_UNITE,COULEUR_ATTENTE,"Attente");
                        }

                        // Période d'exécution
                        ajouterRectangle(pane,130 + p.getDateDebut() * LARGEUR_UNITE,y,(p.getDateFin() - p.getDateDebut()) * LARGEUR_UNITE,COULEUR_EXECUTION,"Exécution");
                        ligne++;
                }
        }

        private void ajouterRectangle(Pane pane,double x,double y,double largeur,Color couleur,String description) {

                Rectangle rectangle = new Rectangle(x,y,largeur,HAUTEUR_BARRE);

                rectangle.setFill(couleur);
                rectangle.setStroke(Color.WHITE);

                rectangle.setArcWidth(5);
                rectangle.setArcHeight(5);

                rectangle.setAccessibleText(description);

                pane.getChildren().add(rectangle);
        }
}