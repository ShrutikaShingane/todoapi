# Todo REST API — Pagination and Sorting

A Spring Boot REST API that manages todo items and supports pagination, sorting, and optional title search using Spring Data JPA Specifications.

## Technologies
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Maven
- Bean Validation

## Run the project
1. Open the project in Eclipse or another Java IDE as an existing Maven project.
2. Make sure Java 17 is configured.
3. Run `TodoapiApplication.java`.
4. The API starts at `http://localhost:8080`.

The H2 database is in memory, so records reset when the application restarts.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/todos` | Get todos with pagination and sorting |
| GET | `/api/todos/{id}` | Get one todo |
| POST | `/api/todos` | Create a todo |
| PUT | `/api/todos/{id}` | Update a todo |
| DELETE | `/api/todos/{id}` | Delete a todo |

### Pagination and sorting
Example:
`GET http://localhost:8080/api/todos?page=0&size=5&sortBy=title&direction=asc`

Parameters:
- `page`: zero-based page number (default `0`)
- `size`: number of records per page (default `10`, maximum `100`)
- `sortBy`: `id`, `title`, `description`, `completed`, or `createdAt` (default `id`)
- `direction`: `asc` or `desc` (default `asc`)
- `search`: optional text to search in todo titles

Example:
`GET http://localhost:8080/api/todos?page=0&size=10&sortBy=createdAt&direction=desc&search=study`

Response includes content and page information such as `totalElements`, `totalPages`, `number`, and `size`.

### Create a todo
Send a POST request to `/api/todos` with JSON:
```json
{
  "title": "Study Spring Boot",
  "description": "Practice pagination",
  "completed": false
}
```

### Sample pagination response
```json
{
  "content": [
    {
      "id": 1,
      "title": "Study Spring Boot",
      "description": "Practice pagination",
      "completed": false,
      "createdAt": "2026-12-09T10:00:00"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0,
  "first": true,
  "last": true
}
```

## Test
Run `mvn test` from the project directory, or run `TodoapiApplicationTests.java` from your IDE.
