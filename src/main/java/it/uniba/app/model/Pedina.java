package it.uniba.app.model;

/**
 * Pedina Class.
 * <<Entity>>
 */
public class Pedina {
    private int colore;

    /**
     * Costruttore di pedina.
     * @param c colore della pedina.
     */
    public Pedina(final int c) {
      this.colore = c;
    }

    /**
     * Funzione get che ritorna il codice unicode delle pedine.
     * @return colore della pedina in stringa.
     */
    public String getValoreP() {
      return new String(Character.toChars(this.colore));
    }

    /**
     * Funzione set che imposta il colore della pedina.
     * @param c codice UNICODE colore della pedina.
     */
    public void setColore(final int c) {
      this.colore = c;
  }

  /**
   * Funzione get che ritorna l'unicode della pedina.
   * @return valore int unicode della pedina.
   */
  public int getColore() {
    return this.colore;
  }
}
