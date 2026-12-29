# Blog App

Blog website of articles to train me !

## Prerequies

Java version : 17+
Angular: install node.js and npm i @angular/cli

## build

Angular : go to the folder /front and type npm i then npm run build.
Java : go to the folder /back and type ./mvnw clean install.

## Development server

To start a local development server from the front folder, run:

```bash
npm run start
```
from the back folder :

```bash
linux: ./mvnw spring-boot:run
windows: .\mvnw spring-boot:run
```

Once the server is running, open your browser and navigate to `http://localhost:4200/`. The application will automatically reload whenever you modify any of the source files.
The backend will be reached by typing `http://localhost:8080/blog/api/article/article5-slug` in a browser to get the article number 5.

## H2 console

To see the database go to `http://localhost:8080/h2-console`
Password : password
User : sa
url : jdbc:h2:mem:blog-app

## ADMIN

ajouter les variables d'environnement ADMIN_LOGIN et ADMIN_PASSWORD.

## JWT

ajouter la variable d'environnement JWT_SECRET.