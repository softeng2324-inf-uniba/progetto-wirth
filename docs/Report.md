# RELAZIONE TECNICA

## Indice


- [RELAZIONE TECNICA](#relazione-tecnica)
  - [Indice](#indice)
  - [1 - INTRODUZIONE](#1---introduzione)
  - [2 - MODELLO DI DOMINIO](#2---modello-di-dominio)
  - [3 - REQUISITI SPECIFICI](#3---requisiti-specifici)
    - [3.1 - REQUISITI FUNZIONALI](#31---requisiti-funzionali)
      - [**Schermata di Avvio:**](#schermata-di-avvio)
      - [**Interfaccia di gioco**](#interfaccia-di-gioco)
      - [**Controlli di gioco**](#controlli-di-gioco)
      - [**Fine del gioco**](#fine-del-gioco)
    - [3.2 - REQUISITI NON FUNZIONALI](#32---requisiti-non-funzionali)
  - [7 - MANUALE UTENTE](#7---manuale-utente)
    - [Componenti del Gioco](#componenti-del-gioco)
    - [Regole del Gioco](#regole-del-gioco)
      - [Inizio del Gioco](#inizio-del-gioco)
      - [Turno di Gioco](#turno-di-gioco)
      - [Fine del Gioco](#fine-del-gioco-1)
    - [Comandi del Gioco](#comandi-del-gioco)
  - [9 - ANALISI RETROSPETTIVA](#9---analisi-retrospettiva)
    - [9.1 - SPRINT 0](#91---sprint-0)

  

## 1 - INTRODUZIONE

**Ataxx**, creato nel 1990 da Dave Crummack e Craig Galley, è un gioco per computer che evolve da un precedente gioco chiamato Assimilation (o Infection). Sebbene non sia mai stato distribuito come gioco da tavolo, presenta somiglianze con Othello per quanto riguarda la cattura delle pedine. Ataxx ha ispirato il gioco **Hexxagon** (1992), che differisce solo per la forma del tavoliere. Esistono numerose varianti di Ataxx, soprattutto come giochi per computer con nomi diversi, configurazioni iniziali variabili e tavolieri che a volte includono caselle non accessibili chiamate "blocchi". Uno dei nomi alternativi piu' comuni è **Blobs**. Nel 2016 è stato rilasciato **Penntagon**, un videogioco per dispositivi mobili che utilizza un tavoliere con caselle pentagonali.

  

L'implementazione verrà realizzata interamente in linguaggio Java, utilizzando la piattaforma di code hosting **GitHub** al fine di ottenere un lavoro di gruppo coeso e ben controllato.

  

## 2 - MODELLO DI DOMINIO

  

Di seguito il modello realizzato attraverso diagrammi UML per rappresentare il dominio di ATAXX.

  

![modello di dominio](./img/modello_dominio.png)

  

## 3 - REQUISITI SPECIFICI

### 3.1 - REQUISITI FUNZIONALI

#### **Schermata di Avvio:**

- Il sistema permette la visualizzazione all'avvio il menu con tutti i comandi disponibili all'utente attraverso il comando **/help**.

  

- Digitando il comando **/gioca** , sarà possibile avviare una nuova partita.

#### **Interfaccia di gioco**

- All'inizio di ogni partita, l'utente visualizzerà la griglia di gioco 7x7 con le pedine in posizione iniziale in formato **UNICODE**, come visualizzato in figura.

-

![tavoliere con pedine](./img/tavoliere_pedine.png)

- Attraverso il comando **/vuoto**, sarà possibile visualizzare il tavoliere 7x7 vuoto, con righe numerate e colonne in ordine alfabetico.

  

- Il Sistema permette di visualizzare attraverso il comando **/tavoliere** la posizione delle pedine sul tavoliere in formato **UNICODE**. In caso la partita non dovesse essere iniziata, allora il sistema consiglierà il comando **/gioca**.

  

#### **Controlli di gioco**

- Il Sistema è progettato in modo tale da riuscire a controllare ogni mossa effettuata dall'utente e far si che rispetti le regole del gioco. In caso di mossa sbagliata, verrà visualizzato un messaggio di errore a schermo.

  

- Al momento della selezione di una pedina, verranno mostrate tutte le possibili mosse effettuabili digitando il comando **/qualimosse**. In caso la partita non dovesse essere iniziata, allora il sistema consiglierà il comando **/gioca**.

> - Verranno visualizzate in giallo le caselle raggiungibili con mosse che generano una nuova pedina.

> - In arancione quelle raggiungibili con mosse che consentono un salto.

>- In rosa quelle che sono raggiungibili con mosse di tipo a) o b).

  

![tavoliere con mosse](./img/tavoliere_mosse.png)

  

#### **Fine del gioco**

- Il programma effettua l'abbandono della partita se l'utente dopo aver digitato il comando **/abbandona** conferma la sua scelta. Il Sistema comunicherà la vittoria dell'altro giocatore con il numero di pedine a sua disposizione.

Se la conferma è negativa, la partita continuerà regolarmente.

  

- Il programma verrà chiuso se digitato il comando **/esci**, l'utente conferma la sua scelta. Altrimenti, l'esecuzione proseguirà dando la possibilità agli utenti di eseguire tutti i comandi a loro disposizione.

  

### 3.2 - REQUISITI NON FUNZIONALI

  

Il container docker dell’app deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16.

  

L'unico terminale Linux supportato è **terminal**, mentre per quanto riguarda Windows sono supportati **Powershell** e **Git Bash** (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it ....).

  

Per eseguire il container bisogna prima di tutto eseguire il comando **docker pull**, copiandolo da GitHub Packages, successivamente bisogna digitare il comando per l'esecuzione del container contenente l'applicazione, ossia:

>docker run --rm -it ghcr.io/softeng2324-inf-uniba/ataxx-base:latest

  

dove **base** verrà sostituito con il nome del gruppo, ossia **Wirth**.

  
  
  

1.  **Usabilità:**

- Il programma fornisce messaggi di errore chiari e comprensibili per input non validi.

- L'interfaccia utente basata su console è semplice e intuitiva, con istruzioni chiare per l'utente.

  

2.  **Manutenibilità:**

- Il codice del programma è ben strutturato e commentato per facilitare la comprensione e le future modifiche, questo viene garantito dall'uso degli strumenti di analisi statica del codice **Checkstyle** e **PMD**.

- Necessario quindi che, nel momento del pull di una nuova porzione di codice o della modifica di una porzione precedentemente scritta, non siano registati errori da questi strumenti.

  

3.  **Affidabilità:**

- Il programma gestisce in modo appropriato gli input non validi senza terminare inaspettatamente o bloccarsi.

- Non sono presenti bug di qualsiasi natura (lieve / strutturale) in grado di compromettere il corretto funzionamento della soluzione proposta, questo viene garantito dallo strumento **SpotBugs**.

- Necessario quindi che, nel momento del pull di una nuova porzione di codice o della modifica di una porzione precedentemente scritta, non siano registati errori da questo strumento.

  

4.  **Scalabilità:**

- Sebbene sia un'applicazione semplice, il codice è scritto seguendo i principi della OOP per permettere l'aggiunta futura di nuove funzionalità, come una modalità di gioco contro il computer.

  

5.  **Portabilità:**

- Per garantire la portabilità del programma sulla maggior parte dei dispositivi, è stata prevista una soluzione che sfrutta sia la portabilità del linguaggio Java, oltre che lo strumento di containerizzazione **Docker**.

- Necessario quindi che tutte le **Docker Image** siano funzionanti nela loro interezza

  

## 7 - MANUALE UTENTE

  

### Componenti del Gioco

- Una scacchiera quadrata di dimensioni 7x7;

- Pedine di due colori differenti per rappresentare i due giocatori (Rosse e Blu);

- Una serie di comandi eseguibili via tastiera dagli utenti Giocatori;

  

### Regole del Gioco

  

#### Inizio del Gioco

  

La scacchiera viene inizializzata con quattro pedine posizionate agli angoli, due di ogni colore, con pedine dello stesso colore sulla stessa diagonale.

  

![tavoliere con pedine](./img/tavoliere_pedine.png)

  

#### Turno di Gioco

  

I giocatori si alternano nel compiere le loro mosse. Durante il proprio turno, un giocatore puo' compiere una delle seguenti azioni:

  

1.  **Spostamento di una pedina:** Il giocatore puo' spostare una delle sue pedine in una casella a distanza 2 vuota (scavalcando una casella) (orizzontalmente, verticalmente o diagonalmente).

2.  **Clonazione di una pedina:** Il giocatore puo' clonare una delle sue pedine, posizionandone una nuova in una casella adiacente vuota.

3.  **Attacco:** Se una pedina viene posizionata, tramite le mosse precedenti, accanto a una o piu' pedine nemiche, queste ultime vengono convertite in pedine del giocatore che ha effettuato la mossa.

  

#### Fine del Gioco

Il gioco termina quando la scacchiera è completamente piena o quando un giocatore non puo' effettuare nessuna mossa valida. Il giocatore con il maggior numero di pedine in gioco vince la partita.

La partita potrebbe terminare anche in prima del raggiungimento delle condizioni suddette nel caso di abbandono di uno dei giocatori.

  

### Comandi del Gioco

  

I comandi utili allo svolgimento della partita, oltre che quelli che permettono la gestione di tutta l'applicazione saranno sempre a disposizione dell'utente tramite linea di comando. Riportiamo qui di seguito una lista dei comandi disponibili attualmente:

  

- /Gioca - Mostra le pedine in posizione iniziale

- /Vuoto - Mostra il tavoliere vuoto.

- /Tavoliere - Mostra la posizione delle pedine sul tavoliere.

- /Qualimosse - Mostra le mosse disponibili al giocatore.

- /Abbandona - Se si conferma, il giocatore esce dalla partita.

- /Esci - Dopo aver chiesto conferma, se è positiva l'app si chiude. Altrimenti continua.

  

## 9 - ANALISI RETROSPETTIVA

  

### 9.1 - SPRINT 0

Dopo il meeting retrospettivo effettuato al termine dello Sprint 0 sono emersi aspetti positivi che hanno rafforzato la cooperazione e l'efficienza nel lavoro all'interno del gruppo. Sono stati anche forniti alcuni e preziosi consigli da applicare nell'immediato per rendere il lavoro più gratificante e giusto per tutti i membri.

Un sunto del risultato dello Sprint 0 è visibile nella lavagna strutturata allegata di seguito.

  

![Lavagna analisi retrospettiva](./img/analisi_retrospettiva.png)