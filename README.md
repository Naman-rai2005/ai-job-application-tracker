# 🤖 AI-Assisted Job Application Tracker

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-API%20Key-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-JPA-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8%2B-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![JUnit 5](https://img.shields.io/badge/JUnit%205-Testing-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Google Gemini](https://img.shields.io/badge/Google%20Gemini-AI-4285F4?style=for-the-badge&logo=google&logoColor=white)
![Railway](https://img.shields.io/badge/Railway-Deployment-000000?style=for-the-badge&logo=railway&logoColor=white)

A **Spring Boot REST API** for managing job applications, companies, recruiter contacts, and interview rounds, with **Google Gemini-powered job matching** based on a saved candidate profile.

The project demonstrates practical backend engineering with **REST APIs, layered architecture, DTOs, JPA/Hibernate, MySQL, validation, API-key security, testing, Swagger/OpenAPI, external AI integration, and Railway deployment**.

**Repository:**  
https://github.com/Naman-rai2005/ai-job-application-tracker

---

## 📌 Overview

AI-Assisted Job Application Tracker goes beyond basic CRUD by combining a relational backend with an external AI service.

For a saved application, the backend sends the **job description and candidate profile** to Google Gemini and receives a structured analysis containing:

- 🎯 Match score
- ✅ Matching skills
- ⚠️ Missing skills

The response is validated and persisted with the related application.

> **AI scope:** This project consumes a pre-trained Gemini model through its API. It does not involve model training, fine-tuning, RAG, or machine-learning model development.

---

## ✨ Features

- 💼 **Job Application Management** — Complete CRUD with status, role, description, source, date, company, and AI analysis
- 🏢 **Company Management** — Manage employers and their relationships
- 👤 **Recruiter Contacts** — Store and filter recruiter/contact information
- 🎯 **Interview Tracking** — Track interview and assessment rounds
- 🤖 **AI Job Matching** — Compare job descriptions against a candidate profile using Google Gemini
- 📊 **Match Analysis** — Generate match score, matching skills, and missing skills
- 🔎 **Pagination & Filtering** — Filter applications by status, company, and role
- 🔗 **Entity Relationships** — Company → Applications / Contacts → Interview Rounds
- 🗂️ **DTO-Based API Contracts** — Separate API models from persistence entities
- ✅ **Bean Validation** — Structured validation for incoming requests
- ⚠️ **Global Exception Handling** — Centralized and consistent error responses
- 🔐 **API-Key Security** — Protect POST, PUT, and DELETE operations
- 💤 **Lazy JPA Relationships** — Avoid unnecessary relationship loading
- 📖 **Swagger/OpenAPI** — Interactive API documentation and testing
- 🧪 **JUnit 5 & Mockito** — Unit and controller-level testing
- 🌐 **WebClient Integration** — External Gemini API communication
- 🚀 **Railway Ready** — Environment-based configuration for deployment

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java 21** | Programming language |
| **Spring Boot 3.5.4** | Backend framework |
| **Spring Web** | REST API development |
| **Spring Security** | API-key authentication |
| **Spring Data JPA** | Persistence abstraction |
| **Hibernate** | ORM |
| **MySQL** | Relational database |
| **WebClient** | Gemini API communication |
| **Jakarta Bean Validation** | Request validation |
| **Springdoc OpenAPI** | Swagger documentation |
| **Jackson** | JSON processing |
| **JUnit 5** | Automated testing |
| **Mockito** | Mocking dependencies |
| **Google Gemini API** | AI-powered job analysis |
| **Maven** | Build and dependency management |
| **Git / GitHub** | Version control |
| **Railway** | Deployment |

---

## 🏗️ Architecture

The project follows a **layered architecture** that separates HTTP handling, business logic, persistence, security, and external AI communication.

![System Architecture](docs/architecture-diagram.png)

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| **Security Filter** | Validates API keys for protected write operations |
| **Controller** | Handles HTTP requests and API responses |
| **Service** | Implements business logic and coordinates operations |
| **Repository** | Performs database operations using Spring Data JPA |
| **Entity** | Represents persistent domain objects |
| **DTO** | Defines request and response contracts |
| **AI Client** | Communicates with the Google Gemini API |
| **Config** | Provides security, WebClient, and OpenAPI configuration |
| **Exception** | Centralizes application error handling |

---

## 🗂️ Domain Model

The application is centered around four primary entities:

### 💼 Application
Stores job role, description, status, applied date, source, company relationship, and AI analysis results.

### 🏢 Company
Stores employer information and acts as the parent entity for applications and contacts.

### 👤 Contact
Stores recruiter or hiring contact information associated with a company.

### 🎯 InterviewRound
Stores interview or assessment stages and their relationship with applications.

### 🔗 Relationships

```text
                         ┌──────────────┐
                         │   Company    │
                         └──────┬───────┘
                                │
                    ┌───────────┴───────────┐
                    ▼                       ▼
             ┌─────────────┐         ┌─────────────┐
             │ Applications│         │   Contacts  │
             └──────┬──────┘         └─────────────┘
                    │
                    ▼
             ┌─────────────────┐
             │ InterviewRounds │
             └─────────────────┘
```

---

## 📁 Project Structure

```text
AI-Job-Application-Tracker/
│
├── .env.example
├── .gitignore
├── LICENSE
├── README.md
├── mvnw
├── mvnw.cmd
├── pom.xml
├── railway.toml
│
├── docs/
│   ├── architecture-diagram.png
│   ├── swagger-ui.png
│   ├── ai-analysis.png
│   └── database.png
│
├── .mvn/
│   └── wrapper/
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/namanrai/jobtracker/
    │   │       ├── ai/
    │   │       │   └── GeminiClient.java
    │   │       ├── config/
    │   │       ├── controller/
    │   │       ├── dto/
    │   │       ├── entity/
    │   │       ├── exception/
    │   │       ├── repository/
    │   │       └── service/
    │   │
    │   └── resources/
    │       └── application.properties
    │
    └── test/
        └── java/
            └── com/namanrai/jobtracker/
```

---

## 🔌 REST API

### 💼 Applications

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/applications` | Get paginated applications |
| `GET` | `/applications?status=APPLIED` | Filter by application status |
| `GET` | `/applications?company=Google` | Filter by company |
| `GET` | `/applications?role=Backend` | Filter by job role |
| `GET` | `/applications/{id}` | Get application by ID |
| `POST` | `/applications` | Create application |
| `PUT` | `/applications/{id}` | Update application |
| `DELETE` | `/applications/{id}` | Delete application |
| `POST` | `/applications/{id}/analyze` | Run Gemini AI analysis |

### 🏢 Companies

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/companies` | Get companies |
| `GET` | `/companies/{id}` | Get company by ID |
| `POST` | `/companies` | Create company |
| `PUT` | `/companies/{id}` | Update company |
| `DELETE` | `/companies/{id}` | Delete company |

### 👤 Contacts

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/contacts` | Get contacts |
| `GET` | `/contacts?companyId={id}` | Filter by company |
| `GET` | `/contacts/{id}` | Get contact by ID |
| `POST` | `/contacts` | Create contact |
| `PUT` | `/contacts/{id}` | Update contact |
| `DELETE` | `/contacts/{id}` | Delete contact |

### 🎯 Interview Rounds

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/interview-rounds` | Get interview rounds |
| `GET` | `/interview-rounds?applicationId={id}` | Filter by application |
| `GET` | `/interview-rounds/{id}` | Get interview round |
| `POST` | `/interview-rounds` | Create interview round |
| `PUT` | `/interview-rounds/{id}` | Update interview round |
| `DELETE` | `/interview-rounds/{id}` | Delete interview round |

### ❤️ Health

```http
GET /actuator/health
```

Example response:

```json
{
  "status": "UP"
}
```

---

## 🤖 AI Integration

The AI functionality is exposed through:

```http
POST /applications/{id}/analyze
```

### AI Processing Flow

```text
Saved Application
       │
       ├── Job Description
       │
       └── Candidate Profile
                │
                ▼
          GeminiClient
                │
                │ WebClient
                ▼
        Google Gemini API
                │
                ▼
          Structured JSON
                │
                ▼
       Jackson Deserialization
                │
                ▼
          Response Validation
                │
                ▼
       Save Analysis to DB
                │
                ▼
            API Response
```

### Example AI Response

```json
{
  "matchScore": 95,
  "matchingSkills": [
    "Java",
    "Spring Boot",
    "REST APIs",
    "MySQL",
    "JPA/Hibernate",
    "Git"
  ],
  "missingSkills": []
}
```

The backend requests a predictable JSON structure from Gemini, maps it to a Java DTO using Jackson, validates the result, and persists the analysis.

### 📸 AI Analysis

![AI Job Analysis](docs/ai-analysis.png)

---

## 🔐 Security

The API uses **stateless API-key authentication** for write operations.

### Public

- `GET` endpoints
- Swagger/OpenAPI documentation
- Health endpoint

### Protected

- `POST`
- `PUT`
- `DELETE`

Example:

```http
X-API-KEY: <your-private-api-key>
```

The API key is supplied through an environment variable and is never committed to source control.

> **Security:** Never commit API keys, database passwords, `.env` files, or private candidate information to GitHub.

---

## ⚙️ Configuration

The application uses environment variables for database credentials, API keys, AI configuration, and deployment settings.

```text
DB_URL=jdbc:mysql://<mysql-host>:3306/jobtracker
DB_USERNAME=<mysql-username>
DB_PASSWORD=<mysql-password>

API_KEY=<private-api-key>

GEMINI_API_KEY=<google-gemini-api-key>
GEMINI_MODEL=gemini-3.1-flash-lite

CANDIDATE_PROFILE=<candidate-profile-text>

PORT=<railway-provided-port>
```

The repository includes:

```text
.env.example
```

as a safe configuration reference.

> Never commit real secrets or private candidate information.

---

## 🚀 Getting Started

### 📋 Prerequisites

- Java 21
- MySQL
- Git
- IntelliJ IDEA or another Java IDE

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/Naman-rai2005/ai-job-application-tracker.git
cd ai-job-application-tracker
```

### 2️⃣ Create the Database

```sql
CREATE DATABASE jobtracker;
```

### 3️⃣ Configure Environment Variables

Set the required variables from the **Configuration** section.

### 4️⃣ Build the Project

**Windows PowerShell**

```powershell
mvnw.cmd clean package
```

**Linux/macOS**

```bash
./mvnw clean package
```

### 5️⃣ Run the Application

**Windows PowerShell**

```powershell
mvnw.cmd spring-boot:run
```

**Linux/macOS**

```bash
./mvnw spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

---

## 📖 Swagger / OpenAPI

Once the application is running, open:

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger UI provides an interactive interface for:

- 🔎 Exploring API endpoints
- 📦 Inspecting request and response DTOs
- 🔐 Authorizing API-key protected requests
- 🧪 Testing REST operations
- 🤖 Running Gemini analysis
- 📊 Inspecting HTTP status codes

### 📸 Swagger UI

![Swagger UI](docs/swagger-ui.png)

---

## 🧪 Testing

Run the complete test suite with:

**Windows PowerShell**

```powershell
mvnw.cmd test
```

**Linux/macOS**

```bash
./mvnw test
```

The project includes service-level and controller-level tests covering:

- Application service behaviour
- Application controller behaviour
- Validation
- Not-found handling
- Security behaviour
- AI analysis logic

### 🤖 AI Testing Strategy

The live Gemini API is **not called during unit tests**.

`GeminiClient` is mocked using Mockito so tests remain:

- ⚡ Fast
- 🎯 Deterministic
- 🌐 Independent of network availability
- 💰 Free from unnecessary Gemini API usage

---

## 📸 Project Screenshots

### 🤖 AI Job Analysis

![AI Job Analysis](docs/ai-analysis.png)

### 🗄️ Database

![Database Structure](docs/database.png)

---

## 🚂 Railway Deployment

The project is prepared for **Railway source-code/Railpack deployment**.

### Deployment Flow

```text
GitHub
   │
   ▼
Railway
   │
   ├── Spring Boot Application
   │
   └── MySQL
        │
        ▼
   Persistent Data
```

### Deployment Steps

1. Push the project to GitHub.
2. Create a Railway project.
3. Deploy the GitHub repository.
4. Add/configure MySQL.
5. Add the required environment variables.
6. Deploy the application.
7. Generate a public Railway domain.
8. Verify `/actuator/health`.
9. Open Swagger using the public domain.

### Required Variables

```text
DB_URL
DB_USERNAME
DB_PASSWORD
API_KEY
GEMINI_API_KEY
GEMINI_MODEL
CANDIDATE_PROFILE
PORT
```

The application supports Railway's dynamic port through:

```properties
server.port=${PORT:8080}
```

### ❤️ Health Check

```http
GET /actuator/health
```

Expected:

```json
{
  "status": "UP"
}
```

> **Deployment URL:** Will be added after the final Railway deployment is completed.

---

## 🧠 Key Engineering Decisions

### DTOs Instead of Exposing Entities

Keeps the public API contract separate from the persistence model and avoids exposing unnecessary database relationships.

### Layered Architecture

Separates controllers, services, repositories, and supporting components to improve maintainability and testability.

### Lazy Relationships

Prevents related collections from being loaded unnecessarily when only the primary entity is required.

### WebClient for Gemini

Uses Spring's WebClient for clean communication with the external Gemini REST API.

### Structured AI Response

Requests predictable JSON from Gemini so the result can be mapped to a Java DTO, validated, and persisted.

### Environment-Based Secrets

Keeps database credentials, API keys, and candidate information outside the source code.

### Mocked AI Client

Prevents real Gemini calls during tests, avoiding network dependency, latency, and unnecessary API quota usage.

---

## ⚠️ External AI Reliability

Because Gemini is an external service, production systems should account for:

- Rate limits
- Quota exhaustion
- Timeouts
- Network failures
- HTTP 5xx responses
- Temporary model unavailability
- Invalid AI responses

A future resilience layer could include:

```text
Gemini API
    │
    ▼
 Timeout
    │
    ▼
Retry / Backoff
    │
    ▼
Circuit Breaker
    │
    ▼
Graceful Failure
    │
    ▼
Logging / Monitoring
```

The current project intentionally keeps this layer lightweight while demonstrating the core AI integration workflow.

---

## 🎤 Interview Talking Points

### ☕ Spring Boot

- Dependency injection
- Controller / Service / Repository responsibilities
- Configuration management
- Request lifecycle

### 🔌 REST APIs

- HTTP methods and status codes
- Request/response lifecycle
- REST endpoint design
- Pagination and filtering

### 🗄️ JPA / Hibernate

- Entity relationships
- Lazy loading
- ORM
- Persistence context
- Repository abstraction

### 🔐 Security

- Security filter flow
- API-key authentication
- Stateless authentication
- Environment-based secrets

### 🤖 Gemini Integration

- WebClient
- External REST API communication
- Prompt design
- Structured JSON responses
- Jackson deserialization
- Response validation
- External API failure handling

### 🧪 Testing

- Unit testing
- Controller testing
- Mockito
- Mocking external services
- Deterministic tests

---

## 🔮 Future Improvements

- 🔐 JWT authentication and role-based authorization
- 📄 Resume upload and parsing
- 🤖 AI resume analysis and improvement
- 🎯 AI interview preparation
- 💼 Job recommendations
- 📊 Application analytics dashboard
- 🔎 Advanced search and sorting
- 📧 Email notifications
- 🧪 Testcontainers integration tests
- 🛡️ API rate limiting
- 🔄 Gemini retry and timeout policies
- 🚦 Resilience4j circuit breaker
- 📈 Production monitoring and observability

---

## 🛣️ Project Status

| Area | Status |
|---|---|
| Spring Boot REST API | ✅ Complete |
| MySQL persistence | ✅ Complete |
| JPA/Hibernate relationships | ✅ Complete |
| DTO-based API | ✅ Complete |
| Bean Validation | ✅ Complete |
| Global exception handling | ✅ Complete |
| API-key authentication | ✅ Complete |
| Pagination & filtering | ✅ Complete |
| Swagger/OpenAPI | ✅ Complete |
| JUnit + Mockito | ✅ Complete |
| Gemini API integration | ✅ Complete |
| Environment configuration | ✅ Complete |
| GitHub repository | ✅ Complete |
| Architecture diagram | ✅ Complete |
| Swagger screenshot | 🔄 In progress |
| AI analysis screenshot | 🔄 In progress |
| Database screenshot | 🔄 In progress |
| Railway deployment | 🔄 In progress |
| Production observability | 🔮 Future |

---

## 🤝 Contributing

Contributions and improvements are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Make your changes.
4. Add or update tests.
5. Commit your changes.
6. Open a Pull Request.

---

## 📄 License

This project is licensed under the **MIT License**.

---

## 👨‍💻 Author

**Naman Rai**

Computer Science & Engineering  
Sant Longowal Institute of Engineering & Technology (SLIET), Punjab, India

**Backend Development**

`Java` · `Spring Boot` · `REST APIs` · `MySQL` · `JPA/Hibernate`

GitHub:  
https://github.com/Naman-rai2005

---

## ⭐ Support

If you found this project useful, consider giving the repository a ⭐ on GitHub.
