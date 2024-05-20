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
   * Costruttore della classe Partita con un tavolo iniziale e il turno del giocatore BLU (true).
   * @param t variabile che gestisce il turno.
   */
  public Partita(final Tavoliere t) {
      this.tavolo = t;
      this.turno = true;
  }

  /**
   * Metodo che avvia una nuova partita, interpretando i comandi inseriti
   * dall'utente.
     * @param s scanner del programma.
     * @param f per richiamare le funzioni disponibili anche dal menù iniziale come help().
   */
  public void iniziapartita(final Scanner s, final Funzioni f) {
    String input;
    boolean flag = true;
    do {
      input = s.nextLine(); // Inserisce l'input dell'utente nella stringa

      switch (input.toLowerCase()) { // Converte l'input in minuscolo.
        case "/help":
          f.help();
          break;
        case "/abbandona":
          flag = this.abbandona(this.turno, s);
          break;
        case "/esci":
          System.out.println("Prima di uscire dal gioco, abbandona la partita con /abbandona.");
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
          qualimosse(true);
          break;
        default:
          System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
      }

    } while (flag);
  }

  /**
   * Procedura che consente di abbandonare la partita.
   * @param quitter giocatore in procinto di abbandono.
   * @param scanner scanner del programma.
   */
  public final Boolean abbandona(final boolean quitter, final Scanner scanner) {
    System.out.println("Inserire conferma di abbandono? ");
    do {
      String input = scanner.nextLine();
      if (!input.equalsIgnoreCase("si") && !input.equalsIgnoreCase("no")) {
        System.out.println("inserisci una conferma (si/no)");
      }
      if (input.equalsIgnoreCase("si")) {
        System.out.println("Abbandono effettuato");
        int pedinevincitore = contaPedine();
        String vincitore;
        if (!this.turno) {
          vincitore = "Blu";
        } else {
          vincitore = "Rosso";
        }
        System.out.println("Il giocatore " + vincitore + " ha vinto con " + pedinevincitore + " pedine");
        return false;
      } else if (input.equalsIgnoreCase("no")) {
        System.out.println("Conferma rifiutata ritorno alla partita ");
        return true;
      }
    } while (true);
  }

  /**
   * Funzione che ritorna il numero di pedine di chi sta abbandonando la partita.
   * @return int numero di pedine vinte.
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

  /**
   * Funzione che stampa il tavolo con le mosse possibili del giocatore
   * chiamante.
   * @param b giocatore chiamante.
   */
  public void qualimosse(final Boolean b) {
    int colorep;
    if (b) {
      colorep = Unicode.BLU;
    } else {
      colorep = Unicode.RED;
    }
    Tavoliere t = new Tavoliere(this.tavolo);

    mosseGialle(colorep, t);
    mosseDistanza(colorep, t);
    t.stampa(true);
  }

  /**
   * Metodo che setta lo sfondo tutte le celle adiacenti alle pedine del giocatore chiamante
   * come GIALLE.
   * @param color colore del giocatore chiamante.
   * @param t tavolo.
   */
  public void mosseGialle(final int color, final Tavoliere t) {
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
      for (int j = 0; j < Tavoliere.DIMENSION; j++) {
        if (t.getTavolo()[i][j].getPed() != null && t.getTavolo()[i][j].getPed().getValoreP()
            .equals(new String(Character.toChars(color)))) {
          for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
              if (k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION) {
                if (!t.getTavolo()[k][l].getStato()) {
                  t.getTavolo()[k][l].setStato(true);
                  t.getTavolo()[k][l].setSfondo(new String(Character.toChars(Unicode.GIALLO)));
                }
              }
            }
          }
        }
      }
    }
  }

  /**
   * Metodo che controlla le cella a distanza2 e le trasforma in ARANCIONE o ROSA secondo i criteri
   * del gioco.
   * @param color colore del giocatore chiamante.
   * @param t tavolo.
   */
  public final void mosseDistanza(final int color, final Tavoliere t) {
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
      for (int j = 0; j < Tavoliere.DIMENSION; j++) {
        if (t.getTavolo()[i][j].getPed() != null && t.getTavolo()[i][j].getPed().getValoreP()
            .equals(new String(Character.toChars(color)))) {
          for (int k = i - 2; k <= i + 2; k++) {
            for (int l = j - 2; l <= j + 2; l++) {
              if ((k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION)
                  && !tavolo.isAdiacente(i, j, k, l)) {
                if (!t.getTavolo()[k][l].getStato()) {
                  t.getTavolo()[k][l].setStato(true);
                  t.getTavolo()[k][l].setSfondo(new String(Character.toChars(Unicode.ARANCIONE)));
                } else if (t.getTavolo()[k][l].getSfondo()
                    .equals(new String(Character.toChars(Unicode.GIALLO)))) {
                  t.getTavolo()[k][l].setSfondo(new String(Character.toChars(Unicode.ROSA)));
                }
              }
            }
          }
        }
      }
    }
  }

}
