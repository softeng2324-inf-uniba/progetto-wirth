package it.uniba.app.model;

import java.util.Arrays;

/**
 * Mossa Class.
 * <<Entity>>
 */
public class Mossa {
    private int[] start;
    private int[] finish;
    private Boolean giocatore;

    /**
     * @param g
     */
    public Mossa(final Boolean g) {
        this.start = new int[2];
        this.finish = new int[2];
        this.giocatore = g;
    }

    /**
     * @param input
     */
    public void tokenGen(final String input) {
        String[]  caselle = input.split("-");
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                this.start[1] = convertLettersToNumber(caselle[i]) - 1;
                this.start[0] = Character.getNumericValue(caselle[i].charAt(1)) - 1;
            } else {
                this.finish[1] = convertLettersToNumber(caselle[i]) - 1;
                this.finish[0] = Character.getNumericValue(caselle[i].charAt(1)) - 1;
            }
        }
        /*System.out.println("Mossa iniziale: " + this.start[0] + this.start[1]);
        System.out.println("Mossa finale: " + this.finish[0] + this.finish[1]);*/
    }

    private static int convertLettersToNumber(final String letters) {
        int result = 0;
        for (char letter : letters.toCharArray()) {
            if (letter >= 'A' && letter <= 'G') {
                result += letter - 'A' + 1;
            } else if (letter >= 'a' && letter <= 'g') {
                result += letter - 'a' + 1;
            }
        }
        return result;
    }

    /**
     * @param num
     * @return
     */
    public static char intToChar(final int num) {
        return (char) ('A' + num); // Convertiamo 1 in 'A', 2 in 'B', ...
    }

    /**
     * @return
     */
    public int[] getStart() {
        if (this.start != null) {
            return Arrays.copyOf(this.start, this.start.length);
         } else {
            return null;
         }
    }

    /**
     * @return
     */
    public int[] getFinish() {
         if (this.finish != null) {
            return Arrays.copyOf(this.finish, this.finish.length);
         } else {
            return null;
         }
    }

    /**
     * @return
     */
    public Boolean getGiocatore() {
        return giocatore;
    }

    /**
     * Metodo che ritorna la stringa contenente la mossa effettuata.
     * @return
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
