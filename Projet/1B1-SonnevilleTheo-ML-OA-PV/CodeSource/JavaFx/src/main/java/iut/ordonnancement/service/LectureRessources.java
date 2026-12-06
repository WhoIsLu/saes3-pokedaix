package iut.ordonnancement.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Service pour lire les ressources depuis un fichier de configuration.
 *
 * @author Lucie Machiavelli
 */
public class LectureRessources {

    /* Lit la consommation d'énergie par processeur à partir d'un fichier.
     * @param fichier Le fichier contenant les données
     * @return La consommation d'énergie par processeur
     * @throws IOException Si le fichier est introuvable ou illisible
     * 
     * @author Lucie
     */
    public static int lireEnergieParProc(Path fichier) throws IOException {

        //on lit le fichier ligne par ligne
        for (String ligne : Files.readAllLines(fichier)) {

            //on cherche la ligne contenant "energieParProc" 
            if (ligne.contains("energieParProc")) { 
                
                //on récupère la valeur après le ":" 
                String valeur = ligne.split(":")[1]; 

                //on supprime les éventuelles virgules et espaces
                valeur = valeur.replace(",", "").trim(); 

                //on retourne la valeur convertie en entier
                return Integer.parseInt(valeur); 
            }
        }

        throw new IOException("energieParProc absent");
    }
}