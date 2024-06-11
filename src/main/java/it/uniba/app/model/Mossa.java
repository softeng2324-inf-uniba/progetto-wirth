package it.uniba.app.model;

import java.util.Arrays;

import it.uniba.app.util.Utilities;

/**
 * Mossa Class.
 * <<Entity>>
 */
public class Mossa {
    private int[] start;
    private int[] finish;
    private Boolean giocatore;

    /**
     * Costruttore di Mossa.
     * @param g Giocatore che effettua la mossa.
     */
    public Mossa(final Boolean g) {
        this.start = new int[2];
        this.finish = new int[2];
        this.giocatore = g;
    }

    /**
     * Metodo di separazione dell' input per poter salvare all'interno degli attributi start e finish.
     * @param input Stringa in input iniziale.
     * @param util oggetto di classe util in grado di effettuare funzioni ausiliarie.
     */
    public void tokenGen(final String input, final Utilities util) {
        String[]  caselle = input.split("-");
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                this.start[1] = util.convertLettersToNumber(caselle[i]);
                this.start[0] = Character.getNumericValue(caselle[i].charAt(1)) - 1;
            } else {
                this.finish[1] = util.convertLettersToNumber(caselle[i]);
                this.finish[0] = Character.getNumericValue(caselle[i].charAt(1)) - 1;
            }
        }
    }

    /**
     * Funzione che converte il valore int passato in input nel carattere corrispondente (1 -> A, 2 -> B).
     * @param num int passato in input.
     * @return Carattere corrispondente.
     */
    public static char intToChar(final int num) {
        return (char) ('A' + num);
    }

    /**
     * Funzione get delle posizioni riga/colonna della cella iniziali.
     * @return Array di int formato da riga/colonna.
     */
    public int[] getStart() {
        if (this.start != null) {
            return Arrays.copyOf(this.start, this.start.length);
         } else {
            return null;
         }
    }

    /**
     * Funzione get delle posizioni riga/colonna della cella iniziali.
     * @return Array di int formato da riga/colonna.
     */
    public int[] getFinish() {
         if (this.finish != null) {
            return Arrays.copyOf(this.finish, this.finish.length);
         } else {
            return null;
         }
    }

    /**
     * Funzione get del giocatore che effettua la mossa.
     * @return Giocatore come true/false per Blu/Rosso.
     */
    public Boolean getGiocatore() {
        return giocatore;
    }

    /**
     * Funzione che ritorna la stringa contenente la mossa effettuata.
     * @return Mossa secondo il formato di stampa.
     */
    public String stampaMossa() {
        StringBuilder stampa = new StringBuilder();

        stampa.append(intToChar(this.start[1]));
        stampa.append((this.start[0] + 1));
        stampa.append("-");
        stampa.append(intToChar(this.finish[1]));
        stampa.append((this.finish[0] + 1));
        if (this.giocatore) {
            stampa.append("  (B)");
        } else {
            stampa.append("  (R)");
        }

        return stampa.toString();
    }

}
