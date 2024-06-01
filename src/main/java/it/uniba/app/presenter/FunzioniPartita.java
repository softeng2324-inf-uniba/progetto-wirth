package it.uniba.app.presenter;

import java.util.Scanner;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Timer;
import it.uniba.app.model.Unicode;
import it.uniba.app.view.Partita;
import it.uniba.app.model.Mossa;
import it.uniba.app.model.Pedina;

/**
 * FunzioniPartita Class.
 * <<Controller>>
 */
public class FunzioniPartita {
    private Tavoliere tavolo;
    private Boolean turno;
    private Timer timer;
    private Thread timerTH;
    /**
     * Costruttore di funzioni partita.
     * @param t tavolo
     */
    public FunzioniPartita(final Tavoliere t) {
        this.tavolo = new Tavoliere(t);
        this.turno = true;
        this.timer = new Timer();
        this.timerTH = new Thread(this.timer);
        timerTH.start();
    }

    /**
     * @param scanner
     * @param f
     */
    public void iniziapartita(final Scanner scanner, final FunzioniHome f) {
      Partita p = new Partita();
      p.menupartita(scanner, f, this);
      timerTH.interrupt();
    }

    /**
     * @return
     */
    public Tavoliere getTavolo() {
      return this.tavolo;
    }

    /**
   * Procedura che consente di abbandonare la partita.
   * @param scanner scanner del programma.
   */
  public final Boolean abbandona(final Scanner scanner) {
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
   */
  public void qualimosse() {
    int colorep;
    if (this.turno) {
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

  /**
   * Metodo di stampa del tempo trascorso.
   */
  public void tempo() {
    this.timer.stampaTimer();
  }

  /**
   * Metodo di controllo per l'input di una mossa.
   * @param input
   * @return
   */
  public Boolean isMossa(final String input) {
    if (input.matches("[A-Ga-g]+[1-7]-[A-Ga-g]+[1-7]")) {
      Mossa m = new Mossa(true);
      m.tokenGen(input);
      if (isAvailable(m.getGiocatore(), m.getStart(), m.getFinish())) {
        System.out.println("Mossa concessa.");
      }
      return true;
    } else {
      return false;
    }
  }



  /**
   * @param t
   * @param s
   * @param f
   * @return
   */
  public Boolean isAvailable(final Boolean t, final int[] s, final int[] f) {
    int color;
    if (t) {
      color = Unicode.BLU;
    } else {
      color = Unicode.RED;
    }
    if (this.tavolo.getTavolo()[s[0]][s[1]].getPed() != null
    && this.tavolo.getTavolo()[s[0]][s[1]].getPed().getValoreP().equals(new String(Character.toChars(color)))) {
      System.out.println("HAI SELEZIONATO UNA TUA PEDINA");
      for (int k = s[0] - 2; k <= s[0] + 2; k++) {
        for (int l = s[1] - 2; l <= s[1] + 2; l++) {
          if (k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION) {
            if (k == f[0] && l == f[1]) {
              if (!this.tavolo.getTavolo()[k][l].getStato()) {
                System.out.println("CASELLA VUOTA " + k + l);
                if (this.tavolo.isAdiacente(s[0], s[1], f[0], f[1])) {
                  Pedina nped = new Pedina(color);
                  this.tavolo.getTavolo()[k][l].setPed(nped);
                }
              } else {
                System.out.println("CASELLA PIENA" + k + l);
              }
              System.out.println("MOSSA POSSIBILE");
            } else {
              System.out.println("x");
            }
          }
        }
      }
      return true;
    } else {
      System.out.println("Non hai selezionato una tua pedina");
      return false;
    }
  }
}
