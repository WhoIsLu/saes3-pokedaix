package iut.ordonnancement.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/** 
 * Lancement du programme Python 
 * Le programme Python est lancé dans un sous-processus, et on attend qu'il se termine.
 * 
 * @author Theo Sonneville
 */
public class PythonService {

    /**
     * Lance le programme Python et attend qu'il se termine.
     *
     * @param dossierPython dossier contenant le code python, les fichiers d'entrée et de sortie 
     * @return L'affichage du programme Python (sortie de fin de programme et erreurs)
     * @throws IOException si Python est introuvable ou s'arrête sur une erreur
     */
    public static String lancer(Path dossierPython) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder("python", "Code/main.py");
        // Python utilise des chemins relatifs à ce dossier
        builder.directory(dossierPython.toFile()); 
        // erreurs et affichages dans le même texte
        builder.redirectErrorStream(true); 
        // permet de garder les accents
        builder.environment().put("PYTHONIOENCODING", "utf-8"); 

        Process process = builder.start();
        // récupère la sortie du python
        String sortie = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        if (process.waitFor() != 0) {
            throw new IOException("Python s'est arrêté sur une erreur :\n" + sortie);
        }
        return sortie;
    }
}
