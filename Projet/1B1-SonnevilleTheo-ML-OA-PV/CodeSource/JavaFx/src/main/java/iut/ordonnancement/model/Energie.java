package iut.ordonnancement.model;

/**
 * Représente l'énergie disponible et consommée à un instant donné.
 *
 * @author Lucie Machiavelli
 */
public class Energie {

    private int instant;
    private int energieDisponible;
    private int energieConsommee;

    public Energie(int instant, int energieDisponible) {
        this.instant = instant;
        this.energieDisponible = energieDisponible;
        this.energieConsommee = 0;   
    }

    
    public int getInstant() {
        return instant;
    }

    public int getEnergieDisponible() {
        return energieDisponible;
    }

    public int getEnergieConsommee() {
        return energieConsommee;
    }

    public void setEnergieConsommee(int energieConsommee) {
        this.energieConsommee = energieConsommee;
    }
}