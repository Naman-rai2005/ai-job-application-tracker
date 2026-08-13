# AI-Assisted Job Application Tracker | Spring Boot REST API

A placement-focused backend project that tracks job applications and uses **Google Gemini** to compare a saved candidate profile against each job description and return a practical match score, matching skills and missing skills.

## Why this project?

Instead of another CRUD-only management system, this project combines a realistic relational backend with an external AI API. It demonstrates **Spring Boot, REST, JPA/Hibernate, MySQL, DTOs, validation, exception handling, API-key security, pagination/filtering, Swagger/OpenAPI, JUnit/Mockito and AI API integration**.

## Tech Stack

- Java 21
- Spring Boot 3.5.4
- Spring Web + WebClient
- Spring Data JPA / Hibernate
- MySQL
- Spring Security (API-key authentication for write endpoints)
- Bean Validation
- Swagger / OpenAPI
- JUnit 5 + Mockito
- Google Gemini API
- Maven / Railway Railpack

## Architecture

Controller → Service → Repository → MySQL

AI flow:

`POST /applications/{id}/analyze` → ApplicationService → GeminiClient (WebClient) → Gemini JSON → saved match score/skills → response

## Main entities

- **Application** — role, job description, status, applied date, source, AI match result
- **Company** — employer information
- **InterviewRound** — interview/OA stages and outcomes
- **Contact** — recruiter/hiring contact linked to a company

Relationships include Company → Applications/Contacts and Application → InterviewRounds.

## API highlights

### Applications

- `GET /applications` — paginated list
- `GET /applications?status=APPLIED`
- `GET /applications?company=Google`
- `GET /applications?role=Backend`
- `GET /applications/{id}`
- `POST /applications`
- `PUT /applications/{id}`
- `DELETE /applications/{id}`
- `POST /applications/{id}/analyze` — Gemini AI analysis

### Companies

CRUD: `/companies`

### Contacts

CRUD: `/contacts`, plus `?companyId=` filtering

### Interview rounds

CRUD: `/interview-rounds`, plus `?applicationId=` filtering

### Health

`GET /actuator/health` → `{"status":"UP"}` (custom lightweight health endpoint used by Railway)

## AI analysis

The application sends the stored job description plus `CANDIDATE_PROFILE` to Gemini. The model is instructed to return strict JSON:

```json
{
  "matchScore": 84,
  "matchingSkills": ["Java", "Spring Boot", "MySQL"],
  "missingSkills": ["Kafka", "AWS"]
}
```

The result is saved on the application record so the analysis does not need to be manually copied into the database.

This is **AI API integration, not model training or machine learning model development**.

## Security

GET endpoints, Swagger and health checks are public. POST, PUT and DELETE endpoints require:

```http
X-API-KEY: <your-private-api-key>
```

Never commit the actual API key, Gemini key, database password or candidate profile secrets.

## Environment variables

```text
DB_URL=jdbc:mysql://<mysql-host>:3306/jobtracker
DB_USERNAME=<mysql-username>
DB_PASSWORD=<mysql-password>
API_KEY=<private-api-key>
GEMINI_API_KEY=<google-gemini-api-key>
GEMINI_MODEL=gemini-3.1-flash-lite
CANDIDATE_PROFILE=<resume/skills profile text>
PORT=<railway-provided-port>
```

For local development, create `application-local.properties` or set the variables in your IDE/terminal. Do not commit secrets.

## Run locally

Prerequisites: Java 21, MySQL and Git.

1. Create a MySQL database named `jobtracker`.
2. Set the environment variables above.
3. Run:

```bash
./mvnw clean package
./mvnw spring-boot:run
```

On Windows:

```powershell
mvnw.cmd clean package
mvnw.cmd spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Railway deployment

The repository is prepared for Railway's source-code/Railpack workflow. No Dockerfile is required.

1. Push the repository to GitHub.
2. Create a Railway project from the repository.
3. Add a MySQL service.
4. Set the required variables on the application service.
5. Deploy and generate a public Railway domain.
6. Open `/swagger-ui.html` on the public domain.

Railway uses the provided `PORT` automatically through:

```properties
server.port=${PORT:8080}
```

The healthcheck is `/actuator/health`, implemented as a lightweight public endpoint so Railway can verify the service is alive.

## Testing

Run:

```bash
./mvnw test
```

The test suite demonstrates service-level Mockito tests and controller-level testing. The live Gemini API is never called from unit tests; `GeminiClient` is mocked so tests stay fast, deterministic and free of API usage.

## Interview talking points

- Why DTOs instead of exposing JPA entities directly?
- Why service and repository layers?
- Why `LAZY` relationships?
- How does API-key authentication work?
- Why is the Gemini key stored as an environment variable?
- How does `WebClient` call an external REST API?
- Why request strict JSON from the AI?
- How would you handle Gemini timeouts/rate limits in production?
- How do pagination and filtering reduce database work?
- How would you mock the AI client in tests?

## License

MIT
