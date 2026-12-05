package iut.ordonnancement.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.ProcessusEntree;

/**
 * Lecture du fichier processus.csv.
 *
 * @author Anas OUQUA
 */
public class LectureProcessusEntree {

    /**
     * Lit le fichier des processus.
     *
     * @param fichier le chemin du fichier
     * @return la liste des processus
     * @throws IOException si le fichier n'existe pas
     */
    public static List<ProcessusEntree> lireProcessus(Path fichier) throws IOException {

        List<ProcessusEntree> resultat = new ArrayList<>();

        List<String> lignes = Files.readAllLines(fichier);

        for (int i = 1; i < lignes.size(); i++) {
            String elm = lignes.get(i).trim();
            if (elm.isEmpty()) {
                continue;
            }
            String[] colonne = elm.split(",");

            int dateSoumission = Integer.parseInt(colonne[1]);
            int dureeExecution = Integer.parseInt(colonne[2]);
            int ramNecessaire = Integer.parseInt(colonne[3]);
            int priorite = Integer.parseInt(colonne[4]);
            int dateButoir = Integer.parseInt(colonne[5]);

            ProcessusEntree processus = new ProcessusEntree(colonne[0], dateSoumission, dureeExecution,
                    ramNecessaire, priorite, dateButoir);

            resultat.add(processus);
        }
        return resultat;
    }
}