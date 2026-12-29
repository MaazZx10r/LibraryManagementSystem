# Library Management System

A Spring Boot REST API for managing books, members, and borrowing records. Built as a backend practice project with MySQL and Spring Data JPA.

## Features

- Book management — add, view, update, and delete books.
- Member management — register members, view member details, and delete members.
- Login — generate a JWT after successful authentication, with BCrypt password hashing.
- Borrowing — issue an available book to a member and mark it unavailable.
- Returns — record the return date and make the book available again.
- Validation and HTTP status responses for common errors, such as missing books or an already borrowed book.

## Tech stack

- Java 17
- Spring Boot, Spring Web, Spring Security
- Spring Data JPA and Hibernate
- MySQL
- JJWT
- Lombok and Maven
- Postman for API testing

## Project structure

```text
src/main/java/com/example/LibraryManagementSystem/
├── Controller/   # REST endpoints
├── Service/      # Application logic
├── Repository/   # Database access
├── Model/        # JPA entities
├── Config/       # Application configuration
└── Filters/      # Request filter
src/main/resources/
└── application.properties
```

## Getting started

### Prerequisites

- JDK 17
- A running MySQL server
- Maven, or the included Maven Wrapper
- Postman or another HTTP client for testing

### Run locally

1. Clone the repository and open the project directory containing `pom.xml`.
2. Create a local MySQL database.
3. Configure the datasource URL, username, and password in your local application settings. The application also expects `jwt.secret` to be configured privately. Keep local credentials and keys out of version control.
4. Start the application from the project directory.

   Windows PowerShell

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   macOS or Linux

   ```bash
   ./mvnw spring-boot:run
   ```

5. Open `http://localhost:8080` as the base URL for the API requests below. Adjust the port if your local configuration differs.

## API endpoints

| Method | Path | Purpose |
|---|---|---|
| GET | `/Books` | List books |
| GET | `/getBook/{id}` | Get a book by ID |
| POST | `/Upload` | Add a book |
| PUT | `/update/{id}` | Update a book |
| DELETE | `/delete/{id}` | Delete a book |
| POST | `/register` | Register a member |
| POST | `/login` | Log in |
| GET | `/members` | List members |
| GET | `/member/{id}` | Get a member by ID |
| DELETE | `/deleteMember/{id}` | Delete a member |
| POST | `/Borrow?bookId=5&membersId=2` | Borrow a book |
| POST | `/returnbook?bookId=10` | Return a borrowed book |

Paths are case-sensitive. Use IDs that exist in your local database. For `/returnbook`, the current `bookId` parameter refers to the **borrow record ID**.

## Example requests

### Add a book

`POST /Upload` with a JSON body

```json
{
  "book": "It Ends With Us",
  "author": "Colleen Hoover"
}
```

### Register a member

`POST /register` with a JSON body

```json
{
  "username": "demo_reader",
  "email": "reader@example.com",
  "password": "ExamplePass123!"
}
```

### Borrow and return

1. Add a book and register a member. Note their generated IDs.
2. Send `POST /Borrow?bookId=5&membersId=2` with no body, replacing the example IDs.
3. Check the borrow record and the book's availability.
4. Send `POST /returnbook?bookId=10` with no body, using the borrow record's ID.
5. Check the return date and availability again.

An available book becomes unavailable when borrowed and available again when returned. A repeated borrow or return should be rejected when the corresponding record is already in that state.

## Data model

- `Library` stores the book title, author, and availability.
- `Members` stores member details.
- `BorrowRecord` links a member to a book and stores the borrow and return dates. The return date is empty until the book is returned.

## Future improvements

- Build a frontend for browsing books and managing borrow/return requests.
- Add automated tests for borrowing and returning.
- Handle simultaneous requests for the same book with database locking.
- Add pagination and a member borrowing-history view.

## Project status

Backend practice project. The frontend is planned.
