package it.uniba.app.presenter;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;

import java.util.NoSuchElementException;
import java.util.Scanner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.app.model.Tavoliere;

/**
 *  Test class di FunzioniPartita.java.
 */
class FunzioniPartitaTest {

    private FunzioniPartita fp;
    private FunzioniHome fh;
    private int dim = Tavoliere.DIMENSION - 1;

    @BeforeEach
    void setUp() {
        this.fh = new FunzioniHome();
        this.fh.blocca("/blocca a6");
        this.fp = new FunzioniPartita(new Tavoliere(fh.getTavoliere()));
    }

    @Test
    @DisplayName("Verifica che il metodo di stampa del tavolo non sollevi eccezioni")
    void testStampaTavoloPieno() {
        assertDoesNotThrow(() -> fp.stampaTavolo(),
        "non dovrebbe lanciare eccezioni la stampa del tavoliere");
    }

    @Test
    @DisplayName("Verifica che il metodo abbandona chiuda la partita correttamente dopo la conferma")
    void testAbbandonaSi() {
        Scanner scanner = new Scanner("si\n");
        Boolean abbandona = fp.abbandona(scanner);
        assertFalse(abbandona,
        "dovrebbe abbandonare la partita dopo la conferma");
    }

    @Test
    @DisplayName("Verifica che il metodo abbandona non chiuda la partita dopo aver ricevuto il rifiuto")
    void testAbbandonaNo() {
        Scanner scanner = new Scanner("no\n");
        Boolean abbandona = fp.abbandona(scanner);
        assertTrue(abbandona,
        "non dovrebbe abbandonare la partita dopo la conferma");
    }

    @Test
    @DisplayName("Verifichiamo che il metodo chiusura gioco non termini l'esecuzione dopo un input errato")
    void testAbbandonaErr() {
        Scanner scanner = new Scanner("err\n");
        assertThrows(NoSuchElementException.class, () -> fp.abbandona(scanner),
        "non dovrebbe completare l' esecuzione di chiusuragioco");
    }

    @Test
    @DisplayName("Verifica che il metodo di stampa del tavolo non sollevi eccezioni")
    void testQualimosse() {
        assertDoesNotThrow(() -> fp.qualimosse(),
        "non dovrebbe lanciare eccezioni la stampa del tavoliere con le mosse possibili");
    }

    @Test
    @DisplayName("Verifichiamo se una mossa è disponibile con una pedina non appartenente al giocatore")
    void testIsAvailableNo() {
        Boolean result = fp.isAvailable(true, new int[]{0, 0}, new int[]{1, 1});
        assertFalse(result,
        "La pedina scelta non dovrebbe appartenere al giocatore");
    }

    @Test
    @DisplayName("Verifichiamo se una mossa è disponibile con una pedina appartenente al giocatore")
    void testIsAvailableSi() {
        Boolean result = fp.isAvailable(true, new int[]{dim, 0}, new int[]{dim, 1});
        assertTrue(result,
        "La pedina scelta dovrebbe appartenere al giocatore");
    }

    @Test
    @DisplayName("Verifichiamo se una mossa è disponibile con una pedina appartenente al giocatore")
    void testIsAvailableErr() {
        Boolean result = fp.isAvailable(true, new int[]{dim, 0}, new int[]{dim + 1, dim + 1});
        assertFalse(result,
        "non dovrebbe rendere possibile una mossa verso una cella inesistente");
    }

    @Test
    @DisplayName("Verifichiamo se una mossa non è disponibile da una pedina verso un blocco")
    void testIsAvailableBlocco() {
        Boolean result = fp.isAvailable(true, new int[]{dim, 0}, new int[]{dim - 1, 0});
        assertFalse(result,
        "Non puoi fare una mossa verso un blocco");
    }

    @Test
    @DisplayName("Verifichiamo se una mossa non è disponibile per una mossa troppo lontana")
    void testIsAvailableIrraggiungibile() {
        Boolean result = fp.isAvailable(true, new int[]{dim, 0}, new int[]{dim, dim});
        assertFalse(result,
        "La mossa non dovrebbe essere possibile, troppo lontana");
    }

    @Test
    @DisplayName("Verifichiamo la corretta clonazione di una pedina")
    void testClona() {
        fp.clona(true, new int[]{dim, 1});
        assertNotNull(fp.getTavoliere().getTavolo()[dim][1].getPed(),
        "La pedina dovrebbe essere stata clonata correttamente");
    }

    @Test
    @DisplayName("Verifichiamo il corretto spostamento dalla cella di partenza (start)")
    void testSpostaStart() {
        fp.sposta(true, new int[]{dim, 0}, new int[]{dim, 2});
        assertNull(fp.getTavoliere().getTavolo()[dim][0].getPed(),
        "La pedina dovrebbe essere stata spostata correttamente");
    }

    @Test
    @DisplayName("Verifichiamo il corretto arivo dalla cella di partenza (finish)")
    void testSpostaFinish() {
        fp.sposta(true, new int[]{dim, 0}, new int[]{dim, 2});
        assertNotNull(fp.getTavoliere().getTavolo()[dim][2].getPed(),
        "La pedina dovrebbe essere stata spostata correttamente");
    }
}
