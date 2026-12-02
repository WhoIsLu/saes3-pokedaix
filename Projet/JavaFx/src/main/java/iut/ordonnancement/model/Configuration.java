package iut.ordonnancement.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Contenu du fichier config.txt lu par le programme Python.
 * Chaque ligne est de la forme "cle = valeur", les lignes commençant par # sont des commentaires.
 * Les fichiers d'entrée sont relatifs à python/Inputs, ceux de sortie à python/Outputs.
 */
public class Configuration {

    // Clés attendues par le programme Python (voir python/Code/main.py)
    public static final String PROCESSUS = "fichier_processus";
    public static final String RESSOURCES = "fichier_ressources";
    public static final String ENERGIE = "energie";
    public static final String ALGORITHMES = "algorithmes"; // ex : "FIFO,RR"
    public static final String QUANTUM = "quantum";
    public static final String GLOBAL_FIFO = "fichier_global_FIFO";
    public static final String ALLOCATIONS_FIFO = "fichier_allocations_FIFO";
    public static final String GLOBAL_RR = "fichier_global_RoundRobin";
    public static final String ALLOCATIONS_RR = "fichier_allocations_RoundRobin";
    public static final String METRIQUES = "fichier_metriques";

    /** Les paramètres, dans l'ordre du fichier. */
    private final Map<String, String> valeurs = new LinkedHashMap<>();

    public String get(String cle) {
        return valeurs.getOrDefault(cle, "");
    }

    public void set(String cle, String valeur) {
        valeurs.put(cle, valeur);
    }

    /** Lit un fichier config.txt (configuration vide si le fichier n'existe pas). */
    public static Configuration lire(Path fichier) throws IOException {
        Configuration config = new Configuration();
        if (Files.exists(fichier)) {
            for (String ligne : Files.readAllLines(fichier)) {
                String[] morceaux = ligne.split("=", 2);
                if (!ligne.trim().startsWith("#") && morceaux.length == 2) {
                    config.set(morceaux[0].trim(), morceaux[1].trim());
                }
            }
        }
        return config;
    }

    /** Écrit la configuration dans un fichier config.txt (le fichier est remplacé). */
    public void ecrire(Path fichier) throws IOException {
        List<String> lignes = new ArrayList<>();
        valeurs.forEach((cle, valeur) -> lignes.add(cle + " = " + valeur));
        Files.write(fichier, lignes);
    }
}
