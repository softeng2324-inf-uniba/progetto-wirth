/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

/**
 * Pedina Class.
 * <<Entity>>
 */
public class Pedina {
    private String valore;
    public static final int BLU = 0x1F535;
    public static final int RED = 0x1F534;

    /**
     * Costruttore di pedina.
     * @param colore
     */
    public Pedina(final String colore) {
      this.valore = colore;
    }

    /**
     * Funzione get che ritorna il codice unicode delle pedine.
     * @return
     */
    public final String getValoreP() {
      if (valore.equals("BLU")) {
        return new String(Character.toChars(BLU));
      } else {
        return new String(Character.toChars(RED));
      }
    }
}

