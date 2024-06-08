package it.uniba.app.presenter;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Unicode;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 *  Test class di FunzioniHome.java.
 */
class FunzioniHomeTest {

    private FunzioniHome fh;
    /**
    * Setup della classe.
    */
    @BeforeEach
    public void setUp() {
        this.fh = new FunzioniHome();
    }

    @Test
    @DisplayName("Verifichiamo che il tavolo sia inizializzato correttamente")
    void testInizializationeTavolo() {
        assertNotNull(fh.getTavoliere(), "Il tavolo dovrebbe essere inizializzato.");
    }

    @Test
    @DisplayName("Verifichiamo la stampa del tavoliere vuoto, non dovrebbe lanciare eccezzioni")
    void testStampaTavoloVuoto() {
        assertDoesNotThrow(() -> fh.vuoto(),
        "non dovrebbe lanciare eccezioni la stampa del tavoliere vuoto");
    }

    @Test
    @DisplayName("Verifichiamo che una cella venga bloccata correttamente")
    void  testBloccaCellaValida() {
        fh.blocca("/blocca a2");
        Tavoliere tavolo = fh.getTavoliere();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertEquals(roccia, tavolo.getTavolo()[1][0].getSfondo(),
        "La cella A2 dovrebbe essere bloccata.");
    }

    @Test
    @DisplayName("Verifichiamo che non sia possibile bloccare una cella contenente una pedina")
    void  testBloccaCellaNonValida() {
        fh.blocca("/blocca a1");
        Tavoliere tavolo = fh.getTavoliere();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[0][0].getSfondo(),
        "La cella A1 non dovrebbe essere bloccata poiché già occupata.");
    }

    @Test
    @DisplayName("Verifichiamo che non sia possibile bloccare una cella Inesistente")
    void  testBloccaCellaInesistente() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> fh.blocca("/blocca j9"),
        "dovrebbe lanciare un eccezione, non è possibile localizzare una cella inesistente");
    }

    // test numero blocchi massimo 9
    @Test
    @DisplayName("Verifichiamo che non sia possibile bloccare più di 9 celle")
    void  testBloccaCelleMassime() {
        fh.blocca("/blocca c2");
        fh.blocca("/blocca a3");
        fh.blocca("/blocca a4");
        fh.blocca("/blocca a5");
        fh.blocca("/blocca b2");
        fh.blocca("/blocca b3");
        fh.blocca("/blocca b4");
        fh.blocca("/blocca b5");
        fh.blocca("/blocca c1");

        // test di bloccaggio di un'ulteriore cella
        fh.blocca("/blocca c3");
        Tavoliere tavolo = fh.getTavoliere();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[2][2].getSfondo(),
        "La cella C3 non dovrebbe essere bloccata, limite superato.");
    }

    // test bloccaggio pedina

    @Test
    @DisplayName("Verifichiamo che non sia possibile impedire il movimento di una pedina iniziale")
    void  testBloccaPedina() {
        fh.blocca("/blocca a2");
        fh.blocca("/blocca a3");
        fh.blocca("/blocca b1");
        fh.blocca("/blocca b2");
        fh.blocca("/blocca b3");
        fh.blocca("/blocca c1");
        fh.blocca("/blocca c2");

        //blocco un ulteriore cella che bloccherebbe totalmente la pedina in a1.
        fh.blocca("/blocca c3");
        Tavoliere tavolo = fh.getTavoliere();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[2][2].getSfondo(),
        "La cella C3 non dovrebbe essere bloccata, bloccherebbe la pedina a1.");
    }

    @Test
    @DisplayName("Verifichiamo che il metodo chiusura gioco chiuda l'applicazione correttamente dopo la conferma")
    void testChiusuraGiocoSi() {
        Scanner scanner = new Scanner("si\n");
        Boolean exit = fh.chiusuragioco(scanner);
        assertFalse(exit,
        "Il programma si dovrebbe chiudere dopo la conferma");
    }

    @Test
    @DisplayName("Verifichiamo che il metodo chiusura gioco non chiuda l'applicazione dopo aver ricevuto il rifiuto")
    void testChiusuraGiocoNo() {
        Scanner scanner = new Scanner("no\n");
        Boolean exit = fh.chiusuragioco(scanner);
        assertTrue(exit,
        "Il programma non dovrebbe chiudersi dopo la conferma");
    }

    @Test
    @DisplayName("Verifichiamo che il metodo chiusura gioco non termini l'esecuzione dopo un input errato")
    void testChiusuraGiocoErr() {
        Scanner scanner = new Scanner("err\n");
        assertThrows(NoSuchElementException.class, () -> fh.chiusuragioco(scanner),
        "non dovrebbe completare l' esecuzione di chiusuragioco");
    }
}
