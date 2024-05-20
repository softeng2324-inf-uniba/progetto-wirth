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
    private int colore;

    /**
     * Costruttore di pedina.
     * @param c
     */
    public Pedina(final int c) {
      this.colore = c;
    }

    /**
     * Funzione get che ritorna il codice unicode delle pedine.
     * @return
     */
    public String getValoreP() {
      return new String(Character.toChars(this.colore));
    }

    /**
     * Funzione set che imposta il colore della pedina.
     * @param c
     */
    public void setColore(final int c) {
      this.colore = c;
  }

  /**
   * Funzione get che ritorna l'unicode della pedina.
   * @return
   */
  public int getColore() {
    return this.colore;
  }
}
