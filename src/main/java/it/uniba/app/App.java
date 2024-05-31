package it.uniba.app;

import java.util.Scanner;

import it.uniba.app.presenter.FunzioniHome;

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
        Scanner scanner = new Scanner(System.in, "UTF-8");
        FunzioniHome f = new FunzioniHome();
        System.out.println("Benvenuto in ATAXX!");
        if (args.length != 0) {
            if (args[0].equals("--help") || args[0].equals("-h")) {
                f.help();
            } else {
                System.out.println("Digita /help per visualizzare i comandi.");
            }
        }
        f.start(scanner);
    }
}
