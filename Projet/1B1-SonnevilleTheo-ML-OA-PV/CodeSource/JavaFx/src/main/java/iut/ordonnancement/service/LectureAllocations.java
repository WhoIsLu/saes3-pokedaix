package iut.ordonnancement.service;

import iut.ordonnancement.model.Allocation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Service pour lire les allocations depuis un fichier CSV.
 *
 * @author Lucie Machiavelli
 */
public class LectureAllocations {

    public static List<Allocation> lireAllocations(Path fichier) throws IOException {

        List<Allocation> resultat = new ArrayList<>();

        List<String> lignes = Files.readAllLines(fichier);

        for (int i = 1; i < lignes.size(); i++) {      
            String ligne = lignes.get(i).trim();
            if (ligne.isEmpty()) {
                continue;
            }
            String[] colonne = ligne.split(",");

            String idProcessus = colonne[0];
            int dateDebut = Integer.parseInt(colonne[1]);
            int dateFin = Integer.parseInt(colonne[2]);
            String processeur = colonne[3];

            resultat.add(new Allocation(idProcessus, dateDebut, dateFin, processeur));
        }

        return resultat;
    }
}