package it.uniba.app;

import java.util.Scanner;

/**
 * Main class of the application.
 */
public final class App {
    /**
     * Get a greeting sentence.
     * @return the "Hello World!" string.
     */
    public String getGreeting() {
        return "Hello World!!!";
    }

    /**
     * Entrypoint of the application.
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        Funzioni f = new Funzioni();
        System.out.println("Benvenuto in ATAX!");
        System.out.println("Digita help per visualizzare i comandi.");
        Scanner scanner = new Scanner(System.in); // Inizializzazione scanner
        String input;
        do {
            input = scanner.nextLine(); // Inserisce l'input dell'utente nella stringa
            switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                case "/help":
                    f.help();
                    break;
                case "/esci":
                    f.chiusuragioco();
                    break;
                default:
                    System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
            }
        } while (!input.equalsIgnoreCase("esci")); // Confronta l'input con "esci" senza contare maiuscole.
        scanner.close();
    }
}
