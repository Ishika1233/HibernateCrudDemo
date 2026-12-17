# Hibernate CRUD Demo Architecture

## Component flow

```mermaid
flowchart LR
    Client[HTTP Client / Swagger UI] -->|REST request| Controller[StudentController]
    Controller -->|Calls CRUD contract| DAO[StudentDao interface]
    DAO -->|Implemented by| Impl[StudentDaoImpl]
    Impl -->|Uses JPA EntityManager| EM[EntityManager]
    EM -->|Hibernate SQL| MySQL[(MySQL StudentDb)]
    MySQL -->|Rows| EM
    EM -->|Student entities| Impl
    Impl -->|Lists or Student| Controller
    Controller -->|JSON or status text| Client

    subgraph Spring Boot Application
        Controller
        DAO
        Impl
        Entity[Student JPA Entity]
        Config[application.properties]
    end

    Config -->|Datasource configuration| EM
    Impl -->|Maps and persists| Entity
    Entity -->|student table| MySQL
```

## Request flow by operation

| HTTP operation | Endpoint | Controller action | DAO operation | Database action |
|---|---|---|---|---|
| POST | `/api/students` | Deserializes the JSON student | `save()` | Inserts a student row |
| GET | `/api/students/{id}` | Reads the URL ID | `findById()` | Selects a student by ID |
| GET | `/api/students` | Lists all students | `findAll()` | Selects all student rows |
| GET | `/api/students/lastName/{lastname}` | Reads the last-name value | `findByLastName()` | Selects matching rows |
| PUT | `/api/students/{id}` | Reads the URL ID | `updateStudentById()` | Updates the student's email |
| DELETE | `/api/students/{id}` | Reads the URL ID | `deleteStudentById()` | Deletes the student row |

## Runtime flow

1. `HibernateCrudDemoApplication` starts Spring Boot and creates the application context.
2. Spring creates `StudentController` and injects `StudentDaoImpl`.
3. JPA reads `application.properties`, connects to MySQL, and supplies `EntityManager`.
4. A REST request reaches `StudentController`.
5. The controller calls the `StudentDao` contract.
6. `StudentDaoImpl` executes JPA operations and parameterized JPQL queries.
7. Hibernate translates JPA operations into SQL for the `student` table.
8. The controller returns a `Student`, a list, or a confirmation text to the client.
