package it.uniba.app.util;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Unicode;

/**
 * Classe Utilities.
 */
public class Utilities {

    /**
     * Costruttore vuoto.
     */
    public Utilities() {
    }

    /**
     * Funzione che restituisce numero di blocchi intorno a una certa pedina i,j.
     * @param i
     * @param j
     * @return
     */
    public int contaBlocchi(final int i, final int j, final Tavoliere t) {
        int conta = 0;
        for (int k = i - 2; k <= i + 2; k++) {
            for (int l = j - 2; l <= j + 2; l++) {

                if ((k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION)
                        && !t.getTavolo()[k][l].getSfondo().equals("")) {
                    conta++;
                }
            }
        }
        return conta;
    }

    /**
     * Funzione get per far ritornare il nome del giocatore in input.
     * @param b
     * @return
     */
    public String getNome(final Boolean b) {
        if (b) {
            return "Blu";
          } else {
            return "Rosso";
          }
    }

    /**
   * Funzione che ritorna il carattere unicode del giocatore chiamante.
   * @param b
   * @return
   */
  public int getColoreGiocatore(final Boolean b) {
    if (b) {
      return Unicode.BLU;
    } else {
      return Unicode.RED;
    }
  }

  /**
   * Funzione che ritorna il numero di pedine di chi sta abbandonando la partita.
   * @return int numero di pedine vinte.
   */
  public final int contaPedine(final Tavoliere tavolo, final boolean b) {
    int contBlu = 0;
    int contRed = 0;
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
      for (int j = 0; j < Tavoliere.DIMENSION; j++) {
        if (tavolo.getTavolo()[i][j].getPed() != null
            && tavolo.getTavolo()[i][j].getPed().getValoreP().equals(new String(Character.toChars(Unicode.BLU)))) {
          contBlu = contBlu + 1;
        } else {
          if (tavolo.getTavolo()[i][j].getPed() != null && tavolo.getTavolo()[i][j].getPed().getValoreP()
              .equals(new String(Character.toChars(Unicode.RED)))) {
            contRed = contRed + 1;
          }
        }
      }
    }
    if (b) {
      return contBlu;
    } else {
      return contRed;
    }
  }


  /**
 * @param letters
 * @return
 */
public int convertLettersToNumber(final String letters) {
    int result = 0;
    for (char letter : letters.toCharArray()) {
        if (letter >= 'A' && letter <= 'G') {
            result += letter - 'A';
        } else if (letter >= 'a' && letter <= 'g') {
            result += letter - 'a';
        }
    }
    return result;
}
}
