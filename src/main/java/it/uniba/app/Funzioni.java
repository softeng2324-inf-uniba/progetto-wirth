package it.uniba.app;

/**
 * Funzioni Class.
 * <<Boundary>>
 */
public final class Funzioni {

    private Funzioni() {
        // Private constructor to prevent instantiation
    }

    /**
     * Displays available commands for the game.
     */
    public static void help() {
        System.out.println("Ecco la lista dei comandi disponibili.");
        System.out.println("/Gioca - Mostra le pedine in posizione iniziale.");
        System.out.println("/Vuoto - Mostra il tavoliere vuoto.");
        System.out.println("/Tavoliere - Mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/Qualimosse - Mostra le mosse disponibili al giocatore.");
        System.out.println("/Abbandona - Se si conferma, il giocatore esce dalla partita.");
        System.out.println("/Esci - Dopo aver chiesto conferma, se e' positiva l'app si chiude. Altrimenti continua.");
    }
}
