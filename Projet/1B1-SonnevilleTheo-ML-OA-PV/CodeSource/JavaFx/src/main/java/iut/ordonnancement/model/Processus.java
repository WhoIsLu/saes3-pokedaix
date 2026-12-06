package iut.ordonnancement.model;

/**
 * Représente un processus dans le système d'ordonnancement.
 *
 * @author Vincent Pacoret
 */
public class Processus {

    private String id;
    private int dateSoumission;
    private int dateDebut;
    private int dateFin;
    private int ramNecessaire;

    public Processus(
            String id,
            int dateSoumission,
            int dateDebut,
            int dateFin,
            int ramNecessaire) {

        this.id = id;
        this.dateSoumission = dateSoumission;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.ramNecessaire = ramNecessaire;
    }

    public String getIdProcessus() {
        return id;
    }

    public int getDateSoumission() {
        return dateSoumission;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDateFin() {
        return dateFin;
    }

    public int getRamNecessaire() {
        return ramNecessaire;
    }

    public int getDuree(){
        return dateFin-dateDebut;
    }


}