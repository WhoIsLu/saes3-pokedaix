package iut.ordonnancement.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import iut.ordonnancement.model.Allocation;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

/**
 * Dessine le diagramme de Gantt par processeur : une ligne par CPU,
 * un rectangle par allocation.
 *
 * @author Anas OUQUA
 */
public class GanttProcesseurService {

    private static final double LARGEUR_UNITE = 30;
    private static final double HAUTEUR_BARRE = 25;
    private static final double ESPACEMENT = 35;
    private static final double MARGE_GAUCHE = 70;

    private static final Color[] COULEURS = {
            Color.web("#4E79A7"), Color.web("#F28E2B"), Color.web("#59A14F"),
            Color.web("#E15759"), Color.web("#76B7B2"), Color.web("#EDC948")
    };

    /**
     * Dessine le Gantt par processeur.
     *
     * @param pane             la zone de dessin
     * @param allocations      la liste des allocations
     * @param processeurChoisi le processeur à afficher (null pour tous)
     * @param debut            le début de la fenêtre
     * @param fin              la fin de la fenêtre
     */
    public void dessinerGantt(Pane pane, List<Allocation> allocations, String processeurChoisi, int debut, int fin) {
        pane.getChildren().clear();

        if (allocations == null || allocations.isEmpty()) {
            pane.getChildren().add(new Text(20, 30, "Aucune allocation disponible."));
            return;
        }

        List<String> processeurs = new ArrayList<>();
        List<String> processus = new ArrayList<>();

        for (Allocation a : allocations) {
            if (!processeurs.contains(a.getProcesseur())) {
                processeurs.add(a.getProcesseur());
            }
            if (!processus.contains(a.getIdProcessus())) {
                processus.add(a.getIdProcessus());
            }

        }
        Collections.sort(processeurs);
        Collections.sort(processus);

        if (processeurChoisi != null) {
            processeurs.clear();
            processeurs.add(processeurChoisi);
        }

        for (int t = debut; t <= fin; t++) {
            double x = MARGE_GAUCHE + (t - debut) * LARGEUR_UNITE;
            pane.getChildren().add(new Text(x, 20, String.valueOf(t)));
        }

        for (int ligne = 0; ligne < processeurs.size(); ligne++) {
            String cpu = processeurs.get(ligne);
            double y = 45 + ligne * ESPACEMENT;

            pane.getChildren().add(new Text(15, y + HAUTEUR_BARRE - 5, cpu));

            for (Allocation a : allocations) {
                int debutVisible = Math.max(a.getDateDebut(), debut);
                int finVisible = Math.min(a.getDateFin(), fin);

                if (a.getProcesseur().equals(cpu) && debutVisible < finVisible) {
                    double x = MARGE_GAUCHE + (debutVisible - debut) * LARGEUR_UNITE;
                    double largeur = (finVisible - debutVisible) * LARGEUR_UNITE;
                    int numero = processus.indexOf(a.getIdProcessus());
                    Color couleur = COULEURS[numero % COULEURS.length];

                    ajouterRectangle(pane, x, y, largeur, couleur, a.getIdProcessus());
                }
            }
        }
    }

    /** Ajoute un rectangle et le nom du processus dans le Pane. */
    private void ajouterRectangle(Pane pane, double x, double y, double largeur, Color couleur, String texte) {
        Rectangle rectangle = new Rectangle(x, y, largeur, HAUTEUR_BARRE);
        rectangle.setFill(couleur);
        rectangle.setStroke(Color.WHITE);
        pane.getChildren().add(rectangle);

        pane.getChildren().add(new Text(x + 5, y + HAUTEUR_BARRE - 8, texte));
    }
}