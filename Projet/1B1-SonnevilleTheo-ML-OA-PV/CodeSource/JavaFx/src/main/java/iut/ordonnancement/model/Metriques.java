package iut.ordonnancement.model;

/**
 * Représente les métriques d'un algorithme d'ordonnancement.
 *
 * @author Lucie Machiavelli
 */
public class Metriques {

    private String algorithme;

    private double tempsAttenteMoyen;
    private double tempsReponseMoyen;
    private int makespan;
    private double energieConsommeTotale;
    private double energieDisponibleTotale;
    private double tauxUtilisation;
    

    public Metriques(String algorithme, double tempsAttenteMoyen, double tempsReponseMoyen, int makespan, double energieConsommeTotale, double energieDisponibleTotale, double tauxUtilisation) {
        this.algorithme = algorithme;
        this.tempsAttenteMoyen = tempsAttenteMoyen;
        this.tempsReponseMoyen = tempsReponseMoyen;
        this.makespan = makespan;
        this.energieConsommeTotale = energieConsommeTotale;
        this.energieDisponibleTotale = energieDisponibleTotale;
        this.tauxUtilisation = tauxUtilisation;
    }

    public String getAlgorithme() {
        return algorithme;
    }

    public double getTempsAttenteMoyen() {
        return tempsAttenteMoyen;
    }

    public double getTempsReponseMoyen() {
        return tempsReponseMoyen;
    }

    public int getMakespan() {
        return makespan;
    }

    public double getEnergieConsommeTotale() {
        return energieConsommeTotale;
    }

    public double getEnergieDisponibleTotale() {
        return energieDisponibleTotale;
    }

    public double getTauxUtilisation() {
        return tauxUtilisation;
    }

    
    
}
