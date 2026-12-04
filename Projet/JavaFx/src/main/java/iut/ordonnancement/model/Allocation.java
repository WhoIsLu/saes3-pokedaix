package iut.ordonnancement.model;

/**
 * Un passage d'un processus sur un processeur, tel qu'il apparaît dans le
 * fichier resultats_<algo>_allocations.csv.
 * 
 * @author Anas OUQUA
 */
public class Allocation {

    private final String idProcessus;
    private final int dateDebut;
    private final int dateFin;
    private final String processeur;

    public Allocation(String idProcessus, int dateDebut, int dateFin, String processeur) {
        this.idProcessus = idProcessus;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.processeur = processeur;
    }

    public String getIdProcessus() {
        return idProcessus;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDateFin() {
        return dateFin;
    }

    public String getProcesseur() {
        return processeur;
    }

}
