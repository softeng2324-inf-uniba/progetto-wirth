/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

import java.util.Scanner;

/**
 *
 * @author andre
 */
public class Partita {

    /**
   * Costruttore vuoto della classe Partita.
   */
  public Partita() {
  }

  /**
   * Metodo che avvia una nuova partita, interpretando i comandi inseriti
   * dall'utente.
   */
  public void iniziapartita(final Scanner s, final Tavoliere t, final Funzioni f) {
    String input;
    boolean bool = true;
    do {
      input = s.nextLine(); // Inserisce l'input dell'utente nella stringa

      switch (input.toLowerCase()) { // Converte l'input in minuscolo.
        case "/help":
          f.help();
          break;
        case "/abbandona":
          System.out.println("Hai abbandonato la partita.");
          bool = false;
          break;
        case "/esci":
          System.out.println("Prima di uscire dal gioco, abbandona la partita con /esci.");
          break;
        case "/gioca":
          System.out.println("Sei già in partita.");
          break;
        case "/vuoto":
          t.stampa(true);
          break;
        case "/tavoliere":
          t.stampa(false);
          break;
        case "/qualimosse":
          break;
        default:
          System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
      }

    } while (bool);
  }
}
