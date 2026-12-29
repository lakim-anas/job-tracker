# Job Application Tracker API

A back-end REST API for tracking job and internship applications, built with Java and Spring Boot. I built it step by step to learn back-end development, and I use it to track my own internship search.

**Status:** Complete (version 1.0)

## Tech Stack
- Java 17
- Spring Boot 4
- Spring Data JPA / Hibernate
- H2 in-memory database
- Jakarta Bean Validation
- JUnit 5 and MockMvc (testing)
- Maven
- Git and GitHub

## Features
- Full CRUD: create, read, update, and delete job applications
- Correct HTTP status codes (200, 201, 204, 400, 404)
- Input validation: missing required fields return 400 Bad Request
- 6 automated tests covering every endpoint, including error cases

## API Endpoints

| Method | Endpoint | What it does | Success code |
| --- | --- | --- | --- |
| GET | `/applications` | Get all applications | 200 |
| GET | `/applications/{id}` | Get one application | 200 (404 if not found) |
| POST | `/applications` | Add a new application | 201 (400 if data is missing) |
| PUT | `/applications/{id}` | Update an application | 200 (404 if not found) |
| DELETE | `/applications/{id}` | Delete an application | 204 (404 if not found) |

## Example Request
Add a new application:
```bash
curl -X POST http://localhost:8080/applications \
  -H "Content-Type: application/json" \
  -d '{"company": "CGI", "role": "Software Developer Intern", "status": "Applied", "dateApplied": "2026-12-20"}'
```

Example response (201 Created):
```json
{
  "id": 3,
  "company": "CGI",
  "role": "Software Developer Intern",
  "status": "Applied",
  "dateApplied": "2026-12-20"
}
```

## Data Model
Each job application has:
- `id`: created automatically
- `company`: required
- `role`: required
- `status`: required (for example: Applied, Interview, Rejected)
- `dateApplied`: required, format `YYYY-MM-DD`

## How to Run
1. Clone the repo: `git clone https://github.com/lakim-anas/job-tracker.git`
2. Go into the folder: `cd job-tracker`
3. Start the app:
   - Windows: `.\mvnw spring-boot:run`
   - Mac/Linux: `./mvnw spring-boot:run`
4. Open `http://localhost:8080/applications`

## How to Run the Tests
- Windows: `.\mvnw test`
- Mac/Linux: `./mvnw test`

All 7 tests pass (6 endpoint tests plus the Spring context test).

## Future Improvements
- Switch from H2 to MySQL so data is saved permanently
- Add search and filter (for example, by status or company)
- Add a simple front end

## What I Learned
How Spring Boot apps are structured, how JPA maps Java classes to database tables, how to return the right HTTP status codes, how to validate input, and how to write automated tests with JUnit and MockMvc.

## Author
Anas Lakim, Computer Science student at Central Connecticut State University
[LinkedIn](https://linkedin.com/in/anas-lakim) · [GitHub](https://github.com/lakim-anas)