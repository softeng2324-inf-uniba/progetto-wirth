package it.uniba.app.presenter;

import java.util.Scanner;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Timer;
import it.uniba.app.model.Unicode;
import it.uniba.app.util.Utilities;
import it.uniba.app.view.Partita;
import it.uniba.app.model.ListaMosse;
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
    private ListaMosse list;
    private Utilities util;

    /**
     * Costruttore di funzioni partita.
     * @param t tavolo
     */
    public FunzioniPartita(final Tavoliere t) {
        this.tavolo = new Tavoliere(t);
        this.turno = true;
        this.timer = new Timer();
        this.timerTH = new Thread(this.timer);
        this.list = new ListaMosse();
        this.util = new Utilities();
        timerTH.start();
    }

    /**
     * Metodo per iniziare una partita.
     * @param scanner Scanner di input.
     * @param f Oggetto FunzioniHome.
     */
    public void iniziapartita(final Scanner scanner, final FunzioniHome f) {
      Partita p = new Partita();
      p.menupartita(scanner, f, this);
      timerTH.interrupt();
    }

    /**
     * Funzione di getTavolo.
     * @return variabile tavolo
     */
    public Tavoliere getTavoliere() {
      return this.tavolo;
    }

    /**
     * Metodo di stampa del tavoliere pieno.
     */
    public void stampaTavolo() {
      this.tavolo.stampa(true);
    }

  /**
   * Procedura che consente di abbandonare la partita.
   * @param scanner scanner del programma.
   */
  public final Boolean abbandona(final Scanner scanner) {
    System.out.println("Inserire conferma di abbandono? (si/no)");
    do {
      String input = scanner.nextLine();
      if (!input.equalsIgnoreCase("si") && !input.equalsIgnoreCase("no")) {
        System.out.println("inserisci una conferma (si/no)");
      }
      if (input.equalsIgnoreCase("si")) {
        System.out.println("Abbandono effettuato");
        int pedinevincitore = util.contaPedine(this.tavolo, !this.turno);
        String vincitore = util.getNome(!this.turno);
        System.out.println("Il giocatore " + vincitore + " ha vinto con " + pedinevincitore + " pedine");
        return false;
      } else if (input.equalsIgnoreCase("no")) {
        System.out.println("Conferma rifiutata ritorno alla partita ");
        return true;
      }
    } while (true);
  }



  /**
   * Funzione che stampa il tavolo con le mosse possibili del giocatore
   * chiamante.
   */
  public void qualimosse() {
    Tavoliere t = new Tavoliere(this.tavolo);
    mosseGialle(util.getColoreGiocatore(this.turno), t);
    mosseDistanza(util.getColoreGiocatore(this.turno), t);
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
                  && !util.isAdiacente(i, j, k, l)) {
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
   * Metodo di controllo se la mossa è possibile.
   * @param t
   * @param s
   * @param f
   * @return valore booleano
   */
  public Boolean isAvailable(final Boolean t, final int[] s, final int[] f) {
    String c = new String(Character.toChars(util.getColoreGiocatore(t)));
    if (this.tavolo.getTavolo()[s[0]][s[1]].getPed() != null
    && this.tavolo.getTavolo()[s[0]][s[1]].getPed().getValoreP().equals(c)) {
      for (int k = s[0] - 2; k <= s[0] + 2; k++) {
        for (int l = s[1] - 2; l <= s[1] + 2; l++) {
          if (k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION) {
            if (k == f[0] && l == f[1]) {
              if (!this.tavolo.getTavolo()[k][l].getStato()) {
              return true;
              } else {
                System.out.println("CASELLA PIENA -- reinserire mossa ");
                return false;
              }
            }
          }
        }
      }
      System.out.println("Casella irraggiungibile dalle pedine ");
      return false;
    } else {
      System.out.println("Non hai selezionato una pedina del tuo colore ");
      return false;
    }
  }

  /**
   * Funzione che sceglie la mossa da effettuare.
   * @param input stringa della mossa da effettuare
   */
  public void effettuaMossa(final String input) {
    Mossa m = new Mossa(this.turno);
    m.tokenGen(input, this.util);
    if (isAvailable(m.getGiocatore(), m.getStart(), m.getFinish())) {
      if (util.isAdiacente(m.getStart()[0], m.getStart()[1], m.getFinish()[0], m.getFinish()[1])) {
        clona(m.getGiocatore(), m.getFinish());
      } else {
        sposta(m.getGiocatore(), m.getStart(), m.getFinish());
      }
      cattura(m.getGiocatore(), m.getFinish());
      this.list.addMossa(m);
      changeTurno();
      this.tavolo.stampa(true);
    }
  }

  /**
   * Metodo che effettua la mossa di clonazione.
   * @param b colore del giocatore
   * @param f posizione di arrivo della pedina
   */
  public void clona(final Boolean b, final int[] f) {
          Pedina ped = new Pedina(util.getColoreGiocatore(b));
          this.tavolo.getTavolo()[f[0]][f[1]].setPed(ped);
  }

  /**
   * Metodo che effettua la mossa di spostamento.
   * @param b colore del giocatore
   * @param s posizione di inizio della pedina
   * @param f posizione di arrivo della pedina
   */
  public void sposta(final Boolean b, final int[] s, final int[] f) {
          Pedina ped = new Pedina(util.getColoreGiocatore(b));
          this.tavolo.getTavolo()[s[0]][s[1]].setPed(null);
          this.tavolo.getTavolo()[f[0]][f[1]].setPed(ped);
  }

  /**
   * Metodo di cattura pedine.
   * @param b colore del giocatore
   * @param f posizione di arrivo della pedina
   */
  public void cattura(final Boolean b, final int[] f) {
    String c = new String(Character.toChars(util.getColoreGiocatore(b)));
    Pedina ped = new Pedina(util.getColoreGiocatore(b));
    for (int k = f[0] - 1; k <= f[0] + 1; k++) {
      for (int l = f[1] - 1; l <= f[1] + 1; l++) {
        if (k >= 0 && k < Tavoliere.DIMENSION && l >= 0 && l < Tavoliere.DIMENSION) {
          if (this.tavolo.getTavolo()[k][l].getPed() != null
          && !this.tavolo.getTavolo()[k][l].getPed().getValoreP().equals(c)) {
            this.tavolo.getTavolo()[k][l].setPed(ped);
          }
        }
      }
    }
  }

  /**
   * Metodo di cambio turno.
   */
  public void changeTurno() {
    this.turno = !this.turno;
  }

  /**
   * Funzione di stampa dell mossse.
   */
  public void mostramosse() {
    this.list.stampaListaMosse();
  }

  /**
   * Funzione di controllo del tavoliere.
   * @return booleano di controllo
   */
  public Boolean controllocelle() {
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
        for (int j = 0; j < Tavoliere.DIMENSION; j++) {
            if (!this.tavolo.getTavolo()[i][j].getStato()) {
              return false;
            }
        }
    }
    return true;
  }

  /**
   * Metodo per il calcolo del vincitore.
   */
  public void vincitore() {
    int contBlu = 0;
    int contRed = 0;
    String winner;
    int pedinewinner;
    contBlu = util.contaPedine(this.tavolo, true);
    contRed = util.contaPedine(this.tavolo, false);
    if (contBlu < contRed) {
      winner = util.getNome(false);
      pedinewinner = contRed;
      } else
        if (contBlu > contRed) {
          winner = util.getNome(true);
          pedinewinner = contBlu;
        } else {
        winner = "Pareggio";
        pedinewinner = contBlu;
      }
      if (winner.equals("Pareggio")) {
      System.out.println("La partita è terminata in " + winner + " con " + pedinewinner + " pedine ");
      } else {
      System.out.println("Il vincitore della partita è il giocatore: " + winner + " con " + pedinewinner + " pedine ");
      }
    }


/**
 * Metodo di controllo sulla possibilità di movimento di un giocatore.
 * @return boleano di controllo
 */
public boolean impMovimento() {
  int color = util.getColoreGiocatore(this.turno);
  String giocatore = util.getNome(this.turno);
  System.out.println("Turno del " + giocatore);
    for (int i = 0; i < Tavoliere.DIMENSION; i++) {
        for (int j = 0; j < Tavoliere.DIMENSION; j++) {
            if (this.tavolo.getTavolo()[i][j].getPed() != null
            && this.tavolo.getTavolo()[i][j].getPed().getValoreP().equals(new String(Character.toChars(color)))) {
                for (int k = i - 2; k <= i + 2; k++) {
                    for (int l = j - 2; l <= j + 2; l++) {
                        if ((k >= 0 && k < Tavoliere.DIMENSION && l >= 0
                        && l < Tavoliere.DIMENSION) && !(k == i && l == j)) {
                            if (!this.tavolo.getTavolo()[k][l].getStato()) {
                              System.out.println("Il giocatore " + giocatore + " può effettuare una mossa");
                                return false;
                            }
                        }
                    }
                }
            }
        }
    }
    System.out.println("Nessuna mossa a disposizione per il giocatore " + giocatore);
    return true;
}

}
