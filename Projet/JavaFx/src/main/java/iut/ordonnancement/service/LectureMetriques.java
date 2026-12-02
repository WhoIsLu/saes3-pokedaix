package iut.ordonnancement.service;

import iut.ordonnancement.model.Metriques;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LectureMetriques {

    public static Map<String, Metriques> lireMetriques(Path fichier) throws IOException {

        Map<String, Metriques> resultat = new HashMap<>();

        List<String> lignes = Files.readAllLines(fichier);

        for (int i = 1; i < lignes.size(); i++) {
            String elm = lignes.get(i).trim();
            if (elm.isEmpty()) {
                continue;
            }
            String[] colonne = elm.split(",");

            double tempsAttenteMoyen = Double.parseDouble(colonne[1]);
            double tempsReponseMoyen = Double.parseDouble(colonne[2]);
            int makespan = Integer.parseInt(colonne[3]);
            double energieConsommeTotale = Double.parseDouble(colonne[4]);
            double energieDisponibleTotale = Double.parseDouble(colonne[5]);
            double tauxUtilisation = Double.parseDouble(colonne[6]);

            Metriques metrique = new Metriques(colonne[0], tempsAttenteMoyen, tempsReponseMoyen, makespan,
                    energieConsommeTotale, energieDisponibleTotale, tauxUtilisation);

            resultat.put(colonne[0], metrique);

        }
        return resultat;

    }
}
