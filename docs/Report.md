# RELAZIONE TECNICA

## Indice


- [RELAZIONE TECNICA](#relazione-tecnica)
  - [Indice](#indice)
  - [1 - INTRODUZIONE](#1---introduzione)
  - [2 - MODELLO DI DOMINIO](#2---modello-di-dominio)
  - [3 - REQUISITI SPECIFICI](#3---requisiti-specifici)
    - [3.1 - REQUISITI FUNZIONALI](#31---requisiti-funzionali)
      - [Schermata di Avvio:](#schermata-di-avvio)
      - [Interfaccia di gioco](#interfaccia-di-gioco)
      - [Controlli e funzionalità di gioco](#controlli-e-funzionalità-di-gioco)
      - [Fine del gioco](#fine-del-gioco)
    - [3.2 - REQUISITI NON FUNZIONALI](#32---requisiti-non-funzionali)
  - [4 - SYSTEM  DESIGN](#4---system-design)
    - [4.1 - DIAGRAMMA DEI PACKAGE](#41---diagramma-dei-package)
  - [5 - OO DESIGN](#5---oo-design)
    - [5.1 - DECISIONI IN RIFERIMENTI AI PRINCIPI DI OO DESIGN](#51---decisioni-in-riferimenti-ai-principi-di-oo-design)
  - [6 - RIEPILOGO DEI TEST](#6---riepilogo-dei-test)
    - [Casi di test](#casi-di-test)
  - [7 - MANUALE UTENTE](#7---manuale-utente)
    - [Componenti del Gioco](#componenti-del-gioco)
    - [Regole del Gioco](#regole-del-gioco)
      - [Inizio del Gioco](#inizio-del-gioco)
      - [Turno di Gioco](#turno-di-gioco)
      - [Fine del Gioco](#fine-del-gioco-1)
    - [Comandi del Gioco](#comandi-del-gioco)
  - [8 - PROCESSO DI SVILUPPO E ORGANIZZAZIONE DEL LAVORO](#8---processo-di-sviluppo-e-organizzazione-del-lavoro)
  - [9 - ANALISI RETROSPETTIVA](#9---analisi-retrospettiva)
    - [9.1 - SPRINT 0](#91---sprint-0)
    - [9.2 - SPRINT 1](#92---sprint-1)
  - [CREDITS](#credits)

  

## 1 - INTRODUZIONE

**Ataxx**, creato nel 1990 da Dave Crummack e Craig Galley, è un gioco per computer che evolve da un precedente gioco chiamato Assimilation (o Infection). Sebbene non sia mai stato distribuito come gioco da tavolo, presenta somiglianze con Othello per quanto riguarda la cattura delle pedine. Ataxx ha ispirato il gioco **Hexxagon** (1992), che differisce solo per la forma del tavoliere. Esistono numerose varianti di Ataxx, soprattutto come giochi per computer con nomi diversi, configurazioni iniziali variabili e tavolieri che a volte includono caselle non accessibili chiamate "blocchi". Uno dei nomi alternativi piu' comuni è **Blobs**. Nel 2016 è stato rilasciato **Penntagon**, un videogioco per dispositivi mobili che utilizza un tavoliere con caselle pentagonali.

  

L'implementazione verrà realizzata interamente in linguaggio Java, utilizzando la piattaforma di code hosting **GitHub** al fine di ottenere un lavoro di gruppo coeso e ben controllato.

  

## 2 - MODELLO DI DOMINIO

  

Di seguito viene allegato il modello realizzato attraverso la notazione UML per rappresentare il dominio con prospettiva concettuale di ATAXX.



![modello di dominio](./img/modello_dominio.png)

  

## 3 - REQUISITI SPECIFICI

### 3.1 - REQUISITI FUNZIONALI

#### **Schermata di Avvio:**

- Il sistema permette la visualizzazione all'avvio il menu con tutti i comandi disponibili all'utente attraverso il comando **/help** _(ISSUE USER STORY #21)_.


  

- Digitando il comando **/gioca** , sarà possibile avviare una nuova partita _(ISSUE USER STORY #22)_.

#### **Interfaccia di gioco**

- All'inizio di ogni partita, l'utente visualizzerà la griglia di gioco 7x7 con le pedine in posizione iniziale in formato **UNICODE**, come visualizzato in figura _(ISSUE USER STORY #24)_.


![tavoliere con pedine](./img/tavoliere_pedine.png)

- Attraverso il comando **/vuoto**, sarà possibile visualizzare il tavoliere 7x7 vuoto, con righe numerate e colonne in ordine alfabetico _(ISSUE USER STORY #23)_.

  

- Il Sistema permette di visualizzare attraverso il comando **/tavoliere** la posizione delle pedine sul tavoliere in formato **UNICODE**. In caso la partita non dovesse essere iniziata, allora il sistema consiglierà il comando **/gioca** _(ISSUE USER STORY #24)_.


- A partita non in corso, al comando **/blocca xn**, dove xn sono le coordinate di una casella, la casella xn non è accessibile per le pedine ed è mostrata sul tavoliere con una roccia _(ISSUE USER STORY #94)_.

  Non è possibile bloccare:
> - le caselle di partenza del gioco;
>- tutte le caselle adiacenti a una casella di partenza del gioco, rendendo impossibile la mossa di espansione di una pedina a inizio gioco;
  >- tutte le caselle a distanza 2 da una casella di partenza del gioco, rendendo impossibile la mossa di salto di una pedina a inizio gioco Non è possibile bloccare più di 9 caselle.
  

#### **Controlli e funzionalità di gioco**

- Il Sistema è progettato in modo tale da riuscire a controllare ogni mossa effettuata dall'utente e far si che rispetti le regole del gioco. Nel caso in cui venga inserita una mossa non valida, verrà visualizzato un messaggio di errore a schermo.


- Digitando il comando **/qualimosse** il programma stamperà un tavoliere contenente le mosse effettuabili dal giocatore che ha digitato il comando.
Le mosse possibili saranno così visualizzate _(ISSUE USER STORY #25)_

> - Verranno visualizzate in giallo le caselle raggiungibili con mosse che generano una nuova pedina.

> - In arancione quelle raggiungibili con mosse che consentono un salto.

>- In rosa quelle che sono raggiungibili con mosse di tipo a) o b).

 In caso la partita non dovesse essere iniziata, allora il sistema consiglierà il comando **/gioca**


![tavoliere con mosse](./img/tavoliere_mosse.png)

- Un giocatore può **clonare** una sua pedina in una casella **adiancente** a quella di partenza attraverso una notazione algebrica del tipo: **a1-a2**, dove a1 è la casella di partenza e a2 è quella di arrivo (adiacente) _(ISSUE USER STORY #86)_.
  
- Un giocatore può anche spostare una propria pedina **saltando** una casella adiacente attraverso una notazione algebrica del tipo: **a1-a3**, dove a1 è la casella di partenza e a3 è quella di arrivo (a distanza 2) _(ISSUE USER STORY #87)_.
  
  La casella di arrivo deve essere libera e non deve essere adiacente alla casella originaria. 
  La casella saltata può anche essere occupata da una propria pedina o da una pedina avversaria.

- Un giocatore può anche **catturare** una pedina avversaria come effetto di una mossa. Se al termine di una mossa vi sono pedine avversarie adiacenti alla casella di arrivo, sia per la mossa di clonazione che di spostamento, queste vengono catturate cambiando il loro colore colore _(ISSUE USER STORY #88)_. 

- Un giocatore può visualizzare lo storico delle mosse effettuate attraverso il comando **/mossa**, in notazione algebrica del tipo **1. a2-a3 (R); 2. g4-g5 (B);** _(ISSUE USER STORY #89)_

- Se un giocatore è impossibilitato a muoversi, ossia non riesce a muovere nessuna pedina del proprio colore, l'app passa il turno all'altro giocatore comunicando un messaggio di cambio turno _(ISSUE USER STORY #91)_.

- Si può visualizzare il tempo di gioco trascorso dall'inizio della partita con il comando **/tempo**, in formato **ore:minuti:secondi** _(ISSUE USER STORY #93)_.

#### **Fine del gioco**

- Il programma effettua l'abbandono della partita se l'utente dopo aver digitato il comando **/abbandona** conferma la sua scelta. Il Sistema comunicherà la vittoria dell'altro giocatore con il numero di pedine a sua disposizione _(ISSUE USER STORY #26)_. 

  Se la conferma è negativa, la partita continuerà regolarmente.


- Il programma verrà chiuso se digitato il comando **/esci**, l'utente conferma la sua scelta. Altrimenti, l'esecuzione proseguirà dando la possibilità agli utenti di eseguire tutti i comandi a loro disposizione _(ISSUE USER STORY #27)_.

- Il giocatore può visualizzare il fine partita con il **vincitore** (Rosso o Blu) e riporta i punti del Rosso e Blu contando le rispettive pedine. Questo avviene se nessuna pedina può essere mossa perché le caselle del tavoliere sono state tutte riempite. L'app si predispone a ricevere nuovi comandi _(ISSUE USER STORY #92)_.

### 3.2 - REQUISITI NON FUNZIONALI

  

Il container docker dell’app deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16.

  

L'unico terminale Linux supportato è **terminal**, mentre per quanto riguarda Windows sono supportati **Powershell** e **Git Bash** (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it ....).

  

Per eseguire il container bisogna prima di tutto eseguire il comando **docker pull**, copiandolo da GitHub Packages, successivamente bisogna digitare il comando per l'esecuzione del container contenente l'applicazione, ossia:

>docker run --rm -it ghcr.io/softeng2324-inf-uniba/ataxx-base:latest

  

dove **base** verrà sostituito con il nome del gruppo, ossia **Wirth**.

I casi di test programmati devono essere tutti definiti come **PASSED** e lo strumento di analisi statica **PMD** non deve ritornare alcun tipo di eccezione.
  
  

1.  **Usabilità:**

- Il programma fornisce messaggi di errore chiari e comprensibili per input non validi.

- L'interfaccia utente basata su console è semplice e intuitiva, con istruzioni chiare per l'utente.

  

2.  **Manutenibilità:**

- Il codice del programma e quello relativo ai test sono ben strutturati e commentati per facilitare la comprensione e le future modifiche, questo viene garantito dall'uso degli strumenti di analisi statica del codice **Checkstyle** e **PMD**.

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

## 4 - SYSTEM DESIGN


Abbiamo inizialmente duarante lo Sprint 1 partizionato il sistema suddividendo le classi secondo la notazione **ECB (Entity, Control, Boundary)**. 

> - La classe di tipo **Entity** è una classe che deriva dal **"concetto"** del modello di dominio ed è responsabile della persistenza dei dati incapsulati dall’astrazione.
> - La classe di tipo **Control** è responsabile del flusso di controllo della user story e contiene la logica dell'applicazione.
>-  La classe di tipo **Boundary** invece, è responsabile della comunicazione con un attore. Rappresenta un’interfaccia con l’ambiente esterno, come per esempio le interfacce utente, ossia il menu o i dialoghi nel nostro caso.

Durante lo sprint applicando lo stile architetturale Model View Presenter (che melgio si adatta alla prima versione in ECB)

Per prima cosa abbiamo identificato i maggiori componenti del sistema e abbiamo stabilito le relazioni tra essi. Di seguito allegati **diagrammi dei package e i diagrammi dei componenti**. 


### 4.1 - DIAGRAMMA DEI PACKAGE

Abbiamo realizzato il diagramma che rappresenta tutti i package del sistema, utilizzando lo stile architetturale **Model-View-Presenter (MVP)**, uno stile che suddivide l'architettura del software il tre sottosistemi. 
> **Model** Include oggetti che rappresentano il dominio dell'applicazione o metodi per accedere ai dati, nel nostro caso le classi **Cella, Mossa, Pedina, Tavoliere ecc..**
> 
> **View** permette la rappresentazione visuale dei dati, infatti al suo interno sono presenti le classi che interagiscono con l'utente, come **Home e Partita**.
> 
> **Presenter** riceve le azioni dell'utente da View e le modifiche sugli oggetti da parte di Model. 

Questa implementazione è strutturata in modo tale che Model e View non comunichino fra di loro, ma solo con Presenter.
Abbiamo inserito anche il pacchetto **Utilities**, che contiene al suo interno metodi utilizzabili dalle altre classi.

![Diagramma dei package](./img/diagramma_dei_package.png)

## 5 - OO DESIGN

Di seguito allegati i **diagrammi delle classi con prospettiva software** che descrivono il tipo degli oggetti che fanno parte di un sistema e le varie tipologie di relazioni statiche fra di essi. In particolar modo, al fine di migliorare la leggibilità e la comprensione di quando i seguenti diagrammi mostrano, verrano presentati una serie di diagrammi ognuno facente riferimento ad una specifica user story.



![Diagramma delle classi abbandona](./img/abbandona.jpg)

![Diagramma delle classi gioca](./img/gioca.jpg)

![Diagramma delle classi tempo](./img/movimenti.jpg)

![Diagramma delle classi movimenti](./img/qualimosse.jpg)

![Diagramma delle classi qualimosse](./img/tempo.jpg)


Successivamente abbiamo rappresentato i **diagrammi di sequenza per le user story** considerate più importanti, che mostrano l’interazione tra oggetti con enfasi sulla sequenza dei messaggi e documenta, dal punto di vista del software, il comportamento di un gruppo di oggetti che realizzano un singolo scenario di utilizzo del sistema.

![Diagramma di sequenza clona](./img/diagramma_di_sequenza_clona.png)
![Diagramma di sequenza cattura](./img/diagramma_sequenza_cattura.png)
![Diagramma di sequenza sposta](./img/diagramma_sequenza_sposta.png)
![Diagramma di sequenza abbandona](./img/diagramma_sequenza_abbandona.png)
![Diagramma di sequenza qualimosse](./img/diagramma_sequenza_qualimosse.png)
![Diagramma di sequenza iniziapartita](./img/diagramma_sequenza_nuova_partita.png)
![Diagramma di sequenza tempo](./img/diagramma_sequenza_tempo.png)

### 5.1 - DECISIONI IN RIFERIMENTI AI PRINCIPI DI OO DESIGN

Per gestire il programma sono stati adottati diversi principi, ad esempio per poter visualizzare il tavolo prima ancora di poter entrare in partita, qualsiasi tavolo creato per "giocare" è una copia del **Prototype**.

Per semplificare il codice e renderlo più leggero, per quanto riguarda le pedine gestite all'interno di una matrice di celle, viene adottato il principio **Flyweight** che permette di memorizzare questi oggetti a grana fine dentro un oggetto Tavoliere.

Anche grazie allo stile architetturale adottato, gli utenti hanno un accesso agli oggetti secondo il principio di **Proxy** dove è possibile chiamare degli oggetti **Model** dalle **View** passando da delle chiamate controllate dalle classi **Presenter**.

Per gestire il comportamento delle celle durante la partita (ovvero quali accessibili e quali no), abbiamo deciso di adottare il principio di **State**, dove viene salvato un oggetto Booleano all'interno delle celle che ne memorizza lo stato.

Infine si è deciso, in particolare per il metodo **qualimosse**, dove era necessario catturare e modificare l'oggetto **Tavoliere** per poter visualizzare le "mosse" accessibili, abbiamo adottato il principio di **Memento**, dove senza violarne l'incapsulamento di quest'ultimo viene creata una copia che alla fine verrà visualizzata.



## 6 - RIEPILOGO DEI TEST
I test sviluppati tramite **JUnit** rispettano i criteri fondamentali del **White-Box testing**, in altri termini un testing unitario. Di fatti tutte le classi test sono state create al termine del processo di sviluppo, quindi conoscendo a priori l'implementazione e le specifiche.

I test seguono vari principi secondo i quali possiamo definire il programma come sicuro ed efficiente per ogni utente.

Grazie a vari criteri di testing basati su specifiche funzioni del programma:
- Criteri basati sulle **istruzioni** e sulle loro corrette esecuzioni;
- Criteri sul corretto **flusso di controllo** dell'applicativo;
- Criteri sul **flusso di dati** monitorandone la modifica

E' risultato necessario identificare delle vere e proprie "Classi" di dati sui quali applicare i test, ovvero le classi con più logica algoritmica all'interno delle loro istruzioni. Queste includono in linea generale:
- Un input corretto (Per cui il metodo / la funzione non ritornerebbe alcun errore)
- Un input errato (Il quale genera una risposta di rigetto da parte della soluzione)
- Un input non appartenente al dominio dell'input richiesto (Il quale viene rigettato dal software che continua la sua esecuzione senza alcuna ripercussione)


Tutti i test sono presenti al seguente percorso:
>progetto-wirth/src/test/java/it/uniba/app/

I test sono così suddivisi:
```plaintext
|-test/java/it/uniba/app/
|-- AppTest.java
|-- model/
|   |    |-- TimerTest.java
|-- presenter/
|   |    |-- FunzioniHomeTest.java
|   |    |-- FunzioniPartitaTest.java
|-- util/
|   |    |-- UtilitiesTest.java
```

### CASI DI TEST

**1** in TimerTest

**10** in FunzioniHomeTest

**13** in FunzioniPartitaTest

**8** in UtilitiesTest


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

- /Tempo - Viene visualizzato il tempo trascorso dall'inizio della partita

- /Mosse - Viene visualizzata la lista delle mosse effettuate nel corso della partita -- Formato -> 1. A2-A3 (B)

- /blocca (cella) - Viene resa inutilizzabile la cella indicata e verrà visualizzata l'emoji di una roccia

- (cella)-(cella) - Viene effettuata la mossa indicata (Clonazione - Spostamento)

- /Esci - Dopo aver chiesto conferma, se è positiva l'app si chiude. Altrimenti continua.



## 8 - PROCESSO DI SVILUPPO E ORGANIZZAZIONE DEL LAVORO

Il progetto è stato diviso in 3 principali **Sprint** (**Sprint 0, Sprint 1 e Sprint 2**).

- Nel primo, ossia lo **Sprint 0**, abbiamo impostato il repository di GitHub secondo le direttive impartite dalla traccia. 
Dopo aver creato la **Milestone**, abbiamo definito la **Project Board** con i 5 stati delle issue, assegnate ad almeno un componente del team.
Abbiamo anche inserito le immagini di documentazione relativa al nostro repository e abbiamo aggiornato tutti i documenti già presenti.

- Nello **Sprint 1**, come prima cosa abbiamo corretto gli errori dello Sprint precedente. Successivamente abbiamo abbozzato la relazione tecnica nel file **Report.md** aggiornandola alle nuove aggiunte nel sistema.
  
  Poi abbiamo implementato le prime **user story** , come **/help**, **/gioca**, **/vuoto**, **/tavoliere**, **/qualimosse**, **/abbandona**, **/esci**.
  Ogni classe è stata etichettata da JavaDoc che specificano il tipo **ECB** (**Entity**, **Control**, **Boundary**) se applicabile, e riassume la responsabilità della classe.


- Infine nello **Sprint 2**, ossia l'ultimo Sprint, abbiamo prima di tutto corretto gli errori dello Sprint precedente creando issue apposite; Poi abbiamo completato la **relazione tecnica**, aggiornando le sezioni con le ultime modifiche e le ultime aggiunte a livello implementativo. Abbiamo applicato i principi di **OO design** e abbiamo adattato il sistema in funzione dei criteri di **System Design**.
  
    Abbiamo introdotto nuove user story, come: 
  - giocare una nuova pedina in una casella adiacente a una propria pedina;
  - spostare una propria pedina saltando una casella adiacente;
  - catturare una pedina avversaria come effetto di una mossa **( /cattura )**;
  - mostrare le mosse giocate;
  - passare il turno per impossibilità di movimento;
  - visualizzare il fine partita con il vincitore e i punti segnati;
  - mostrare il tempo di gioco **( /timer )**;
  - voglio impostare caselle non accessibili **( /blocca )**.

Come richiesto, abbiamo suddiviso i compiti in egual maniera, in modo da poter lavorare a delle issue sia singolarmente ma anche in coppia. 
In questo modo siamo riusciti a partizionare la mole di lavoro e poter essere rapidi ma allo stesso tempo precisi. Ovviamente abbiamo effettuato dei meeting per prendere delle decisioni riguardanti la struttura del nostro progetto a livello software per poter implementare le funzionalità in maniera ottimale. Abbiamo lavorato in presenza tutti insieme quando possibile, in alternativa abbiamo effettuato delle video-call.



## 9 - ANALISI RETROSPETTIVA

  

### 9.1 - SPRINT 0

Dopo il meeting retrospettivo effettuato al termine dello Sprint 0 sono emersi aspetti positivi che hanno rafforzato la cooperazione e l'efficienza nel lavoro all'interno del gruppo. Sono stati anche forniti alcuni e preziosi consigli da applicare nell'immediato per rendere il lavoro più gratificante e giusto per tutti i membri.

Un sunto del risultato dello Sprint 0 è visibile nella lavagna strutturata allegata di seguito.

  

![Lavagna analisi retrospettiva](./img/analisi_retrospettiva.png)

### 9.2 - SPRINT 1

Dopo la pubblicazione dell'esito relativo allo Sprint 1, è stato effettuato un meeting retrospettivo nel quale abbiamo discusso di tutti quelli che sono stati gli errori ma anche i punti di forza del nostro operato. Questo ci ha permesso di  rendere palesi le predisposizioni di ogni membro del gruppo al fine di ottimizzare e rendere più efficiente possibili futuri lavori. 

Di seguito viene allegata un'immagine della lavagna strutturata in cui abbiamo schematizzato il risultato del meeting relativo allo Sprint 1.

![Lavagna analisi retrospettiva 1](./img/analisi_retrospettiva1.png)

## CREDITS

**Tommaso Simini - Dario Ungaro - Andrea Patruno - Marco Traetta**

Dipartimento di Informatica, Corso Informatica M-Z.