package it.uniba.app.view;

import java.util.Scanner;

import it.uniba.app.presenter.FunzioniHome;
/**
 * Classe Home.
 * <<Boundary>>
 */
public class Home {

    /**
     * Costruttore vuoto.
     */
    public Home() {

    }
    /**
     * Funzione menu.
     * @param scanner oggeto per l'imput dell'utente
     * @param f oggetto di FunzioniHome
     */
    public void menu(final Scanner scanner, final FunzioniHome f) {
        String input = null;
        Boolean flag = true;
        try {
            do {
                System.out.println("Inserire comando (preceduto da /)");
                if (scanner.hasNextLine()) {
                    do {
                        input = scanner.nextLine(); // Inserisce l'input dell'utente nella stringa
                    } while (input == null);
                    if (input.matches("^/blocca\\s+[A-Ga-g]+[1-7]$")) {
                     f.blocca(input);
                    } else {
                    switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                        case "/help":
                            f.help();
                            break;
                        case "/esci":
                            flag = f.chiusuragioco(scanner);
                            break;
                        case "/gioca":
                            f.gioca(scanner);
                            break;
                        case "/vuoto":
                            f.vuoto();
                            break;
                        case "/tavoliere":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/qualimosse":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/abbandona":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/tempo":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        case "/mosse":
                            System.out.println("Prima digita /gioca per avviare una nuova partita");
                            break;
                        default:
                            System.out.println("Errore. Digita /help per visualizzare l'elenco dei comandi ammessi.");
                    }
                }
                    } else {
                    // Gestisci la condizione in cui non ci sono più linee di input
                    System.out.println("Nessuna linea trovata. Uscita dal programma.");
                }
            } while (flag);
        } catch (Exception e) {
            e.printStackTrace(); // Stampa l'eccezione per il debug
        }
        scanner.close();
    }
}
