# User API

> A RESTful microservice for user management and authentication in the TalentOS ecosystem

## Overview

**User API** is a Spring Boot-based microservice that handles all user-related operations within the TalentOS platform. It provides a robust, scalable solution for user authentication, profile management, role-based access control, and hierarchical organizational structures (manager-employee relationships).

This service is a critical component of the TalentOS architecture, enabling secure user data management while integrating seamlessly with other microservices through shared domain DTOs and enumerations.

## Key Features

- **User Authentication & Credentials**: Secure password hashing with Argon2 and pepper-based encryption
- **Role-Based Access Control**: Support for multiple user roles with granular authorization
- **User Management**: Create, retrieve, update, and delete user profiles
- **Advanced Search & Filtering**: Search users by name, role, domain options, and other attributes with pagination support
- **Hierarchical Organization**: Support for manager-employee relationships to model organizational structures
- **Data Mapping**: Automatic DTO mapping using MapStruct for clean API contracts
- **Input Validation**: Comprehensive validation using Jakarta Bean Validation
- **API Documentation**: Interactive Swagger UI (OpenAPI 3.0) for API exploration
- **Multi-Environment Configuration**: Separate profiles for dev, test, and production

## Technology Stack

| Component             | Technology              | Version |
| --------------------- | ----------------------- | ------- |
| **Framework**         | Spring Boot             | 3.5.7   |
| **Language**          | Java                    | 25      |
| **Database**          | MySQL                   | Latest  |
| **ORM**               | Hibernate JPA           | 3.5.7   |
| **Security**          | Spring Security Crypto  | 6.5.5   |
| **Mapping**           | MapStruct               | 1.6.3   |
| **Validation**        | Jakarta Bean Validation | 3.5.7   |
| **Encryption**        | Bouncy Castle           | 1.82    |
| **API Documentation** | SpringDoc OpenAPI       | 2.8.13  |
| **Build Tool**        | Maven                   | 4.0.0   |

## Project Structure

```
src/
├── main/
│   ├── java/com/certimetergroup/talentos/userapi/
│   │   ├── UserApiApplication.java          # Spring Boot entry point
│   │   ├── config/                          # Configuration classes
│   │   │   ├── password/                    # Password security configuration
│   │   │   └── swagger/                     # Swagger/OpenAPI configuration
│   │   ├── controller/                      # REST endpoints
│   │   │   ├── UserController.java          # User CRUD operations
│   │   │   └── ExceptionController.java     # Global exception handling
│   │   ├── service/                         # Business logic layer
│   │   │   └── UserService.java             # User operations
│   │   ├── repository/                      # Data access layer
│   │   │   ├── UserRepository.java          # JPA repository
│   │   │   └── specification/               # JPA Specifications for complex queries
│   │   ├── mapper/                          # DTO mapping
│   │   │   ├── UserMapper.java              # User entity ↔ DTO mapping
│   │   │   └── UserDomainOptionMapper.java  # Domain option mapping
│   │   ├── model/                           # Entity models
│   │   │   ├── User.java                    # User entity
│   │   │   └── UserDomainOption.java        # User domain options
│   │   └── utility/                         # Utility classes
│   │       └── CredentialUtil.java          # Credential utilities
│   └── resources/                           # Configuration properties
│       ├── application.properties           # Default properties
│       ├── application-dev.properties       # Development profile
│       ├── application-prod.properties      # Production profile
│       └── application-test.properties      # Test profile
```

## Getting Started

### Prerequisites

- **Java 25** or higher
- **Maven 3.6+**
- **MySQL 8.0+** (configured separately)
- Environment variables configured (see Configuration section)

### Installation

1. **Clone the repository**

   ```bash
   git clone https://git.certimetergroup.com/lutech-certimeter-academy/stage/academy_falconegiuseppe_easycv/user-api.git
   cd user-api
   ```

2. **Set up environment variables**

   ```bash
   export SPRING_PROFILES_ACTIVE=dev          # or prod/test
   export PORT=8080
   export PASSWORD_PEPPER=your-pepper-key
   export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/userdb
   export SPRING_DATASOURCE_USERNAME=root
   export SPRING_DATASOURCE_PASSWORD=password
   ```

3. **Build the project**

   ```bash
   ./mvnw clean package
   ```

