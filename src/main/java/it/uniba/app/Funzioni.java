/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniba.app;

/**
 * Funzioni Class.
 * <<Boundary>>
 */
public class Funzioni {

    /**
     * Constructor for Funzioni class.
     */
    public Funzioni() {

    }

    /**
     * Displays available commands for the game.
     */
    public void help() {
        System.out.println("Ecco la lista dei comandi disponibili. Ognuno di questi presenta una funzionalita' utile per il gioco.");
        System.out.println(" /Gioca - Mostra le pedine in posizione iniziale e si predispone a ricevere la prima mossa. ");
        System.out.println(" /Vuoto - Mostra il tavoliere vuoto. ");
        System.out.println(" /Tavoliere - Se il gioco non e' iniziato suggerisce il comando gioca, altrimenti mostra la posizione delle pedine sul tavoliere.");
        System.out.println(" /Qualimosse - Se il gioco non e' iniziato suggerisce il comando gioca, altrimenti mostra le mosse disponibili al giocatore.");
        System.out.println(" /Abbandona - Dopo aver chiesto conferma, se e' positiva dichiara che l'altro giocatore ha vinto per abbandono. Se e' negativa, il gioco continua.");
        System.out.println(" /Esci -  Dopo aver chiesto conferma, se e' positiva l'app si chiude. Se e' negativa, il gioco continua. ");
    }
}
