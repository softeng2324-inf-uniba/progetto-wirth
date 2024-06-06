package it.uniba.app.presenter;

import java.util.Scanner;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Unicode;
import it.uniba.app.view.Home;

/**
 * FunzioniHome Class.
 * <<Controller>>
 */
public class FunzioniHome {
    public static final int MAX_BLOCCHI = 9;
    public static final int MAX_BLOCCHI_AD = 6;
    private Tavoliere tavolo;
    /**
     * Costruttore per Funzioni.
     */
    public FunzioniHome() {
        this.tavolo = new Tavoliere();
    }

    /**
     * funzione di inizializzazione dell'app.
     * @param scanner
     */
    public void start(final Scanner scanner) {
        Home h = new Home();
        h.menu(scanner, this);
    }

    /**
     * Lista comandi eseguibili dall'utente.
     */
    public void help() {
        System.out.println("Ecco la lista dei comandi disponibili.");
        System.out.println("/Gioca - Mostra le pedine in posizione iniziale.");
        System.out.println("/Vuoto - Mostra il tavoliere vuoto.");
        System.out.println("/Tavoliere - Mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/Qualimosse - Mostra le mosse disponibili al giocatore.");
        System.out.println("/Abbandona - Se si conferma, il giocatore esce dalla partita.");
        System.out.println("/Mosse - Restituisce lo storico delle mosse effettuate.");
        System.out.println("/Tempo - Mostra il tempo decorso dall'inizio della partita.");
        System.out.println("/Blocca (cella) - Rende una cella non accessibile.");
        System.out.println("/Esci - Dopo aver chiesto conferma, se è positiva l'app si chiude. Altrimenti continua.");
    }

    /**
     * La funzione ha il compito di chiudere il gioco in maniera corretta.
     * Viene eseguito dopo aver digitato /esci.
     */
    public static void chiusuragioco(final Scanner scanner) {
        Boolean flag = true;
        System.out.println("Sei sicuro di voler uscire dal gioco? (si/no)");
        do {
            String input = scanner.nextLine();
            if (!input.equalsIgnoreCase("si") && !input.equalsIgnoreCase("no")) {
                System.out.println("Digitare una conferma (si/no)");
            }
            if (input.equalsIgnoreCase("si")) {
                System.out.println("Stai uscendo dal gioco in maniera corretta.");
                scanner.close();
                System.exit(0);
            } else if (input.equalsIgnoreCase("no")) {
                System.out.println("Sei ancora in gioco");
                flag = false;
            }
        } while (flag);
    }

    /**
     * Metodo che inizia una nuova partita.
     * @param scanner Scanner per leggere l'input dell'utente
     */
    public void gioca(final Scanner scanner) {
        FunzioniPartita fp = new FunzioniPartita(new Tavoliere(this.tavolo));
        this.tavolo.stampa(true);
        fp.iniziapartita(scanner, this);
        this.tavolo = new Tavoliere();
    }

    /**
     * @return
     */
    public Tavoliere getTavolo() {
        return this.tavolo;
    }

    /**
     * Metodo che permette di bloccare le celle scritte in input.
     * @param input
     */
    public void blocca(final String input) {
        // dichiaro riga e colonna per poi bloccare con lo sfondo lì
        // dichiaro booleani di controllo e un contatore di blocchi nel tavoliere.
        int contaB = 0;
        int colonna = 0;
        int riga = 0;
        boolean check = true;
        boolean check2 = true;

        // splitto il comando /blocca (spazio) CASELLA
        String[] casella = input.split("\\s");
        // casella[0] = /blocca
        // casella[1] = (casella indicata A5 / B7 / ...)

        // risplitto casella[1] appena cambia da lettera a numero
        String[] rigcol = casella[1].split("(?<=\\D)(?=\\d)");

        // converto la letterea A in 0 / B in 1 ... e la metto in colonna
        if (rigcol[0].charAt(0) >= 'A' && rigcol[0].charAt(0) <= 'G') {
            colonna += rigcol[0].charAt(0) - 'A';
        } else if (rigcol[0].charAt(0) >= 'a' && rigcol[0].charAt(0) <= 'g') {
            colonna += rigcol[0].charAt(0) - 'a';
        }

        // converto il numero scritto nella stringa in un int e lo metto in riga
        riga = Character.getNumericValue(rigcol[1].charAt(0)) - 1;

        // blocco la casella
        for (int i = 0; i < Tavoliere.DIMENSION; i++) {
            for (int j = 0; j < Tavoliere.DIMENSION; j++) {
                if (!this.tavolo.getTavolo()[i][j].getSfondo().equals("")) {
                    contaB++;
                }
            }
        }

        if (contaB >= MAX_BLOCCHI) {
            System.out.println("Hai raggiunto il numero massimo di caselle bloccabili (9 caselle)");
            check2 = false;
        }

        // controllo se intorno al blocc si trova una pedina
        if (!this.tavolo.getTavolo()[riga][colonna].getStato()) {
            for (int k = riga - 2; k <= riga + 2; k++) {
                for (int l = colonna - 2; l <= colonna + 2; l++) {
                    if (k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION) {
                        if (this.tavolo.getTavolo()[k][l].getPed() != null) {
                            if (contaBlocchi(k, l) > MAX_BLOCCHI_AD) {
                                    check = false;
                            }
                        }
                    }
                }
            }
            if (check && check2) {
                this.tavolo.getTavolo()[riga][colonna].setSfondo(new String(Character.toChars(Unicode.ROCCIA)));
                this.tavolo.stampa(true);
            }

        } else if (check) {
            System.out.println("Casella già occupata");
        }
    }

    /**
     * Funzione che restituisce numero di blocchi intorno a una certa pedina i,j.
     * @param i
     * @param j
     * @return
     */
    public int contaBlocchi(final int i, final int j) {
        int conta = 0;
        for (int k = i - 2; k <= i + 2; k++) {
            for (int l = j - 2; l <= j + 2; l++) {

                if ((k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION)
                        && !this.tavolo.getTavolo()[k][l].getSfondo().equals("")) {
                    conta++;
                }
            }
        }
        return conta;
    }
}
