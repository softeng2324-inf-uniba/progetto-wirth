package it.uniba.app;

import java.util.Scanner;

/**
 * Funzioni Class.
 * <<Boundary>>
 */
public class Funzioni {
    /**
     * Costruttore per Funzioni.
     */
    public Funzioni() {
        // Costruttore vuoto.
    }

    /**
     * Metodo che gestisce il menu principale dell'applicazione.
     * Permette all'utente di inserire comandi per eseguire diverse azioni.
     */
    public void menu() {
        Tavoliere tavolo = new Tavoliere();
        Scanner scanner = new Scanner(System.in, "UTF-8");
        String input = null;
        Boolean flag = true;
        try {
            do {
                System.out.println("Inserire comando (preceduto da /)");
                if (scanner.hasNextLine()) {
                    do {
                        input = scanner.nextLine(); // Inserisce l'input dell'utente nella stringa
                    } while (input == null);
                    switch (input.toLowerCase()) { // Converte l'input in minuscolo.
                        case "/help":
                            help();
                            break;
                        case "/esci":
                            chiusuragioco(scanner);
                            break;
                        case "/gioca":
                            gioca(scanner);
                            break;
                        case "/vuoto":
                            tavolo.stampa(false);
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
                        default:
                            System.out.println("Comando non riconosciuto. Digita /help per visualizzare l'elenco dei comandi.");
                    }
                } else {
                    // Gestisci la condizione in cui non ci sono più linee di input
                    System.out.println("Nessuna linea trovata. Uscita dal programma.");
                    break;
                }
            } while (flag);
            // Confronta l'input con "esci" senza contare maiuscole.
        } catch (Exception e) {
            e.printStackTrace(); // Stampa l'eccezione per il debug
        } finally {
            scanner.close(); // Assicurati di chiudere lo scanner nel blocco finally
        }
    }

    /**
     * Lista comandi eseguibili dall'utente.
     */
    public void help() {
        System.out.println("Ecco la lista dei comandi disponibili.");
        System.out.println("/Gioca - Mostra le pedine in posizione iniziale.");
        System.out.println("/Vuoto - Mostra il tavoliere vuoto.");
        System.out.println("/Tavoliere - Mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/Qualimosse - Mostra le mosse disponibili al giocatore.");
        System.out.println("/Abbandona - Se si conferma, il giocatore esce dalla partita.");
        System.out.println("/Esci - Dopo aver chiesto conferma, se è positiva l'app si chiude. Altrimenti continua.");
    }

    /**
     * La funzione ha il compito di chiudere il gioco in maniera corretta.
     * Viene eseguito dopo aver digitato /esci.
     */
    public static void chiusuragioco(final Scanner scanner) {
        Boolean flag = true;
        System.out.println("Sei sicuro di voler uscire dal gioco?(si/no)");
        do {
            String input = scanner.nextLine();
            if(!input.equalsIgnoreCase("si") && !input.equalsIgnoreCase("no")){
                System.out.println("inserisci una conferma (si/no)");
            }
            if (input.equalsIgnoreCase("si")) {
                System.out.println("Stai uscendo dal gioco in maniera corretta.");
                scanner.close();
                System.exit(0);
            } else if (input.equalsIgnoreCase("no")) {
                System.out.println("Sei ancora in gioco");
                flag = false;
            }
        } while (flag);
    }

    /**
     * Metodo che inizia una nuova partita.
     * 
     * @param s Scanner per leggere l'input dell'utente
     */
    public void gioca(final Scanner s) {
        Tavoliere tavolo = new Tavoliere();
        Partita p = new Partita(tavolo);
        tavolo.stampa(true);
        p.iniziapartita(s, this);
    }
}
