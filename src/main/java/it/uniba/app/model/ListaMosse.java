package it.uniba.app.model;

import java.util.List;
import java.util.ArrayList;

/**
 * ListaMosse Class.
 * <<Entity>>
 */
public class ListaMosse {
    private List<Mossa> listaMosse;

    /**
     * Costruttore di ListaMosse.
     */
    public ListaMosse() {
        this.listaMosse = new ArrayList<>();
    }

    /**
     * Metodo che aggiunge una mossa all'array ListaMosse.
     * @param m Mossa da aggiungere alla lista.
     */
    public void addMossa(final Mossa m) {
        this.listaMosse.add(m);
    }

    /**
     * Metodo di stampa della lista di mosse effettuate.
     */
    public void stampaListaMosse() {
        int counter = 1;
        for (Mossa m : this.listaMosse) {
            System.out.println(counter + ". " + m.stampaMossa());
            counter = counter + 1;
        }
    }
}
