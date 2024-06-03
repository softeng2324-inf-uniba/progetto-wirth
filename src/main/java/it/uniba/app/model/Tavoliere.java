package it.uniba.app.model;

/**
 * Tavoliere Class.
 * <<Entity>>
 */
public class Tavoliere {
    private Cella[][] tavolo;
    /**
     * Cosatante dimensione del tavolo.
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
        Pedina pblu = new Pedina(Unicode.BLU);
        Pedina pred = new Pedina(Unicode.RED);
        this.tavolo[0][0].setPed(pred);
        this.tavolo[0][Tavoliere.DIMENSION - 1].setPed(pblu);
        this.tavolo[Tavoliere.DIMENSION - 1][0].setPed(pblu);
        this.tavolo[Tavoliere.DIMENSION - 1][Tavoliere.DIMENSION - 1].setPed(pred);
    }

    /**
   * Costruttore di copia di Tavoliere.
   * @param t tavoliere da copiare.
   */
    public Tavoliere(final Tavoliere t) {
        this.tavolo = new Cella[DIMENSION][DIMENSION];
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                this.tavolo[i][j] = new Cella();
            }
        }
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                if (t.tavolo[i][j].getStato()) {
                    this.tavolo[i][j].setPed(t.tavolo[i][j].getPed());
                    this.tavolo[i][j].setSfondo(t.tavolo[i][j].getSfondo());
                }
            }
        }
    }
    /**
     * Metodo implementato per eseguire la stampa del tavolo.
     * @param b booleano che condiziona la stampa vuota da quella normale.
     */
    public final void stampa(final boolean b) {
        System.out.print("     ");
        for (int i = 0; i < DIMENSION; i++) {
            char lettera = (char) ('A' + i);
            System.out.print(lettera + "   ");
        }
        System.out.println();
        // Stampare la matrice con numeri di righe e colonne
        for (int i = 0; i < DIMENSION; i++) {
            System.out.print((i + 1) + "  |"); // Numeri di riga
            for (int j = 0; j < DIMENSION; j++) {
                if (b) {
                    if (this.tavolo[i][j].getStato()) {
                        if (this.tavolo[i][j].getSfondo().equals("")) {
                            //stampa le pedine in assenza di sfondo.
                            System.out.print((tavolo[i][j].getPed().getValoreP()));
                            System.out.print(" |");
                        } else {
                            //stampa dello sfondo (mossa disponibile).
                            System.out.print((tavolo[i][j].getSfondo()));
                            System.out.print(" |");
                        }
                    } else {
                        // Stampa delle caselle vuote
                        System.out.print("   |");
                    }
                } else {
                    // Stampa delle caselle vuote
                    System.out.print("   |");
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
        System.out.print("     ");
        for (int t = 0; t < DIMENSION; t++) {
            char lettera = (char) ('A' + t);
            System.out.print(lettera + "   ");
        }
        System.out.println();
    }

    public final Cella[][] getTavolo() {
        return tavolo.clone();
    }

    /**
     * Funzione che restituisce true se e solo se cella2 è adiacente a cella1.
     * @param i righe cella1.
     * @param j colonne cella1.
     * @param k righe cella2.
     * @param l colonne cella2.
     * @return true se la cella kl è adiacente alla cella ij.
     */
    public final boolean isAdiacente(final int i, final int j, final int k, final int l) {
        Boolean b = false;
        for (int x = i - 1; x <= i + 1; x++) {
            for (int y = j - 1; y <= j + 1; y++) {
                if (x == k && y == l) {
                    b = true;
                }
            }
        }
        return b;
    }
}
