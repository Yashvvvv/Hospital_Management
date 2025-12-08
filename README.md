# 🏥 Hospital Management System

[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=flat-square&logo=postgresql)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)](LICENSE)

A comprehensive RESTful API-based Hospital Management System built with Spring Boot. This project provides secure user authentication (JWT), patient and doctor management, appointment scheduling, insurance handling, department organization, and analytics capabilities.

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [API Documentation](#-api-documentation)
- [Project Structure](#-project-structure)
- [Configuration](#-configuration)
- [Testing](#-testing)
- [Contributing](#-contributing)
- [License](#-license)

---

## ✨ Features

- 🔐 **JWT Authentication** — Secure token-based authentication and role-based authorization
- 👥 **Patient Management** — Registration, profiles, and medical history tracking
- 👨‍⚕️ **Doctor Management** — Onboarding and doctor profile management
- 📅 **Appointment System** — Create, view, and manage appointments
- 🏦 **Insurance Management** — Patient insurance information handling
- 🏢 **Department Organization** — Group doctors by departments
- 📊 **Analytics** — Blood group statistics and reporting

---

## 🛠 Tech Stack

| Technology | Description |
|------------|-------------|
| **Java 21** | Programming language |
| **Spring Boot 3.5.4** | Application framework |
| **Spring Security** | Authentication & authorization |
| **Spring Data JPA** | Data persistence |
| **PostgreSQL** | Production database |
| **H2 Database** | Testing database |
| **JWT (jjwt)** | Token-based authentication |
| **ModelMapper** | Object mapping |
| **Lombok** | Boilerplate reduction |
| **Maven** | Build tool |
| **Docker** | Containerization |

---

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** or higher
- **Maven 3.8+** (or use the included Maven wrapper)
- **PostgreSQL 15+** (or use Docker)
- **Docker & Docker Compose** (optional, for containerized deployment)

---

## 🚀 Getting Started

### Option 1: Local Development

1. **Clone the repository**
   ```bash
   git clone https://github.com/Yashvvvv/Hospital_Management.git
   cd Hospital_Management
   ```

2. **Set up PostgreSQL**
   
   Create a database named `hospitalDB`:
   ```sql
   CREATE DATABASE hospitalDB;
   ```

3. **Configure environment variables** (optional)
   ```bash
   # Windows PowerShell
   $env:DB_URL="jdbc:postgresql://localhost:5432/hospitalDB"
   $env:DB_USERNAME="postgres"
   $env:DB_PASSWORD="your_password"
   $env:JWT_SECRET_KEY="your-super-secret-key-min-256-bits"
   ```

4. **Build the project**
   ```bash
   ./mvnw clean package
   ```

5. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

   The API will be available at: `http://localhost:8080/api/v1`

### Option 2: Docker Compose (Recommended)

1. **Clone the repository**
   ```bash
   git clone https://github.com/Yashvvvv/Hospital_Management.git
   cd Hospital_Management
   ```

2. **Start all services**
   ```bash
   docker-compose up -d
   ```

   This starts both PostgreSQL and the application. The API will be available at: `http://localhost:8080/api/v1`

3. **Stop services**
   ```bash
   docker-compose down
   ```

---

## 📖 API Documentation

### Base URL
```
http://localhost:8080/api/v1
```

### Authentication

All protected endpoints require a JWT token in the Authorization header:
```
Authorization: Bearer <your_jwt_token>
```

### Endpoints Overview

#### 🔑 Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/auth/signup` | Register a new user |
| `POST` | `/auth/login` | Login and receive JWT token |

#### 👤 Patient
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/patients/profile` | Get patient profile |
| `POST` | `/patients/appointments` | Create an appointment |

#### 👨‍⚕️ Doctor
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/doctors/appointments` | Get doctor's appointments |

#### 🔧 Admin
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/admin/patients` | Get all patients |
| `POST` | `/admin/onBoardNewDoctor` | Onboard a new doctor |

> 📝 For complete API documentation, explore the controller classes in `src/main/java/com/itproject/HospitalManagement/controller/`

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/itproject/HospitalManagement/
│   │   ├── config/        # Application configuration
│   │   ├── controller/    # REST API controllers
│   │   ├── dto/           # Data Transfer Objects
│   │   ├── entity/        # JPA entities
│   │   ├── error/         # Exception handlers
│   │   ├── repository/    # Data repositories
│   │   ├── security/      # Security configuration
│   │   ├── service/       # Business logic
│   │   └── type/          # Enums and types
│   └── resources/
│       ├── application.properties
│       └── data.sql       # Sample data
└── test/                  # Unit & integration tests
```

---

## ⚙️ Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `DB_URL` | PostgreSQL JDBC URL | `jdbc:postgresql://localhost:5432/hospitalDB` |
| `DB_USERNAME` | Database username | `postgres` |
| `DB_PASSWORD` | Database password | `admin` |
| `JWT_SECRET_KEY` | JWT signing key (min 256 bits) | *development key* |

> ⚠️ **Security Warning**: Always set a strong `JWT_SECRET_KEY` in production!

### Application Properties

Key configurations in `application.properties`:
- **Context Path**: `/api/v1`
- **Server Port**: `8080`
- **SQL Logging**: Enabled by default

---

## 🧪 Testing

Run the test suite:
```bash
./mvnw test
```

Tests use H2 in-memory database with the `test` profile.

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Guidelines
- Write unit tests for new features
- Run `./mvnw test` before submitting
- Keep API changes backward compatible
- Document breaking changes

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 📞 Contact

**Yashvvvv** — [@Yashvvvv](https://github.com/Yashvvvv)

Project Link: [https://github.com/Yashvvvv/Hospital_Management](https://github.com/Yashvvvv/Hospital_Management)

---

<p align="center">
  Made with ❤️ using Spring Boot
</p>
