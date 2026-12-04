package iut.ordonnancement.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import iut.ordonnancement.model.Allocation;

/**
 * Lecture du fichier resultats_<algo>_allocations.csv produit par la partie Python.
 *
 * @author Anas OUQUA
 */
public class LectureAllocations {

    public static List<Allocation> lireAllocations(Path fichier) throws IOException {

        List<Allocation> resultat = new ArrayList<>();

        List<String> lignes = Files.readAllLines(fichier);

        for (int i = 1; i < lignes.size(); i++) {
            String elm = lignes.get(i).trim();
            if (elm.isEmpty()) {
                continue;
            }
            String[] colonne = elm.split(",");

            int dateDebut = Integer.parseInt(colonne[1]);
            int dateFin = Integer.parseInt(colonne[2]);

            Allocation allocation = new Allocation(colonne[0], dateDebut, dateFin, colonne[3]);

            resultat.add(allocation);
        }
        return resultat;
    }
}