# Caffè Letterario

Applicazione web gestionale sviluppata per un progetto universitario in Java EE (Servlet, JSP e JSTL) con database relazionale MySQL e deploy su Apache Tomcat.

Il sistema gestisce sia l'area pubblica del locale (consultazione menu, catalogo libri, recensioni e prenotazione tavoli) sia l'area amministrazione protetta da login a ruoli tramite `HttpSession` (gestione catalogo, prestiti, categorie, piatti, prenotazioni e utenti).

## Stack e architettura

- **Architettura:** MVC con separazione tra Servlet (`controller`), classi di dominio (`model`), accesso ai dati con pattern DAO (`dao`) e viste JSP/JSTL (`web`).
- **Tecnologie:** Java (JDK 11/17), Java EE (`javax.servlet`, JSP, JSTL 1.2), JDBC, MySQL 8, Apache Tomcat 9, Docker (per il database locale).

## Struttura del repository

```text
src/java/com/davide/
  connection/   Gestione connessione JDBC (DBConnection)
  controller/   Servlet HTTP per area clienti e amministrazione
  dao/          Classi DAO per query parametrizzate su MySQL
  model/        Entità del dominio (Libro, Autore, Prestito, Prenotazione, Cibo, Utente, Ruolo)
web/            Pagine JSP, componenti condivisi (navbar/footer) e risorse statiche
build.xml       Configurazione build Ant
```

## Avvio in locale

### 1. Requisiti

- JDK 11 o 17
- Apache Tomcat 9.0.x (compatibile con `javax.servlet`)
- MySQL 8 (anche tramite Docker)
- Librerie in `web/WEB-INF/lib`: `mysql-connector-j` (8.0.x) e `jstl-1.2`

### 2. Database MySQL con Docker

```bash
docker run --name mysql-caffe \
  -e MYSQL_ROOT_PASSWORD=<root-password> \
  -e MYSQL_DATABASE=caffe_letterario \
  -e MYSQL_USER=caffe_user \
  -e MYSQL_PASSWORD=<db-password> \
  -p 3306:3306 -d mysql:8.0
```

### 3. Configurazione credenziali

`DBConnection` legge i parametri di connessione dalle variabili d'ambiente dell'istanza Tomcat:

- `DB_URL` (opzionale, default: `jdbc:mysql://localhost:3306/caffe_letterario?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
- `DB_USER` (opzionale, default: `caffe_user`)
- `DB_PASSWORD` (obbligatoria)

### 4. Deploy

Importare il progetto in IntelliJ IDEA (con Smart Tomcat) o Eclipse, configurare le variabili d'ambiente nella run configuration di Tomcat 9 e avviare il server.
