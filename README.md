## Prerequies

Java version : 17+
Angular version: 22+

## build

Angular : go to the folder /front and type npm i then npm build.
Java : go to the folder /back and type ./mvnw clean install.

## Development server

To start a local development server from the front folder, run:

```bash
npm start
```
from the back folder :

```bash
./mvnw spring-boot:run
```

Once the server is running, open your browser and navigate to `http://localhost:4200/`. The application will automatically reload whenever you modify any of the source files.
The backend will be reached by typing `http://localhost:8080/api/article/1` in a browser to get the article number 1.

##H2 console

To see the database go to `http://localhost:8080/h2-console`
Password : password
User : sa
url : jdbc:h2:mem:blog-app