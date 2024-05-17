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
        Scanner s = new Scanner(System.in);
        f.menu(s);
        s.close();
    }
}
