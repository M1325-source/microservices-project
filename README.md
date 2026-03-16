# 🎓 E-Learning Microservices Platform

A production-style **E-Learning backend** built using **Java Spring Boot Microservices** architecture. The system is divided into independent services communicating via an API Gateway with service discovery through Eureka.

---

## 🏗️ Architecture Overview
```
Client Request
      │
      ▼
 API Gateway (Port 8080)
      │
      ├──► Auth Service       (JWT login/register)
      ├──► Student Service    (student profiles)
      ├──► Course Service     (course management)
      └──► Enrollment Service (student enrollments)
           
 Discovery Server (Eureka) — all services register here
```

---

## 🔧 Services

| Service | Port | Responsibility |
|---|---|---|
| `discovery-server` | 8761 | Eureka service registry |
| `api-gateway` | 8080 | Routes requests to services |
| `auth-service` | 8081 | JWT authentication & authorization |
| `student-service` | 8082 | Student CRUD operations |
| `course-service` | 8083 | Course CRUD operations |
| `enrollment-service` | 8084 | Enroll students in courses |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.x |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Security | Spring Security + JWT |
| Database | MySQL / H2 |
| Build Tool | Maven |

---

## 🚀 Setup & Run

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL (or H2 for dev)

### Step 1 — Start Discovery Server first
```bash
cd discovery-server
mvn spring-boot:run
```
Open Eureka Dashboard: **http://localhost:8761**

### Step 2 — Start all other services (in any order)
```bash
cd auth-service && mvn spring-boot:run
cd student-service && mvn spring-boot:run
cd course-service && mvn spring-boot:run
cd enrollment-service && mvn spring-boot:run
```

### Step 3 — Start API Gateway last
```bash
cd api-gateway
mvn spring-boot:run
```

All requests go through: **http://localhost:8080**

---

## 📡 API Endpoints

### Auth Service
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login, returns JWT token |

### Student Service
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Course Service
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/courses` | Get all courses |
| POST | `/api/courses` | Create course |
| GET | `/api/courses/{id}` | Get course by ID |

### Enrollment Service
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/enrollments` | Enroll student in course |
| GET | `/api/enrollments/student/{id}` | Get enrollments by student |

---

## 🔐 Authentication Flow

1. Register via `/api/auth/register`
2. Login via `/api/auth/login` → get JWT token
3. Add token to all requests:
```
Authorization: Bearer <your-jwt-token>
```

---

## 📁 Project Structure
```
microservices-project/
├── discovery-server/     ← Eureka registry
├── api-gateway/          ← Route all requests
├── auth-service/         ← JWT auth
├── student-service/      ← Student management
├── course-service/       ← Course management
└── enrollment-service/   ← Enrollment management
```

---

## 👨‍💻 Author

Built to demonstrate **microservices architecture** with Spring Boot, service discovery, and API gateway patterns.
