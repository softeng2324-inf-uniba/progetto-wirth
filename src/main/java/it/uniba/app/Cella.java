package it.uniba.app;

/**
 * Cella Class.
 * <<Entity>>
 */
public class Cella {
    private Pedina ped;

    /**
     * Costruttore di cella con parametro.
     * @param valore
     */
    public Cella(final String valore) {
        this.ped = new Pedina(valore);
    }

    /**
     * Costruttore vuoto di cella.
     */
    public Cella() {
        // istanziazione con carattere vuoto unicode
    }

    /**
     * funzione get di cella.
     * @return
     */
    public String getValore() {
        if (ped != null) {
            return ped.getValoreP();
        } else {
            return "  ";
        }
    }

    /**
     * Metodo set per il valore di pedina all'interno della cella.
     * @param valore
     */
    public void setValore(final Pedina valore) {
        this.ped = valore;
    }

}
