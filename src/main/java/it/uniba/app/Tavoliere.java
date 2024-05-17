/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

/**
 * Tavoliere Class.
 * <<Entity>>
 */
public class Tavoliere {
    private Cella[][] tavolo;
    /**
     * Constant.
     */
    public static final int DIMENSION = 7;

    /**
     * Costruttore di tavoliere che inizializza una matrice di dimensione DIMENDION.
     */
    public Tavoliere() {
        this.tavolo = new Cella[DIMENSION][DIMENSION];
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                tavolo[i][j] = new Cella();
            }
        }
    }
    
    public final Cella[][] getTavolo() {
        return tavolo;
    }

    /**
     * Metodo setter di tavolo.
     * @param t
     */
    public final void setTavolo(final Cella[][] t) {
        this.tavolo = t;
    }
}
