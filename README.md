# Campus Board Backend

API Spring Boot per catalogo, accesso e iscrizioni. Servono Java 17, Maven e MySQL.

Su un database di prova, importare `database/schema.sql`, poi `database/seed.sql`. Il primo script ricrea lo schema `campusquestdb`. Per un database già esistente senza la colonna matricola usare `database/migrazione_matricole.sql`.

Il backend usa MySQL locale con TLS sulla porta 3306. Per modificarla impostare `CAMPUSQUEST_DB_PORT`. Si possono impostare anche `CAMPUSQUEST_DB_USER` e `CAMPUSQUEST_DB_PASSWORD`. Per l’accesso amministratore impostare `CAMPUSQUEST_ADMIN_KEY` prima dell’avvio.

Avviare con `mvn spring-boot:run`. Eseguire i test con `mvn test`. Per provare l’accesso studente usare Anna Rossi con matricola 100001 oppure Luca Bianchi con matricola 100002.

## Materiale di consegna

La relazione, il video e i link sono in [relazione_esame](relazione_esame). Per ricreare il database di prova puoi importare direttamente [il dump SQL](relazione_esame/Campus_Board_Dump.sql) in MySQL Workbench.
