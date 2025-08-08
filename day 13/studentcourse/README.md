# Student Course Management System

A Spring Boot REST API application for managing students, courses, and enrollments with comprehensive exception handling and validation.

## Features

- **Student Management**: Create, read, update, and delete students with email validation
- **Course Management**: Manage courses with title and description
- **Enrollment Management**: Handle student enrollments in courses with date validation
- **Advanced Queries**: Filter enrollments by student, course, and date
- **Validation**: Input validation using Bean Validation
- **Exception Handling**: Global exception handling with meaningful error responses
- **Business Logic**: Prevent deletion of students/courses with active enrollments

## Tech Stack

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Bean Validation**

## Project Structure

```
studentcourse/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── studentcourse/
│   │   │               ├── controller/          # REST Controllers
│   │   │               │   ├── CourseController.java
│   │   │               │   ├── EnrollmentController.java
│   │   │               │   └── StudentController.java
│   │   │               ├── domain/             # Entity classes
│   │   │               │   ├── Course.java
│   │   │               │   ├── Enrollment.java
│   │   │               │   └── Student.java
│   │   │               ├── dto/                # Data Transfer Objects
│   │   │               │   ├── CourseRequestDto.java
│   │   │               │   ├── CourseResponseDto.java
│   │   │               │   ├── EnrollmentRequestDto.java
│   │   │               │   ├── EnrollmentResponseDto.java
│   │   │               │   ├── StudentRequestDto.java
│   │   │               │   └── StudentResponseDto.java
│   │   │               ├── exceptions/         # Custom exceptions
│   │   │               │   ├── DuplicateResourceException.java
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   ├── InvalidRequestException.java
│   │   │               │   └── ResourceNotFoundException.java
│   │   │               ├── mapper/             # Entity-DTO mappers
│   │   │               │   ├── CourseMapper.java
│   │   │               │   ├── EnrollmentMapper.java
│   │   │               │   └── StudentMapper.java
│   │   │               ├── repository/         # JPA repositories
│   │   │               │   ├── CourseRepository.java
│   │   │               │   ├── EnrollmentRepository.java
│   │   │               │   └── StudentRepository.java
│   │   │               ├── service/            # Business logic
│   │   │               │   ├── CourseService.java
│   │   │               │   ├── CourseServiceImpl.java
│   │   │               │   ├── EnrollmentService.java
│   │   │               │   ├── EnrollmentServiceImpl.java
│   │   │               │   ├── StudentService.java
│   │   │               │   └── StudentServiceImpl.java
│   │   │               └── StudentcourseApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── studentcourse/
│                       └── StudentcourseApplicationTests.java
├── target/                  # Compiled classes and build artifacts
├── .gitignore
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## API Endpoints

### Student Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create new student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |
| GET | `/api/students/search/email?email={email}` | Get student by email |
| GET | `/api/students/search/name?name={name}` | Get student by name |
| GET | `/api/students/more-than-three-enrollments` | Get students with 3+ enrollments |

### Course Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/courses` | Get all courses |
| GET | `/api/courses/{id}` | Get course by ID |
| POST | `/api/courses` | Create new course |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |
| GET | `/api/courses/search/title?title={title}` | Get course by title |
| GET | `/api/courses/more-than-three-enrollments` | Get courses with 3+ enrollments |

### Enrollment Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/enrollments` | Get all enrollments |
| GET | `/api/enrollments/{id}` | Get enrollment by ID |
| POST | `/api/enrollments` | Create new enrollment |
| PUT | `/api/enrollments/{id}` | Update enrollment |
| DELETE | `/api/enrollments/{id}` | Delete enrollment |
| GET | `/api/enrollments/student/{studentId}` | Get enrollments by student |
| GET | `/api/enrollments/course/{courseId}` | Get enrollments by course |
| GET | `/api/enrollments/same-date?date={date}` | Get enrollments by date |
| GET | `/api/enrollments/count/course/{courseId}` | Count enrollments for course |

## Data Models

### Student Request DTO
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com"
}
```

### Course Request DTO
```json
{
  "title": "Spring Boot Development",
  "description": "Learn Spring Boot framework"
}
```

### Enrollment Request DTO
```json
{
  "enrollmentDate": "2024-01-15",
  "studentId": 1,
  "courseId": 1
}
```

## Setup Instructions

### Prerequisites
- Java 17 or higher
- PostgreSQL database
- Maven 3.6+

### Database Setup
1. Install PostgreSQL
2. Create a database named `studentcourse`
3. Update `application.properties` with your database credentials

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd studentcourse
   ```

2. **Configure database**
   ```properties
   # src/main/resources/application.properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/studentcourse
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080`
   - API endpoints: `http://localhost:8080/api`

## Configuration

### Application Properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/studentcourse
spring.datasource.username=postgres
spring.datasource.password=your_password

# Server
server.port=8080

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false
```

## Exception Handling

The application uses custom exceptions:

- **ResourceNotFoundException**: When requested resource is not found (404)
- **DuplicateResourceException**: For duplicate resource creation (409)
- **InvalidRequestException**: For invalid request parameters (400)
- **MethodArgumentNotValidException**: For validation errors (400)

## Validation Rules

### Student Validation
- **Name**: Required, not blank
- **Email**: Required, valid email format

### Course Validation
- **Title**: Required, not blank, max 100 characters
- **Description**: Required, not blank, max 500 characters

### Enrollment Validation
- **Enrollment Date**: Required, not null
- **Student ID**: Required, positive number
- **Course ID**: Required, positive number
- **Date Range**: Must be after 2000-01-01 and not in future

## Business Rules

- Cannot delete student with active enrollments
- Cannot delete course with active enrollments
- Cannot enroll same student in same course twice
- Enrollment date must be valid (after 2000, not future)
- Email addresses must be unique per student
- Course titles must be unique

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