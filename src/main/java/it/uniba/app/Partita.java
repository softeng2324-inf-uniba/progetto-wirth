/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

import java.util.Scanner;

/**
 * Classe di controllo Partita.
 * <<Controller>>
 */
public class Partita {
    private Tavoliere tavolo;
    private Boolean turno;
   /**
   * Costruttore vuoto della classe Partita.
   * @param t
   */
  public Partita(final Tavoliere t) {
      this.tavolo = t;
      this.turno = true;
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
          this.abbandona(this.turno, s);
          bool = false;
          break;
        case "/esci":
          System.out.println("Prima di uscire dal gioco, abbandona la partita con /esci.");
          break;
        case "/gioca":
          System.out.println("Sei già in partita.");
          break;
        case "/vuoto":
          this.tavolo.stampa(false);
          break;
        case "/tavoliere":
          this.tavolo.stampa(true);
          break;
        case "/qualimosse":
          break;
        default:
          System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
      }

    } while (bool);
  }

  /**
   * Procedura che consente di abbandonare la partita.
   * @param quitter
   * @param scanner
   */
  public final void abbandona(final boolean quitter, final Scanner scanner) {
    System.out.println("Inserire conferma di abbandono? ");
    String input = scanner.nextLine();
    if (input.equals("si")) {
      System.out.println("Abbandono effettuato");
      int pedinevincitore = contaPedine();
      String vincitore;
      if (!this.turno) {
        vincitore = "Blu";
      } else {
        vincitore = "Rosso";
      }
      System.out.println("Il giocatore " + vincitore + " ha vinto con " + pedinevincitore + " pedine");
    } else {
      System.out.println("Conferma rifiutata ritorno alla partita ");
    }
  }

  /**
   * Funzione che ritorna il numero di pedine di chi sta abbandonando la partita.
   * @return
   */
  public final int contaPedine() {
    int contBlu = 0;
    int contRed = 0;
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
      for (int j = 0; j < Tavoliere.DIMENSION; j++) {
        if (this.tavolo.getTavolo()[i][j].getPed() != null
            && this.tavolo.getTavolo()[i][j].getPed().getValoreP().equals(new String(Character.toChars(Unicode.BLU)))) {
          contBlu = contBlu + 1;
        } else {
          if (this.tavolo.getTavolo()[i][j].getPed() != null && this.tavolo.getTavolo()[i][j].getPed().getValoreP()
              .equals(new String(Character.toChars(Unicode.RED)))) {
            contRed = contRed + 1;
          }
        }
      }
    }
    if (!this.turno) {
      return contBlu;
    } else {
      return contRed;
    }
  }
}
