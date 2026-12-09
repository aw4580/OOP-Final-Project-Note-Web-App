# Working Name: Note Web App

## Team Members:

- Anthony Wang (aw4580)
- Jonathan Zhai (jz6363)

## Tech Stack:

- Java
- Javalin
- HTML + CSS

## Run locally

With JDK 17 or newer and Maven installed, run this from the project folder:

```sh
mvn compile exec:java
```

Open <http://127.0.0.1:8080>. The form submits parameters to the Javalin server, which writes to DB and then loads the Note from DB.

## Class diagram

![Note Web App class diagram](diagrams/ClassDiagram.png)

## Use case diagram

![Note Web App use case diagram](diagrams/UseCaseDiagram.png)
