package it.uniba.app.presenter;

import java.util.Scanner;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.view.Home;

/**
 * FunzioniHome Class.
 * <<Controller>>
 */
public class FunzioniHome {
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
        System.out.println("Sei sicuro di voler uscire dal gioco?(si/no)");
        do {
            String input = scanner.nextLine();
            if (!input.equalsIgnoreCase("si") && !input.equalsIgnoreCase("no")) {
                System.out.println("inserisci una conferma (si/no)");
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
        FunzioniPartita fp = new FunzioniPartita(this.tavolo);
        this.tavolo.stampa(true);
        fp.iniziapartita(scanner, this);
    }

    /**
     * @return
     */
    public Tavoliere getTavolo() {
        return this.tavolo;
    }
}
