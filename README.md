# TalentOS User API

A RESTful microservice for user management and authentication, built as part of the TalentOS project. This Spring Boot application provides comprehensive user operations including CRUD functionality, authentication, and role-based access control.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Database Setup](#database-setup)
- [Project Structure](#project-structure)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

- **User Management**: Complete CRUD operations for user accounts
- **Authentication**: Secure login and token-based authentication with refresh tokens
- **Password Security**: Argon2id password hashing with configurable pepper
- **Role-Based Access**: Support for multiple user roles (SUPERADMIN, ADMIN, MANAGER, EMPLOYEE)
- **Advanced Search**: Filter users by role, domain options, username, and search strings
- **Pagination**: Efficient data retrieval with customizable page size
- **Password Reset**: Secure password reset functionality
- **API Documentation**: Integrated Swagger/OpenAPI documentation
- **Data Validation**: Request validation using Jakarta Bean Validation
- **Exception Handling**: Centralized exception handling with meaningful error responses

## 🛠 Technology Stack

- **Java 25**
- **Spring Boot 3.5.7**
  - Spring Data JPA
  - Spring Web
  - Spring Validation
  - Spring Security Crypto
- **MySQL** - Database
- **Hibernate** - ORM
- **MapStruct 1.6.3** - Object mapping
- **Lombok 1.18.42** - Boilerplate code reduction
- **Argon2** (BouncyCastle) - Password hashing
- **SpringDoc OpenAPI 2.8.13** - API documentation
- **Maven** - Build tool

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK) 25** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git**

## 🚀 Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/GiuseppeFalcone/talentos-user-api.git
   cd talentos-user-api
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install
   ```
   
   Or on Windows:
   ```bash
   mvnw.cmd clean install
   ```

## ⚙️ Configuration

### Environment Variables

Create a `.env` file in the `src/main/resources` directory based on the `.env.example` template:

```bash
# Spring Profile (dev, test, prod)
SPRING_PROFILES_ACTIVE=dev

# Server Port
PORT=8080

# Database URLs for different environments
SQL_DB_URL_DEV=jdbc:mysql://localhost:3306/talentos_dev
SQL_DB_URL_TEST=jdbc:mysql://localhost:3306/talentos_test
SQL_DB_URL_PROD=jdbc:mysql://localhost:3306/talentos_prod

# Database Credentials
SQL_DB_USER=your_username
SQL_DB_PSW=your_password

# Password Security
PASSWORD_PEPPER=your_random_secret_string
```

### Application Profiles

The application supports multiple profiles:
- **dev**: Development environment
- **test**: Testing environment
- **prod**: Production environment

Profile-specific configurations are available in:
- `src/main/resources/application-dev.properties`
- `src/main/resources/application-test.properties`
- `src/main/resources/application-prod.properties`

## ▶️ Running the Application

### Using Maven

```bash
./mvnw spring-boot:run
```

Or on Windows:
```bash
mvnw.cmd spring-boot:run
```

### Using Java

```bash
java -jar target/user-api-0.0.1-SNAPSHOT.jar
```

The application will start on the configured port (default: 8080).

## 📚 API Documentation

### Swagger UI

Once the application is running, access the interactive API documentation at:

```
http://localhost:8080/api/user-api/docs/swagger-ui.html
```

### OpenAPI Specification

The raw OpenAPI specification is available at:

```
http://localhost:8080/api/user-api/docs
```

### Postman Collection

A Postman collection with pre-configured requests and tests is included in the repository:
- **File**: `user-api-postman-collection.json`
- Import this file into Postman to quickly test all endpoints

### Main Endpoints

#### User Operations
- `GET /api/users` - Get paginated list of users with optional filters
- `GET /api/users/{userId}` - Get user details by ID
- `POST /api/users` - Create a new user
- `PUT /api/users/{userId}` - Replace user data
- `PATCH /api/users/{userId}` - Update specific user fields
- `DELETE /api/users/{userId}` - Delete a user

#### Authentication
- `POST /api/users/auth/login` - User login
- `GET /api/users/auth/{userId}/refresh` - Refresh user session
- `PATCH /api/users/auth/reset` - Reset password

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE talentos_dev CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Import Sample Data

A sample database dump is provided in `dump-easy-cv-dev-userapi-202512181127.sql`:

```bash
mysql -u your_username -p talentos_dev < dump-easy-cv-dev-userapi-202512181127.sql
```

### Database Schema

The main `user` table includes:
- `id` - Primary key
- `username` - Unique username
- `password_hash` - Argon2id hashed password
- `first_name` - User's first name
- `last_name` - User's last name
- `email` - User's email address
- `role` - User role (SUPERADMIN, ADMIN, MANAGER, EMPLOYEE)
- `refresh_token` - JWT refresh token

## 📁 Project Structure

```
talentos-user-api/
├── src/
│   ├── main/
│   │   ├── java/com/certimetergroup/talentos/userapi/
│   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── password/    # Password security config
│   │   │   │   └── swagger/     # Swagger/OpenAPI config
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── mapper/          # MapStruct mappers
│   │   │   ├── model/           # JPA entities
│   │   │   ├── repository/      # Data repositories
│   │   │   │   └── specification/ # JPA specifications
│   │   │   ├── service/         # Business logic
│   │   │   ├── utility/         # Utility classes
│   │   │   └── UserApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       ├── application-test.properties
│   │       ├── application-prod.properties
│   │       └── .env.example
│   └── test/                    # Test classes
├── pom.xml                      # Maven configuration
├── user-api-postman-collection.json
├── dump-easy-cv-dev-userapi-202512181127.sql
└── README.md
```

## 🧪 Testing

### Run Tests

```bash
./mvnw test
```

Or on Windows:
```bash
mvnw.cmd test
```

### Using Postman Collection

Import the included `user-api-postman-collection.json` into Postman, which includes:
- Pre-configured requests for all endpoints
- JSON Schema validation scripts
- Test assertions

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Development Guidelines

- Follow Java coding conventions
- Write meaningful commit messages
- Include tests for new features
- Update documentation as needed
- Ensure all tests pass before submitting PR

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Giuseppe Falcone**

## 🙏 Acknowledgments

- Part of the TalentOS project by Certimeter Group
- Built with Spring Boot and modern Java ecosystem tools
