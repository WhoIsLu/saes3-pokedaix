package iut.ordonnancement.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/** Lancement du programme Python (python/Code/main.py). */
public class PythonService {

    /**
     * Lance le programme Python et attend qu'il se termine.
     *
     * @param dossierPython dossier contenant Code/, Inputs/ et Outputs/
     * @return ce que le programme a affiché
     * @throws IOException si Python est introuvable ou s'arrête sur une erreur
     */
    public static String lancer(Path dossierPython) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder("python", "Code/main.py");
        builder.directory(dossierPython.toFile());              // Python utilise des chemins relatifs à ce dossier
        builder.redirectErrorStream(true);                      // erreurs et affichages dans le même texte
        builder.environment().put("PYTHONIOENCODING", "utf-8"); // pour garder les accents

        Process process = builder.start();
        String sortie = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        if (process.waitFor() != 0) {
            throw new IOException("Python s'est arrêté sur une erreur :\n" + sortie);
        }
        return sortie;
    }
}
