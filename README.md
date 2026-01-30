# Clone Reddit

A simplified Reddit-like application built with Spring Boot that provides user authentication and post management capabilities.

## What It Does

Clone Reddit is a web application that replicates core Reddit functionality:

- **User Registration**: Allows new users to create accounts with email, password, name, and profession
- **User Authentication**: Implements secure login using HTTP Basic Authentication with BCrypt password encryption
- **Post Management**: Enables users to create posts with titles and contents, associated with their user account
- **Role-Based Access Control**: Supports USER and ADMIN roles for authorization
- **Automatic Timestamp Tracking**: Records post creation times automatically

## How It Works

### Architecture

The application follows a layered architecture pattern with clear separation of concerns:

**Model Layer**
- `User` entity implements Spring Security's `UserDetails` interface for authentication
- `Post` entity represents user-generated content with many-to-one relationship to User
- `Role` enum defines user permission levels (USER, ADMIN)

**Data Access Layer**
- JPA repositories (`userRepo`, `postRepo`) handle database operations
- H2 in-memory database provides lightweight data persistence

**Service Layer**
- `userService` manages user registration and business logic
- `userDetailService` integrates with Spring Security for authentication

**Controller Layer**
- `userController` exposes REST API endpoint for user registration (`/register`)

**Security Layer**
- `SecurityConfig` configures Spring Security with:
  - BCrypt password encoding for secure password storage
  - HTTP Basic authentication for API access
  - Public access to registration endpoint
  - Protected access to all other endpoints
  - DAO-based authentication provider

### Authentication Flow

1. User registers via `/register` endpoint (publicly accessible)
2. Password is encrypted using BCrypt before storage
3. User authenticates using HTTP Basic Auth with email and password
4. Spring Security validates credentials through custom `UserDetailsService`
5. Upon successful authentication, user can access protected resources

### Data Persistence

- Uses JPA/Hibernate for object-relational mapping
- H2 in-memory database stores data during runtime
- Database console accessible for development and debugging
- Automatic schema generation from entity annotations

## Tech Stack

### Core Framework
- **Java 21**: Programming language
- **Spring Boot 3.5.7**: Application framework
- **Maven**: Build and dependency management

### Spring Modules
- **Spring Data JPA**: Data access and ORM
- **Spring Security**: Authentication and authorization
- **Spring Web**: RESTful web services

### Database
- **H2 Database**: In-memory relational database for development
- **Hibernate**: JPA implementation for ORM

### Libraries
- **Lombok**: Reduces boilerplate code with annotations (@Data, @Entity)
- **BCrypt**: Password hashing algorithm

### Development Tools
- **Spring Boot DevTools**: Development utilities
- **H2 Console**: Web-based database interface

## Project Structure

```
clonereddit/
├── src/
│   ├── main/
│   │   ├── java/com/junu/clonereddit/
│   │   │   ├── CloneRedditApplication.java     # Main application entry point
│   │   │   ├── model/                          # Domain entities
│   │   │   │   ├── User.java                   # User entity and UserDetails
│   │   │   │   ├── post.java                   # Post entity
│   │   │   │   ├── Role.java                   # User roles enum
│   │   │   │   ├── userRepo.java               # User repository
│   │   │   │   └── postRepo.java               # Post repository
│   │   │   ├── security/                       # Security configuration
│   │   │   │   └── SecurityConfig.java         # Spring Security setup
│   │   │   └── services/                       # Business logic
│   │   │       ├── userController.java         # REST controller
│   │   │       ├── userService.java            # User business logic
│   │   │       ├── userDetailService.java      # Authentication service
│   │   │       └── userRegistrationRequest.java # Registration DTO
│   │   └── resources/
│   │       └── application.properties           # Application configuration
│   └── test/                                    # Test files
└── pom.xml                                      # Maven configuration
```

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher

## Getting Started

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/clonereddit-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

### Access H2 Database Console

Navigate to `http://localhost:8080/h2-console` with the following credentials:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Register a New User

```http
POST /register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "securePassword123",
  "profession": "Software Developer"
}
```

All other endpoints require HTTP Basic Authentication with registered user credentials.

## Security Features

- Passwords encrypted with BCrypt (strength 10)
- HTTP Basic Authentication for API access
- Role-based access control (USER/ADMIN)
- CSRF protection disabled for REST API
- Account status checks (non-expired, non-locked, enabled)

## Development Notes

- Database is in-memory; data is lost on application restart
- H2 console enabled for development purposes
- All authenticated requests require HTTP Basic Auth headers
- Lombok annotations reduce boilerplate code in entities and DTOs
