package iut.ordonnancement.service;

import iut.ordonnancement.model.Metriques;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service pour lire les métriques depuis un fichier CSV.
 *
 * @author Lucie Machiavelli
 */
public class LectureMetriques {

    /**
     * Lit un fichier CSV contenant les informations sur les métriques et retourne une carte avec les métriques.
     *
     * @param fichier le chemin du fichier CSV à lire
     * @return une carte contenant les métriques
     * @throws IOException si une erreur de lecture se produit
     * @author Lucie Machiavelli
     */
    public static Map<String, Metriques> lireMetriques(Path fichier) throws IOException {

        Map<String, Metriques> resultat = new HashMap<>();

        List<String> lignes = Files.readAllLines(fichier);

        // On commence à lire à partir de la deuxième ligne (i=1) pour ignorer l'en-tête
        for (int i = 1; i < lignes.size(); i++) {

            // On récupère la ligne et on la nettoie des espaces superflus
            String elm = lignes.get(i).trim();
            if (elm.isEmpty()) {
                continue;
            }

            // On divise la ligne en colonnes en utilisant la virgule comme séparateur
            String[] colonne = elm.split(",");


            // On convertit les valeurs des colonnes en types appropriés et on crée un nouvel objet Metriques
            double tempsAttenteMoyen = Double.parseDouble(colonne[1]);
            double tempsReponseMoyen = Double.parseDouble(colonne[2]);
            int makespan = Integer.parseInt(colonne[3]);
            double energieConsommeTotale = Double.parseDouble(colonne[4]);
            double energieDisponibleTotale = Double.parseDouble(colonne[5]);
            double tauxUtilisation = Double.parseDouble(colonne[6]);


    
            Metriques metrique = new Metriques(colonne[0], tempsAttenteMoyen, tempsReponseMoyen, makespan,
                    energieConsommeTotale, energieDisponibleTotale, tauxUtilisation);


            // On ajoute l'objet Metriques au dictionnaire résultat avec la clé étant le nom de l'algorithme
            resultat.put(colonne[0], metrique);

        }
        return resultat;

    }
}
