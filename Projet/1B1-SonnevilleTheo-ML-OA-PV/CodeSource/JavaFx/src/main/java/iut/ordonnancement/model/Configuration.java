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
 * Chaque ligne est de la forme "cle = valeur".
 * Les fichiers d'entrée sont relatifs à python/Inputs/TestXX, ceux de sortie à python/Outputs/TestXX.
 * 
 * @author Theo Sonneville
 */
public class Configuration {

    //Dossier du programme Python utilisé par toute l'application.
    private static Path dossierPython;

    /** retourne le chemin du dossier python utilisé par l'application. 
     * 
     * @return le dossier python utilisé par l'application 
     */
    public static Path getDossierPython() {
        return dossierPython;
    }

    /** Modifie le chemin du dossier python utilisé par l'application.
     * 
     * @param dossier le dossier python choisi par l'utilisateur 
     */
    public static void setDossierPython(Path dossier) {
        dossierPython = dossier;
    }

    // Test courant (sous-dossier de Inputs/ et Outputs/), partagé par toutes les pages.
    private static String test = "Test01";

    /** retourne le test courant utilisé par l'application.
     * 
     * @return le test courant (ex : "Test01")
     */
    public static String getTest() {
        return test;
    }

    /** Modifie le test courant utilisé par l'application.
     * 
     * @param nouveauTest le test choisi par l'utilisateur (ex : "Test02")
     */
    public static void setTest(String nouveauTest) {
        test = nouveauTest;
    }

    /** retourne le dossier d'entrée du test courant.
     * 
     * @return le dossier python/Inputs/TestXX
     */
    public static Path getDossierInputs() {
        return dossierPython.resolve("Inputs").resolve(test);
    }

    /** retourne le dossier de sortie du test courant.
     * 
     * @return le dossier python/Outputs/TestXX
     */
    public static Path getDossierOutputs() {
        return dossierPython.resolve("Outputs").resolve(test);
    }

    /** retourne la liste des tests disponibles (sous-dossiers de python/Inputs).
     * 
     * @return les noms des tests, triés (ex : ["Test01", "Test02", "Test03"])
     */
    public static List<String> listerTests() {
        List<String> tests = new ArrayList<>();
        try (var dossiers = Files.list(dossierPython.resolve("Inputs"))) {
            dossiers.filter(Files::isDirectory).forEach(d -> tests.add(d.getFileName().toString()));
        } catch (IOException e) {
            tests.add(test);
        }
        tests.sort(null);
        return tests;
    }

    /**
     * Vérifie qu'un dossier est bien le dossier python du projet.
     * 
     * @param dossier le dossier à vérifier
     * 
     * @return true s'il contient Code/main.py
     */
    public static boolean estDossierPython(Path dossier) {
        return Files.exists(dossier.resolve("Code/main.py"));
    }

    // Clés attendues par le programme Python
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

    // Les valeurs de la configuration.
    private final Map<String, String> valeurs = new LinkedHashMap<>();

    /** Retourne la valeur associée à une clé, ou une chaîne vide si la clé n'existe pas. 
     * 
     * @param cle la clé a rechercher
     * 
     * @return la valeur associée à la clé, ou une chaîne vide si la clé n'existe pas
    */
    public String get(String cle) {
        return valeurs.getOrDefault(cle, "");
    }

    /** Définit la valeur associée à une clé.
     * 
     * @param cle la clé
     * @param valeur la valeur
     */
    public void set(String cle, String valeur) {
        valeurs.put(cle, valeur);
    }

    /** Lit un fichier config.txt (configuration vide si le fichier n'existe pas).
     * 
     * @param fichier le fichier à lire
     * 
     * @return la configuration lue
     */
    public static Configuration lire(Path fichier) throws IOException {
        Configuration config = new Configuration();
        if (Files.exists(fichier)) {
            // lit le fichier ligne par ligne
            for (String ligne : Files.readAllLines(fichier)) {
                // sépare la ligne en deux morceaux autour du premier signe "="
                String[] morceaux = ligne.split("=", 2);
                // si la ligne n'est pas un commentaire et a été séparé en 2, on ajoute le couple clé valeur à la configuration
                if (!ligne.trim().startsWith("#") && morceaux.length == 2) {
                    config.set(morceaux[0].trim(), morceaux[1].trim());
                }
            }
        }
        return config;
    }

    /** Écrit la configuration dans un fichier config.txt (le fichier est remplacé). 
     * 
     * @param fichier le fichier à écrire
     * 
     * @throws IOException si le fichier ne peut pas être écrit
    */
    public void ecrire(Path fichier) throws IOException {
        List<String> lignes = new ArrayList<>();
        valeurs.forEach((cle, valeur) -> lignes.add(cle + " = " + valeur));
        Files.write(fichier, lignes);
    }
}
