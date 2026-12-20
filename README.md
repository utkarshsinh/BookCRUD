# BookCRUD

A Spring Boot REST API for creating, reading, updating and deleting books. Spring Data JPA stores the books in an in-memory H2 database. `GET /book/` returns them in ascending title order.

## Run locally

Use JDK 17 or 21 and the included Maven wrapper. The first build downloads Maven and the project dependencies. From the repository root, run the tests, package the application and start it on loopback.

```sh
./mvnw package
java -jar target/Book-0.0.1-SNAPSHOT.jar --server.address=127.0.0.1 --server.port=8765 --spring.sql.init.mode=never
```

The last option skips [the sample rows](src/main/resources/data.sql) so the demo starts with an empty database. Stopping the application clears all in-memory data.

## Try the title sort

In a second terminal, add **Zinc** first and **Amber** second. Keep the trailing slash in `/book/`.

```sh
curl -fsS -H 'Content-Type: application/json' -d '{"title":"Zinc","author":"Author A"}' http://127.0.0.1:8765/book/
curl -fsS -H 'Content-Type: application/json' -d '{"title":"Amber","author":"Author B"}' http://127.0.0.1:8765/book/
curl -fsS http://127.0.0.1:8765/book/
```

The final request returns HTTP 200 with **Amber** first, even though it has the higher ID.

```json
[
  {"id":2,"title":"Amber","author":"Author B"},
  {"id":1,"title":"Zinc","author":"Author A"}
]
```

Run `./mvnw -Dtest=BookListTests test` to repeat the [ordering check](src/test/java/com/javatechie/book/BookListTests.java) with MockMvc and H2. The test runs without a separate server.
