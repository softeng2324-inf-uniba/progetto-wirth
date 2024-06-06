package it.uniba.app.view;

import java.util.Scanner;
import it.uniba.app.presenter.FunzioniHome;
import it.uniba.app.presenter.FunzioniPartita;

/**
 * Classe di Partita.
 * <<Boundary>>
 */
public class Partita {

    /**
     * Costruttore della classe Partita con un tavolo iniziale e il turno del giocatore BLU (true).
     */
    public Partita() {
    }

    /**
     * Metodo che avvia una nuova partita, interpretando i comandi inseriti
     * dall'utente.
     *
     * @param s  scanner del programma.
     * @param f  per richiamare le funzioni disponibili anche dal menù iniziale come help().
     * @param fp per richiamare le funzioni della partita.
     */
    public void menupartita(final Scanner s, final FunzioniHome f, final FunzioniPartita fp) {
        String input;
        boolean flag = true;
        do {
            // Verifica se c'è almeno una cella vuota
            if (fp.controllocelle()) {
              fp.vincitore();
              flag = false;
          } else {
            if (!fp.impMovimento()) {
                input = s.nextLine(); // Inserisce l'input dell'utente nella stringa
                if (input.matches("[A-Ga-g]+[1-7]-[A-Ga-g]+[1-7]")) {
                    System.out.println("MOSSA RILEVATA");
                    fp.effettuaMossa(input);
                } else {
                    switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                        case "/help":
                            f.help();
                            break;
                        case "/abbandona":
                            flag = fp.abbandona(s);
                            break;
                        case "/esci":
                            System.out.println("Prima di uscire dal gioco, abbandona la partita con /abbandona.");
                            break;
                        case "/gioca":
                            System.out.println("Sei già in partita.");
                            break;
                        case "/vuoto":
                            f.vuoto();
                            break;
                        case "/tavoliere":
                            fp.stampaTavolo();
                            break;
                        case "/qualimosse":
                            fp.qualimosse();
                            break;
                        case "/tempo":
                            fp.tempo();
                            break;
                        case "/mosse":
                            fp.mostramosse();
                            break;
                        default:
                System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
                    }
                }
            } else {
                System.out.println("Cambio turno");
                fp.cambiaturno();
            }
          }
        } while (flag);
    }
}
