package it.uniba.app.presenter;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Unicode;

import java.util.Scanner;

/**
 *  Test class di FunzioniHome.java.
 */
public class FunzioniHomeTest {

    private FunzioniHome fh;
    /**
    * Setup della classe.
    */
    @BeforeEach
    public void setUp() {
        this.fh = new FunzioniHome();
    }

    @Test
    void testInitializationeTavolo() {
        assertNotNull(fh.getTavolo(), "Il tavolo dovrebbe essere inizializzato.");
    }

    @Test
    void  testBloccaCellaValida() {
        fh.blocca("/blocca a2");
        Tavoliere tavolo = fh.getTavolo();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertEquals(roccia, tavolo.getTavolo()[1][0].getSfondo(),
        "La cella A2 dovrebbe essere bloccata.");
    }

    @Test
    void  testBloccaCellaNonValida() {
        fh.blocca("/blocca a1");
        Tavoliere tavolo = fh.getTavolo();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[0][0].getSfondo(),
        "La cella A1 non dovrebbe essere bloccata poiché già occupata.");
    }

    // test numero blocchi massimo 9
    @Test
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
        Tavoliere tavolo = fh.getTavolo();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[2][2].getSfondo(),
        "La cella C3 non dovrebbe essere bloccata, limite superato.");
    }

    // test bloccaggio pedina

    @Test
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
        Tavoliere tavolo = fh.getTavolo();
        String roccia = new String(Character.toChars(Unicode.ROCCIA));
        assertNotEquals(roccia, tavolo.getTavolo()[2][2].getSfondo(),
        "La cella C3 non dovrebbe essere bloccata, bloccherebbe la pedina a1.");
    }

    @Test
    void testChiusuraGiocoSi() {
        Scanner scanner = new Scanner("si\n");
        Boolean exit = fh.chiusuragioco(scanner);

        assertFalse(exit, "Il programma si dovrebbe chiudere dopo la conferma");
    }

    @Test
    void testChiusuraGiocoNo() {
        Scanner scanner = new Scanner("no\n");
        Boolean exit = fh.chiusuragioco(scanner);

        assertTrue(exit, "Il programma non dovrebbe chiudersi dopo la conferma");
    }
}
