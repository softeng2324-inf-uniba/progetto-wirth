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
    /**
     *  Metodo implementato per eseguire la stampa del tavolo.
     */
    public final void stampa(final boolean b) {
        System.out.print("     ");
        for (int i = 0; i < DIMENSION; i++) {
            char lettera = (char) ('A' + i);
            System.out.print("" + lettera + "\t ");
        }
        System.out.println();
        // Stampare la matrice con numeri di righe e colonne
        for (int i = 0; i < DIMENSION; i++) {
            System.out.print((i + 1) + "  |"); // Numeri di riga
            for (int j = 0; j < DIMENSION; j++) {
                if (tavolo[i][j].getValore() != null && b) {
                    System.out.print((tavolo[i][j].getValore()));
                    System.out.print(" |");
                } else {
                    System.out.print("   |");
                    // Stampa delle caselle vuote
                }
            }
            System.out.print(" " + (i + 1)); // Numeri di riga
            System.out.println(); // Vai alla riga successiva
            // Stampa la linea di separazione
            System.out.print("   +");
            for (int j = 0; j < DIMENSION; j++) {
                System.out.print("---+");
            }
            System.out.println(); // Vai alla riga successiva
        }
        System.out.print("    ");
        for (int t = 0; t < DIMENSION; t++) {
            char lettera = (char) ('A' + t);
            System.out.print(" " + lettera + "\t ");
        }

    }
    public final Cella[][] getTavolo() {
        return tavolo.clone();
    }

    public final int getDimension() {
        return DIMENSION;
    }
}
