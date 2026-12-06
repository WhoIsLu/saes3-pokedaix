package iut.ordonnancement.model;

/**
 * Une allocation d'un processus à un processeur sur une période de temps.
 *
 * @author Lucie Machiavelli
 */
public class Allocation {

    private String idProcessus;
    private int dateDebut;
    private int dateFin;
    private String processeur;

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