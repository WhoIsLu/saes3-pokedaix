package iut.ordonnancement.model;

/**
 * Un processus du fichier processus.csv.
 *
 * @author Anas OUQUA
 */
public class ProcessusEntree {

    private final String idProcessus;
    private final int dateSoumission;
    private final int dureeExecution;
    private final int ramNecessaire;
    private final int priorite;
    private final int dateButoir;

    /**
     * Construit un processus à partir des données du fichier processus.csv.
     * @param idProcessus l'identifiant du processus
     * @param dateSoumission la date de soumission du processus
     * @param dureeExecution la durée d'exécution du processus
     * @param ramNecessaire la quantité de mémoire vive nécessaire au processus
     * @param priorite la priorité du processus
     * @param dateButoir la date butoir du processus
     */
    public ProcessusEntree(String idProcessus, int dateSoumission, int dureeExecution,
            int ramNecessaire, int priorite, int dateButoir) {
        this.idProcessus = idProcessus;
        this.dateSoumission = dateSoumission;
        this.dureeExecution = dureeExecution;
        this.ramNecessaire = ramNecessaire;
        this.priorite = priorite;
        this.dateButoir = dateButoir;
    }

    /**
     * Retourne l'identifiant du processus.
     * @return l'identifiant du processus
     */
    public String getIdProcessus() {
        return idProcessus;
    }

    /**
     * Retourne la date de soumission du processus.
     * @return la date de soumission du processus
     */
    public int getDateSoumission() {
        return dateSoumission;
    }

    /**
     * Retourne la durée d'exécution du processus.
     * @return la durée d'exécution du processus
     */
    public int getDureeExecution() {
        return dureeExecution;
    }

    /**
     * Retourne la quantité de mémoire vive nécessaire au processus.
     * @return la quantité de mémoire vive nécessaire au processus
     */
    public int getRamNecessaire() {
        return ramNecessaire;
    }

    /**
     * Retourne la priorité du processus.
     * @return la priorité du processus
     */
    public int getPriorite() {
        return priorite;
    }

    /**
     * Retourne la date butoir du processus.
     * @return la date butoir du processus
     */
    public int getDateButoir() {
        return dateButoir;
    }
}