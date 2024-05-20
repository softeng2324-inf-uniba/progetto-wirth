package it.uniba.app;

/**
 * Cella Class.
 * <<Entity>>
 */
public class Cella {
    private Pedina ped;
    private String sfondo;
    private Boolean stato;

    /**
     * Costruttore di cella con parametro.
     * @param valore
     */
    public Cella(final int valore) {
        this.ped = new Pedina(valore);
        this.stato = true;
        this.sfondo = "";
    }

    /**
     * Costruttore vuoto di cella.
     */
    public Cella() {
        // istanziazione con carattere vuoto unicode
        this.stato = false;
        this.sfondo = "";
    }

    /**
     * funzione get che restituisce la pedina.
     * @return
     */
    public Pedina getPed() {
        return new Pedina(this.ped.getColore());
    }

    /**
     * funzione get che restituisce lo sfondo.
     * @return
     */
    public String getSfondo() {
        return this.sfondo;
    }

    /**
     * funzione get che restituisce lo stato.
     * @return
     */
    public Boolean getStato() {
        return this.stato;
    }

    /**
     * funzione set che imposta la pedina.
     * @return
     */
    public void setPed(final Pedina p) {
        this.ped = new Pedina(p.getColore());
        this.stato = true;
    }

    /**
     * funzione set che imposta lo sfondo.
     * @return
     */
    public void setSfondo(final String sf) {
        this.sfondo = sf;
    }

    /**
     * funzione set che imposta lo stato.
     * @return
     */
    public void setStato(final Boolean s) {
        this.stato = s;
    }

}
