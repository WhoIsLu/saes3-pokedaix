package iut.ordonnancement.service;

import iut.ordonnancement.model.Energie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Service pour lire les informations d'énergie depuis un fichier CSV.
 *
 * @author Lucie Machiavelli
 */
public class LectureEnergie {


    /**
     * Lit un fichier CSV contenant les informations d'énergie et retourne une liste d'objets Energie.
     *
     * @param fichier le chemin du fichier CSV à lire
     * @return une liste d'objets Energie
     * @throws IOException si une erreur de lecture se produit
     * @author Lucie Machiavelli
     */
    public static List<Energie> lireEnergie(Path fichier) throws IOException {

        List<Energie> resultat = new ArrayList<>();

        List<String> lignes = Files.readAllLines(fichier);

        // On commence à lire à partir de la deuxième ligne (i=1) pour ignorer l'en-tête
        for (int i = 1; i < lignes.size(); i++) {   
            
            // On récupère la ligne et on la nettoie des espaces superflus
            String ligne = lignes.get(i).trim();
            if (ligne.isEmpty()) {
                continue;
            }

            // On divise la ligne en colonnes en utilisant la virgule comme séparateur
            String[] colonne = ligne.split(",");

            // On convertit les valeurs des colonnes en entiers et on crée un nouvel objet Energie
            int instant = Integer.parseInt(colonne[0]);
            int energieDisponible = Integer.parseInt(colonne[1]);

            resultat.add(new Energie(instant, energieDisponible));
        }

        return resultat;
    }
}