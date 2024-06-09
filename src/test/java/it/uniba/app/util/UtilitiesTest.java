package it.uniba.app.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import it.uniba.app.model.Tavoliere;
import it.uniba.app.model.Unicode;
import it.uniba.app.presenter.FunzioniHome;

/**
 *  Test class di Utilities.java.
 */
class UtilitiesTest {

    private Utilities util;

    @BeforeEach
    void setUp() {
        this.util = new Utilities();
    }

    @Test
    @DisplayName("Verifichiamo che la funzione contaBlocchi restituisca il numero di blocchi corretto "
    + "intorno alla cella passata in input")
    void contaBlocchiTest() {
        FunzioniHome fh = new FunzioniHome();
        fh.blocca("/blocca a2");
        fh.blocca("/blocca d3");
        fh.blocca("/blocca c3");
        assertEquals(2, util.contaBlocchi(0, 0, fh.getTavoliere()),
        "Il numero di blocchi intorno ad A1 dovrebbe essere di 2");
    }

    @Test
    @DisplayName("Verifichiamo che la funzione getColoreGiocatore restituisca il nome"
    + " del giocatore passato in input (true -> Blu; false -> Rosso)")
    void getNomeTest() {
        assertEquals("Blu", util.getNome(true),
        "il booleano true dovrebbe corrispondere al giocatore Blu");
    }

    @Test
    @DisplayName("Verifichiamo che la funzione getColoreGiocatore restituisca il codice unicode"
    + " del giocatore passato in input (true -> Blu; false -> Rosso)")
    void getColoreGiocatoreTest() {
        assertEquals(Unicode.BLU, util.getColoreGiocatore(true),
        "il booleano true dovrebbe corrispondere al giocatore Blu");
    }

    @Test
    @DisplayName("Verifichiamo che la funzione contaPedine restituisca"
    + " il numero di pedine per il booleano passato in input")
    void contaPedineTest() {
        FunzioniHome fh = new FunzioniHome();
        assertEquals(2, util.contaPedine(fh.getTavoliere(), true),
        "Il numero di pedine blu dovrebbe essere di 2");
    }

    @Test
    @DisplayName("Verifichiamo che la funzione convertLettersToNumber restituisca i valori convertiti"
    + " secondo questo pattern (A -> 0, B -> 1 ...)")
    void convertLettersToNumberTest() {
        assertEquals(0, util.convertLettersToNumber("A"),
        "il carattere a dovrebbe far restituire 0 alla funzione");
    }

    @Test
    @DisplayName("Verifichiamo che la funzione convertLettersToNumber Non possa restituire valori superiori a G")
    void convertLettersToNumberErrTest() {
        assertEquals(-1, util.convertLettersToNumber("H"),
        "il carattere non dovrebbe restituire valori consentiti");
    }

    @Test
    @DisplayName("Verifichiamo il corretto funzionamento di IsAdiacente (True)")
    void isAdiacenteTestSi() {
        assertTrue(util.isAdiacente(1, 1, 2, 2),
        "La funzione dovrebbe restituire True");
    }

    @Test
    @DisplayName("Verifichiamo il corretto funzionamento di IsAdiacente (True)")
    void isAdiacenteTestNo() {
        assertFalse(util.isAdiacente(1, 1, Tavoliere.DIMENSION, Tavoliere.DIMENSION),
        "La funzione dovrebbe restituire False");
    }
}
