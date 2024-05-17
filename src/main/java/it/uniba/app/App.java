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
        System.out.println("Benvenuto in ATAXX!");
        System.out.println("Digita help per visualizzare i comandi.");
        Tavoliere tavolo = new Tavoliere();
        Scanner scanner = new Scanner(System.in, "UTF-8");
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
                case "/gioca":
                    break;
                case "/vuoto":
                    tavolo.stampa();
                    break;
                case "/tavoliere":
                    System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                case "/qualimosse":
                System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                case "/abbandona":
                System.out.println("Non sei ancora in partita, digita /gioca per iniziare una nuova partita.");
                    break;
                default:
                    System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
            }
        } while (!input.equalsIgnoreCase("esci")); // Confronta l'input con "esci" senza contare maiuscole.
    scanner.close();
    }
}
