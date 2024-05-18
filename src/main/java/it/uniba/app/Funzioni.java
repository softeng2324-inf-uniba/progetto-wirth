/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

import java.util.Scanner;

/**
 * Funzioni Class.
 * <<Boundary>> */
public class Funzioni {
    /**
     * Costruttore per Funzioni.
     */
    public Funzioni() {
        // Costruttore vuoto.
    }

    /**
     * Metodo che gestisce il menu principale dell'applicazione.
     * Permette all'utente di inserire comandi per eseguire diverse azioni.
     */
    public void menu() {
        Tavoliere tavolo = new Tavoliere();
        Scanner scanner = new Scanner(System.in, "UTF-8");
        String input = null;

        try {
            do {
                if (scanner.hasNextLine()) {
                    input = scanner.nextLine(); // Inserisce l'input dell'utente nella stringa
                    switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                        case "/help":
                            help();
                            break;
                        case "/esci":
                            chiusuragioco();
                            break;
                        case "/gioca":
                            gioca(scanner, tavolo);
                            break;
                        case "/vuoto":
                            tavolo.stampa(false);
                            break;
                        case "/tavoliere":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/qualimosse":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/abbandona":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        default:
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                    }
                } else {
                    // Gestisci la condizione in cui non ci sono più linee di input
                    System.out.println("Nessuna linea trovata. Uscita dal programma.");
                    break;
                }
            } while (input == null || !input.equalsIgnoreCase("/esci"));
            // Confronta l'input con "esci" senza contare maiuscole.
        } catch (Exception e) {
            e.printStackTrace(); // Stampa l'eccezione per il debug
        } finally {
            scanner.close(); // Assicurati di chiudere lo scanner nel blocco finally
        }
    }
    /**
     * Lista dei comandi per l'utente.
     */
    public void help() {
        System.out.println("Ecco la lista dei comandi disponibili.");
        System.out.println("/Gioca - Mostra le pedine in posizione iniziale.");
        System.out.println("/Vuoto - Mostra il tavoliere vuoto.");
        System.out.println("/Tavoliere - Mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/Qualimosse - Mostra le mosse disponibili al giocatore.");
        System.out.println("/Abbandona - Se si conferma, il giocatore esce dalla partita.");
        System.out.println("/Esci - Dopo aver chiesto conferma, se è positiva l'app si chiude. Altrimenti continua.");
    }

    /**
     * La funzione ha il compito di chiudere il gioco in maniera corretta.
     * Viene eseguito dopo aver digitato /esci.
     */
    public static void chiusuragioco() {
        Scanner scanner = new Scanner(System.in, "UTF-8");
        System.out.println("Sei sicuro di voler uscire dal gioco?(si/no)");
        String input = scanner.nextLine();
    do {
        if (input.equalsIgnoreCase("si")) {
        System.out.println("Stai uscendo dal gioco in maniera corretta.");
        System.exit(0);
        } else if (input.equalsIgnoreCase("no")) {
        System.out.println("Sei ancora in partita");
        }
        } while (!input.equalsIgnoreCase("no"));
    scanner.close();
  }

  /**
     * Metodo che inizia una nuova partita.
     * @param s Scanner per leggere l'input dell'utente
     * @param tavolo Tavoliere che rappresenta il tabellone di gioco
     */
    public void gioca(final Scanner s, final Tavoliere tavolo) {
        Partita p = new Partita();
        Pedina p1 = new Pedina("BLU");
        Pedina p2 = new Pedina("RED");
        tavolo.getTavolo()[0][0].setValore(p2);
        tavolo.getTavolo()[tavolo.getDimension() - 1][tavolo.getDimension() - 1].setValore(p2);
        tavolo.getTavolo()[0][tavolo.getDimension() - 1].setValore(p1);
        tavolo.getTavolo()[tavolo.getDimension() - 1][0].setValore(p1);
        tavolo.stampa(true);
        p.iniziapartita(s, tavolo, this);
    }
}
