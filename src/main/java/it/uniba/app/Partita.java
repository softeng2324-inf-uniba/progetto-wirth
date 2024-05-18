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
    private final Tavoliere tavolo;
   /**
   * Costruttore vuoto della classe Partita.
   * @param t
   */
  public Partita(Tavoliere t) {
      this.tavolo = t;
  }

  /**
   * Metodo che avvia una nuova partita, interpretando i comandi inseriti
   * dall'utente.
     * @param s
     * @param f
   */
  public void iniziapartita(final Scanner s, final Funzioni f) {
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
          this.tavolo.stampa(true);
          break;
        case "/tavoliere":
          this.tavolo.stampa(false);
          break;
        case "/qualimosse":
          break;
        default:
          System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
      }

    } while (bool);
  }
  
  public final int contaPedine(final boolean quitter) {
        int cont1 = 0;
        int cont2 = 0;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (this.tavolo.getTavolo()[i][j].getValore().equals(new String(Character.toChars(0x1F535)))) {
                    cont1 = cont1 + 1;
                } else if (this.tavolo.getTavolo()[i][j].getValore().equals(new String(Character.toChars(0x1F534)))) {
                    cont2 = cont2 + 1;
                }
            }
        }
        if (quitter) {
            return cont1;
        } else {
            return cont2;
        }
    }
  
    /**
     * Ritorna la stringa del giocatore nel turno attuale.
     * 
     * @param turno
     * @return
     */
    public final String getGiocatore(final boolean turno) {
        if (turno) {
            return "RED";
        } else {
            return "BLU";
        }
    }
}
