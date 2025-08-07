# Issue Tracker ORM

A Spring Boot REST API application for managing projects, users, and bugs with comprehensive exception handling and validation.

## Features

- **Project Management**: Create, read, update, and delete projects
- **User Management**: Manage users with roles and assignments
- **Bug Tracking**: Complete bug lifecycle with status transitions
- **Advanced Queries**: Filter bugs by status, project, assigned user
- **Validation**: Input validation using Bean Validation
- **Exception Handling**: Global exception handling with meaningful error responses
- **State Management**: Business logic validation for bug status transitions

## Tech Stack

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Bean Validation**

## Project Structure

```
issueTrackerOrm/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── issueTrackerOrm/
│   │   │               ├── controller/          # REST Controllers
│   │   │               │   ├── BugController.java
│   │   │               │   ├── ProjectController.java
│   │   │               │   └── UserController.java
│   │   │               ├── domain/             # Entity classes
│   │   │               │   ├── Bug.java
│   │   │               │   ├── Project.java
│   │   │               │   └── User.java
│   │   │               ├── dto/                # Data Transfer Objects
│   │   │               │   ├── BugRequestDto.java
│   │   │               │   ├── BugResponseDto.java
│   │   │               │   ├── ProjectRequestDto.java
│   │   │               │   ├── ProjectResponseDto.java
│   │   │               │   ├── UserRequestDto.java
│   │   │               │   └── UserResponseDto.java
│   │   │               ├── exception/          # Custom exceptions
│   │   │               │   ├── BugStateException.java
│   │   │               │   ├── DuplicateResourceException.java
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   ├── InvalidRequestException.java
│   │   │               │   └── ResourceNotFoundException.java
│   │   │               ├── mapper/             # Entity-DTO mappers
│   │   │               │   ├── BugMapper.java
│   │   │               │   ├── ProjectMapper.java
│   │   │               │   └── UserMapper.java
│   │   │               ├── repository/         # JPA repositories
│   │   │               │   ├── BugRepository.java
│   │   │               │   ├── ProjectRepository.java
│   │   │               │   └── UserRepository.java
│   │   │               ├── service/            # Business logic
│   │   │               │   ├── BugService.java
│   │   │               │   ├── ProjectService.java
│   │   │               │   ├── ProjectServiceImpl.java
│   │   │               │   ├── UserService.java
│   │   │               │   └── UserServiceImpl.java
│   │   │               └── IssueTrackerOrmApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── issueTrackerOrm/
│                       └── IssueTrackerOrmApplicationTests.java
├── target/                  # Compiled classes and build artifacts
├── .gitignore
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## API Endpoints

### Project Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/projects/all` | Get all projects |
| GET | `/api/projects/find/id/{id}` | Get project by ID |
| GET | `/api/projects/find/name/{name}` | Get project by name |
| POST | `/api/projects/create` | Create new project |
| PUT | `/api/projects/update/{id}` | Update project |
| DELETE | `/api/projects/delete/{id}` | Delete project |
| GET | `/api/projects/bugcount/{id}` | Get bug count for project |
| GET | `/api/projects/all/names` | Get all project names |

### User Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/users/all` | Get all users |
| GET | `/users/user/id/{id}` | Get user by ID |
| GET | `/users/user/username/{username}` | Get user by username |
| POST | `/users/create` | Create new user |
| PUT | `/users/update/{id}` | Update user |
| DELETE | `/users/delete/{id}` | Delete user |

### Bug Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/bugs` | Get all bugs |
| GET | `/api/bugs/{id}` | Get bug by ID |
| POST | `/api/bugs/create` | Create new bug |
| PUT | `/api/bugs/update/{id}` | Update bug |
| DELETE | `/api/bugs/delete/{id}` | Delete bug |

### Bug Filtering

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/bugs/status/{status}` | Get bugs by status |
| GET | `/api/bugs/project/{projectId}` | Get bugs by project |
| GET | `/api/bugs/assigned-to/{userId}` | Get bugs by assigned user |
| GET | `/api/bugs/unresolved/user/{userId}` | Get unresolved bugs by user |
| GET | `/api/bugs/count/project/{projectId}` | Count bugs in project |

## Data Models

### Project Request DTO
```json
{
  "name": "E-Commerce Platform"
}
```

### User Request DTO
```json
{
  "name": "John Doe",
  "role": "DEVELOPER"
}
```

### Bug Request DTO
```json
{
  "title": "Login page not loading",
  "description": "The login page shows a blank screen",
  "status": "OPEN",
  "priority": "HIGH",
  "projectId": 1
}
```

## Setup Instructions

### Prerequisites
- Java 17 or higher
- PostgreSQL database
- Maven 3.6+

### Database Setup
1. Install PostgreSQL
2. Create a database named `postgres`
3. Update `application.properties` with your database credentials

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd issueTrackerOrm
   ```

2. **Configure database**
   ```properties
   # src/main/resources/application.properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8096`
   - API endpoints: `http://localhost:8096/api`

## Configuration

### Application Properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=your_password

# Server
server.port=8096

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false
```

## Exception Handling

The application uses custom exceptions:

- **ResourceNotFoundException**: When requested resource is not found (404)
- **DuplicateResourceException**: For duplicate resource creation (409)
- **BugStateException**: For invalid bug state transitions (400)
- **InvalidRequestException**: For invalid request parameters (400)
- **MethodArgumentNotValidException**: For validation errors (400)

## Bug State Transitions

- **OPEN** → **RESOLVED** → **CLOSED**
- Cannot transition directly from OPEN to CLOSED
- Cannot change status from CLOSED to any other status

## Validation

Input validation using Bean Validation annotations:
- `@NotBlank`: For required string fields
- `@NotNull`: For required fields
- `@Size`: For string length constraints
- `@Min/@Max`: For numeric constraints
- `@Valid`: For request body validation

## Testing

Run tests using Maven:
```bash
mvn test
```

## Development

### Adding New Features
1. Create entity in `domain` package
2. Add repository interface in `repository` package
3. Create DTOs in `dto` package
4. Implement mapper in `mapper` package
5. Add service logic in `service` package
6. Create controller in `controller` package

### Code Style
- Follow Spring Boot conventions
- Use DTOs for API communication
- Implement proper exception handling
- Add validation annotations
- Use meaningful variable names

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## Author
- Lokeshwaran M

## License

This project is licensed under the MIT License.