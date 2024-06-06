package it.uniba.app.model;

/**
 * Timer Class.
 * <<Entity>>
 */
public class Timer implements Runnable {
    public static final int SECONDO = 1000;
    public static final int ORA = 3600;
    public static final int MINUTO = 60;
    private int counter = 0;


    /**
     * Chiamiamo L'Override sul metodo run() dell'interfaccia Runnable,
     * per poter rendere questa classe un thread.
     */
    @Override
    public final void run() {
        Boolean running = true;
        while (running) {
            try {
                Thread.sleep(SECONDO); // Pausa di 1 secondo
                this.counter++;
            } catch (InterruptedException e) {
                System.out.println("Il Timer è stato interrotto.");
                stampaTimer();
                running = false;
            }
        }
    }

    /**
     * Metodo stampa timer.
     */
    public final void stampaTimer() {
        int ore;
        int minuti;
        int secondi;
        ore = counter / ORA;
        minuti = (counter % ORA) / MINUTO;
        secondi = counter % MINUTO;
        System.out.println("TIMER: " + ore + ":" + minuti + ":" + secondi);
    }

}
