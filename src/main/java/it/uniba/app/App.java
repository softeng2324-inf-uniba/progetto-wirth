package it.uniba.app;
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
        if (args.length != 0) {
            if (args[0].equals("--help") || args[0].equals("-h")) {
                f.help();
            } else {
                System.out.println("Digita /help per visualizzare i comandi.");
            }
        }
        f.menu();
    }
}
