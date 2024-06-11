package it.uniba.app.model;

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
     * @param valore colore col quale verrà istanziata la pedina all'interno della cella.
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
        this.stato = false;
        this.sfondo = "";
    }

    /**
     * Funzione get che restituisce la pedina.
     * @return Pedina all'interno della cella.
     */
    public Pedina getPed() {
        if (this.ped != null) {
        return new Pedina(this.ped.getColore());
        } else {
            return null;
        }
    }

    /**
     * Funzione get che restituisce lo sfondo della cella.
     * @return sfondo all'interno della cella.
     */
    public String getSfondo() {
        return this.sfondo;
    }

    /**
     * Funzione get che restituisce lo stato della cella.
     * @return stato in booleano "pieno/vuoto" della cella.
     */
    public Boolean getStato() {
        return this.stato;
    }

    /**
     * Metodo set che imposta la pedina.
     * @param p pedina da impostare
     */
    public void setPed(final Pedina p) {
        if (p == null) {
            this.ped = null;
            this.stato = false;
        } else {
        this.ped = new Pedina(p.getColore());
        this.stato = true;
        }
    }

    /**
     * Metodo set che imposta lo sfondo.
     * @param sf sfondo da impostare
     */
    public void setSfondo(final String sf) {
        this.sfondo = sf;
        this.stato = true;
    }

    /**
     * Metodo set che imposta lo stato.
     * @param s stato da impostare
     */
    public void setStato(final Boolean s) {
        this.stato = s;
    }

}
