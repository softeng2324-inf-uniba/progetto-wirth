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
        Scanner scanner; // Inizializzazione scanner
        Tavoliere tavolo = new Tavoliere();
        String input;
        do {
            input = scan(); // Inserisce l'input dell'utente nella stringa
            switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                case "/help":
                    help();
                    break;
                case "/esci":
                    chiusuragioco();
                    break;
                case "/gioca":
                    break;
                case "/vuoto":
                    tavolo.stampa();
                    break;
                case "/tavoliere":
                    System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                case "/qualimosse":
                System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                case "/abbandona":
                System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                default:
                    System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
            }
        } while (!input.equalsIgnoreCase("esci")); // Confronta l'input con "esci" senza contare maiuscole.

    }

    /**
     * Lista dei comandi per l'utente.
     */
    public String scan() {
        try (Scanner s = new Scanner(System.in, "UTF8")) {
            return s.hasNextLine() ? s.nextLine() : "";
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
        System.out.println("Sei sicuro di voler uscire dal gioco?(si/no)");
        Scanner scanner = new Scanner(System.in, "UTF8");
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
}
