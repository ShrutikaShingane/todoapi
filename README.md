# Todo REST API

## Project Description
Todo REST API is a Spring Boot application that allows users to create, view, update, and delete Todo tasks. It also provides an endpoint to mark a task as completed.

## Technologies Used
- Java
- Spring Boot
- Spring Web
- Jakarta Validation
- Maven
- REST API

## Features
- Create a new Todo
- Get all Todos
- Get a Todo by ID
- Update an existing Todo
- Delete a Todo
- Mark a Todo as completed
- Validate Todo input
- Handle validation errors
- Return appropriate HTTP status codes

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/todos` | Create a Todo |
| GET | `/api/todos` | Get all Todos |
| GET | `/api/todos/{id}` | Get a Todo by ID |
| PUT | `/api/todos/{id}` | Update a Todo |
| DELETE | `/api/todos/{id}` | Delete a Todo |
| PATCH | `/api/todos/{id}/complete` | Mark a Todo as completed |

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Make sure Java and Maven are configured.
4. Run `TodoapiApplication.java` as a Java Application.
5. The application runs at `http://localhost:8080`.

## Example JSON Request

```json
{
  "title": "Learn Spring Boot",
  "description": "Complete Todo REST API"
}
```

## Example Response

```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Complete Todo REST API",
  "completed": false
}
```

## Data Storage
This project currently stores Todo tasks in memory. Data is reset when the application restarts.

## Author
Shrutika Shingane
