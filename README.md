# Rubrica

Rubrica è un'applicazione gestionale per la rubrica telefonica sviluppata in **Java 21**, caratterizzata da una moderna interfaccia grafica in **Swing** e un sistema di gestione multi-utente sicuro che garantisce l'isolamento dei dati.

## 🚀 Caratteristiche Principali

- **Autenticazione Multi-utente**: Ogni utente può accedere alla propria rubrica personale. I dati sono isolati a livello di database tramite il pattern *Scoped Repository*.
- **Gestione Contatti (CRUD)**: Creazione, lettura, aggiornamento ed eliminazione completa di contatti (persone).
- **Interfaccia Grafica (GUI)**: Interfaccia intuitiva realizzata con Java Swing, che include schermate di login e dialogi di editing.
- **Persistenza Dati**: Integrazione con database **MySQL** per un salvataggio sicuro e strutturato delle informazioni.
- **Architettura Pulita**: Implementazione del pattern *Repository* per il disaccoppiamento tra logica di business e persistenza.
- **Gestione tramite Maven**: Utilizzo di Maven per la gestione delle dipendenze e del ciclo di vita del progetto.

---

## 🛠️ Setup per Sviluppatori

Se desideri contribuire al progetto o modificare il codice sorgente:

### Prerequisiti
- **Java JDK 21** o versioni successive.
- **Apache Maven**.
- Un server **MySQL** in esecuzione.

### Installazione
1. Clona il repository:
   ```bash
   git clone <url-del-repository>
   cd Rubrica
   ```
2. Configura le credenziali del tuo database locale creando il file `credenziali_database.properties` partendo dal file `credenziali_database.properties.example`. Quest'ultimo contiene i parametri necessari con valori di esempio che dovrai sostituire con i tuoi dati reali.
3. Importa lo schema del database presente in `src/main/resources/schema_database.sql` utilizzando un client MySQL (es. MySQL Workbench o riga di comando).
4. Compila e avvia il progetto:
   ```bash
   mvn clean install
   # Per Windows PowerShell:
   mvn exec:java "-Dexec.mainClass=it.rubrica.Main"
   ```

---

## 📦 Setup per Utente Finale (Release)

Se hai scaricato il pacchetto di distribuzione (es. file `.zip` dalle *Releases* di GitHub):

### Prerequisiti
- **Java JDK 21** installato sul computer.
- Un server **MySQL** attivo.

### Installazione e Configurazione
1. **Estrai** il contenuto del pacchetto scaricato in una cartella di tua scelta.
2. **Configura il Database**:
   - Apri un client MySQL (come MySQL Workbench o la riga di comando).
   - Esegui lo script SQL incluso nel pacchetto (`schema_database.sql`) per creare automaticamente il database e le tabelle necessarie.
3. **Configura la Connessione**:
   - Cerca il file `credenziali_database.properties` all'interno della cartella estratta.
   - Apri il file con un editor di testo (es. Blocco Note) e sostituisci i valori di esempio con le tue credenziali MySQL.
   - Salva e chiudi il file.

### Avvio dell'Applicazione
- **Windows**: È sufficiente fare doppio click sul file `Rubrica.jar`.
- **Altre piattaforme**: Apri un terminale/prompt dei comandi nella cartella del programma ed esegui:
  ```bash
  java -jar Rubrica.jar
  ```

---

## 📄 Licenza

Questo progetto è rilasciato sotto la licenza **MIT**.

## 🎨 Note sui Crediti

Le icone utilizzate nell'interfaccia grafica sono recuperate da [Google Fonts Icons](https://fonts.google.com/icons), che sono distribuite sotto licenza **Apache License**.
