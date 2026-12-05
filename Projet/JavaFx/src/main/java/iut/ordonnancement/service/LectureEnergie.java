package iut.ordonnancement.service;

import iut.ordonnancement.model.Energie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LectureEnergie {

    public static List<Energie> lireEnergie(Path fichier) throws IOException {

        List<Energie> resultat = new ArrayList<>();

        List<String> lignes = Files.readAllLines(fichier);

        for (int i = 1; i < lignes.size(); i++) {      
            String ligne = lignes.get(i).trim();
            if (ligne.isEmpty()) {
                continue;
            }
            String[] colonne = ligne.split(",");

            int instant = Integer.parseInt(colonne[0]);
            int energieDisponible = Integer.parseInt(colonne[1]);

            resultat.add(new Energie(instant, energieDisponible));
        }

        return resultat;
    }
}