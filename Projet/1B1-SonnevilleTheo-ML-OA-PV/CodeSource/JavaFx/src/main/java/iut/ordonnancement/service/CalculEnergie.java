package iut.ordonnancement.service;
import java.util.List;

import iut.ordonnancement.model.*;

/**
 * Service pour calculer la consommation d'énergie en fonction des allocations et de l'énergie par processeur.
 *
 * @author Lucie Machiavelli
 */
public class CalculEnergie {

    /**
     * Calcule la consommation d'énergie pour chaque instant en fonction des allocations et de l'énergie par processeur.
     * @param energies La liste des objets Energie représentant les instants et l'énergie disponible.
     * @param allocations La liste des objets Allocation représentant les allocations de processus.
     * @param energieParProc L'énergie consommée par chaque processeur.
     * @author Lucie Machiavelli
     */
    public static void calculerConsommation(List<Energie> energies, List<Allocation> allocations, int energieParProc){

        // Pour chaque instant, on compte le nombre de processus actifs et on calcule l'énergie consommée
        for(Energie e : energies) {
            int cpt = 0;

            // On parcourt toutes les allocations pour compter combien sont actives à cet instant
            for(Allocation a : allocations) {
                // Si l'instant de l'énergie est compris entre le début et la fin de l'allocation, on incrémente le compteur
                if(a.getDateDebut() <= e.getInstant() && e.getInstant() < a.getDateFin()) {
                    cpt++;
                }
            }

            // On calcule l'énergie consommée en multipliant le nombre de processus actifs par l'énergie par processeur
            e.setEnergieConsommee(cpt * energieParProc);
        }

    }
    
}
