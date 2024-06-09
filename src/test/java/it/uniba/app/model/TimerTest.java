package it.uniba.app.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

 class TimerTest {

    @Test
    @DisplayName("Verifichiamo che venga inizializzato correttamente il timer")
    void startTimerTest() {
        Timer t = new Timer();
        Thread th = new Thread(t);
        assertDoesNotThrow(() -> th.start(),
        "Avviare il timer non dovrebbe lanciare eccezioni");
    }
}
