# Hospital Management System

A comprehensive RESTful API-based Hospital Management System built with Spring Boot, featuring patient management, doctor onboarding, appointment scheduling, and JWT-based authentication.

## 🚀 Features

- **Authentication & Authorization**: JWT-based secure authentication with role-based access control
- **Patient Management**: Register patients, manage profiles, view medical history
- **Doctor Management**: Onboard doctors, manage specializations and departments
- **Appointment Scheduling**: Create and manage patient-doctor appointments
- **Insurance Management**: Handle patient insurance information
- **Department Management**: Organize doctors by departments
- **Blood Group Analytics**: Track and analyze patient blood group distributions

## 🛠️ Technology Stack

- **Backend Framework**: Spring Boot 3.5.4
- **Language**: Java 21
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security + JWT (JSON Web Tokens)
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (Boilerplate code reduction)
  - ModelMapper (Object mapping)
  - Mockito (Unit testing)

## 📋 Prerequisites

- Java 21 or higher
- PostgreSQL 12 or higher
- Maven 3.6+
- Git

## 🔧 Installation & Setup

### 1. Clone the repository
```bash
git clone <repository-url>
cd Hospital_Management
```

### 2. Configure PostgreSQL Database
Create a database named `hospitalDB`:
```sql
CREATE DATABASE hospitalDB;
```

### 3. Update Database Configuration
Create an `application-local.properties` file or set environment variables:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hospitalDB
spring.datasource.username=your_username
spring.datasource.password=your_password
jwt.secret.key=your_secret_key_here
```

### 4. Build the Project
```bash
mvnw clean install
```

### 5. Run the Application
```bash
mvnw spring-boot:run
```

The application will start on `http://localhost:8080/api/v1`

## 📚 API Endpoints

### Authentication
- `POST /api/v1/auth/signup` - Register a new user
- `POST /api/v1/auth/login` - Login and receive JWT token

### Patient Endpoints
- `GET /api/v1/patients/profile` - Get patient profile
- `POST /api/v1/patients/appointments` - Create new appointment

### Admin Endpoints
- `GET /api/v1/admin/patients` - Get all patients (paginated)
- `POST /api/v1/admin/onBoardNewDoctor` - Onboard a new doctor

### Doctor Endpoints
- `GET /api/v1/doctors/appointments` - Get all appointments for a doctor

## 🗄️ Database Schema

### Main Entities
- **User**: Application users with authentication credentials
- **Patient**: Patient information including personal details and medical records
- **Doctor**: Doctor profiles with specializations
- **Appointment**: Scheduled patient-doctor appointments
- **Department**: Hospital departments
- **Insurance**: Patient insurance details

## 🔐 Security

The application uses JWT-based authentication:
1. User registers/logs in via `/auth/signup` or `/auth/login`
2. Server returns a JWT token
3. Client includes token in Authorization header: `Bearer <token>`
4. Protected endpoints validate the token

## 🧪 Testing

Run tests with:
```bash
mvnw test
```

## 📦 Project Structure

```
src/
├── main/
│   ├── java/com/itproject/HospitalManagement/
│   │   ├── config/          # Application configuration
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── error/           # Exception handling
│   │   ├── repository/      # Data access layer
│   │   ├── security/        # Security configurations
│   │   ├── service/         # Business logic
│   │   └── type/            # Enums and types
│   └── resources/
│       ├── application.properties
│       └── data.sql         # Sample data
└── test/                    # Unit and integration tests
```

## 🚧 Future Enhancements

- [ ] Add Swagger/OpenAPI documentation
- [ ] Implement email notifications
- [ ] Add prescription management
- [ ] Implement medical records storage
- [ ] Add billing and payment processing
- [ ] Create admin dashboard
- [ ] Add doctor availability management
- [ ] Implement appointment reminders

## 👨‍💻 Author

[Your Name]

## 📄 License

This project is licensed under the MIT License.