4. **Run the application**

   ```bash
   ./mvnw spring-boot:run
   ```

   Or run the built JAR:

   ```bash
   java -jar target/user-api-0.0.1-SNAPSHOT.jar
   ```

The service will start on the configured `PORT` (default: 8080).

## API Usage

### Base URL

```
http://localhost:8080/api/users
```

### Authentication

The API exposes user credentials validation through the `CredentialUtil` class, which verifies username/password combinations against stored, hashed credentials.

### Example Endpoints

**Get All Users (with pagination & filtering)**

```bash
GET /api/users?page=1&pageSize=10&searchString=john&queryRole=EMPLOYEE
```

**Get User by ID**

```bash
GET /api/users/{userId}
```

**Get Users by Specific Criteria**

```bash
GET /api/users?domainOptionIds=1,2,3&matchUsername=john.doe
```

### API Documentation

Interactive API documentation is available at:

- **Swagger UI**: `http://localhost:8080/api/user-api/docs/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api/user-api/docs`

## Configuration

### Environment Profiles

**Development** (`application-dev.properties`):

- Enhanced logging
- Hibernate SQL logging enabled
- Local MySQL database

**Production** (`application-prod.properties`):

- Minimal logging
- Optimized connection pooling
- Remote database configuration

**Test** (`application-test.properties`):

- Test-specific database settings

### Key Configuration Properties

```properties
# Application
spring.application.name=user-api
server.port=${PORT}
spring.profiles.active=${SPRING_PROFILES_ACTIVE}

# Database
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

# Security
security.password.pepper=${PASSWORD_PEPPER}

# Swagger/API Documentation
springdoc.swagger-ui.enabled=true
springdoc.api-docs.path=/api/user-api/docs
```

## Data Model

### User Entity

- **id**: Auto-generated primary key
- **username**: Unique, required (max 64 chars)
- **passwordHash**: Secure hash, required (max 128 chars)
- **firstName**: Required user first name
- **lastName**: Required user last name
- **email**: Optional, validated email format
- **role**: UserRoleEnum (ADMIN, MANAGER, EMPLOYEE, etc.)
- **refreshToken**: Optional token for session management
- **manager**: Optional reference to manager (implements hierarchical structure)
- **employees**: Set of user's managed employees
- **userDomainOptions**: Set of associated domain options

## Security Features

- **Password Hashing**: Argon2 with pepper-based encryption
- **JWT Token Support**: Refresh token generation and validation
- **Input Validation**: Comprehensive Jakarta Validation annotations
- **SQL Injection Prevention**: Parameterized queries via JPA
- **Email Validation**: RFC-compliant email validation

## Project Statistics

- **Language**: Java 25
- **Framework**: Spring Boot 3.5.7
- **Build System**: Maven
- **Database**: MySQL with Hibernate ORM
- **API Documentation**: OpenAPI 3.0 / Swagger UI

## Dependencies Management

All dependencies are managed through Maven's `pom.xml`. Key external dependencies include:

- **Spring Boot Starters**: Web, Data JPA, Validation, Test
- **Spring Security**: Cryptographic operations
- **Bouncy Castle**: Enhanced encryption capabilities
- **MapStruct**: Code generation for mapping
- **Lombok**: Boilerplate reduction (getters, setters, builders)
- **MySQL Connector**: Database driver

To update dependencies:

```bash
./mvnw dependency:update-snapshots
./mvnw versions:display-dependency-updates
```

## Development Guidelines

### Code Structure

- **Controllers**: Handle HTTP requests and delegate to services
- **Services**: Implement business logic and data processing
- **Repositories**: Manage database access and queries
- **DTOs**: Transfer data between layers without exposing entities
- **Mappers**: Convert between entities and DTOs using MapStruct

### Best Practices

- Use DTOs for API contracts to protect entity internals
- Implement pagination for large result sets
- Validate inputs at the controller level
- Use specifications for complex JPA queries
- Keep business logic in services, not controllers

## Contributing

When contributing to this project:

1. Follow the existing code structure and naming conventions
2. Validate inputs comprehensively
3. Document complex business logic
4. Update this README if adding new features or changing configuration

## License

MIT License. See [LICENSE](LICENSE) for details.

---

**Developed by Giuseppe Falcone**
