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

    public ProcessusEntree(String idProcessus, int dateSoumission, int dureeExecution,
            int ramNecessaire, int priorite, int dateButoir) {
        this.idProcessus = idProcessus;
        this.dateSoumission = dateSoumission;
        this.dureeExecution = dureeExecution;
        this.ramNecessaire = ramNecessaire;
        this.priorite = priorite;
        this.dateButoir = dateButoir;
    }

    public String getIdProcessus() {
        return idProcessus;
    }

    public int getDateSoumission() {
        return dateSoumission;
    }

    public int getDureeExecution() {
        return dureeExecution;
    }

    public int getRamNecessaire() {
        return ramNecessaire;
    }

    public int getPriorite() {
        return priorite;
    }

    public int getDateButoir() {
        return dateButoir;
    }
}