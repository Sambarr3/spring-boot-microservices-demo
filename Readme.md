# Spring Boot Microservices Demo

A beginner-friendly microservices project built with **Spring Boot** demonstrating how two independent JAR services communicate with each other over HTTP using `RestTemplate`. Each service runs on its own port, maintains its own database, and can operate independently — if one goes down, the other keeps running.

---

## What Is This Project?

This project shows the core idea behind microservices architecture:

> **One responsibility per service. No shared databases. Communicate over HTTP.**

There are two services:

| Service          | Port     | Responsibility                                                  |
| ---------------- | -------- | --------------------------------------------------------------- |
| `file-service`   | **3001** | Accept file uploads, validate them, store metadata, call worker |
| `worker-service` | **3002** | Receive file data, process it (count words/chars), save results |

They talk to each other via a plain HTTP REST call — no Kafka, no RabbitMQ, no message broker. Just `RestTemplate` calling an endpoint on the other service like Postman would, but from inside Java code.

---

## Project Folder Structure

```
Spring Boot Microservices Demo/
│
├── file-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/fileservice/
│   │       │   ├── FileServiceApplication.java
│   │       │   ├── controller/
│   │       │   │   └── FileController.java
│   │       │   ├── service/
│   │       │   │   └── FileService.java
│   │       │   ├── client/
│   │       │   │   └── WorkerClient.java
│   │       │   ├── model/
│   │       │   │   ├── FileRecord.java
│   │       │   │   ├── WorkerRequest.java
│   │       │   │   └── WorkerResponse.java
│   │       │   └── repository/
│   │       │       └── FileRepository.java
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
└── worker-service/
    ├── src/
    │   └── main/
    │       ├── java/com/example/workerservice/
    │       │   ├── WorkerServiceApplication.java
    │       │   ├── controller/
    │       │   │   └── WorkerController.java
    │       │   ├── service/
    │       │   │   └── WorkerService.java
    │       │   ├── model/
    │       │   │   ├── WorkerRequest.java
    │       │   │   ├── WorkerResponse.java
    │       │   │   └── WorkResult.java
    │       │   └── repository/
    │       │       └── WorkResultRepository.java
    │       └── resources/
    │           └── application.properties
    └── pom.xml
```

---

## How the Flow Works

```
Client (Postman / curl)
        │
        │  POST /file/upload  (multipart file)
        ▼
┌─────────────────────────────┐
│       file-service          │  :3001
│                             │
│  1. Validate file           │
│     (type, size, empty)     │
│                             │
│  2. Save metadata to        │
│     file-service's own DB   │
│                             │
│  3. Call worker-service     │
│     via RestTemplate (HTTP) │
└────────────┬────────────────┘
             │
             │  POST http://localhost:3002/worker/process
             │  Body: { fileName, content, fileRecordId }
             ▼
┌─────────────────────────────┐
│      worker-service         │  :3002
│                             │
│  1. Receive the request     │
│                             │
│  2. Count characters        │
│     and words in content    │
│                             │
│  3. Save result to          │
│     worker-service's own DB │
│                             │
│  4. Return response         │
└────────────┬────────────────┘
             │
             │  { status, message, charCount, wordCount }
             ▼
        file-service
             │
             │  Returns same response to original client
             ▼
        Client gets result
```

### Key Principle — Fault Isolation

- If **worker-service is down**, file-service still accepts the upload, saves the record to its DB, and returns `"status": "WORKER_UNAVAILABLE"` instead of crashing.
- If **file-service is down**, worker-service keeps running normally on port 3002 and can still accept direct calls.
- Each service has its **own H2 in-memory database** — they never share data directly.

---

## Logging

Both services use **SLF4J Logger** (built into Spring Boot via `LoggerFactory`) to log every important step to the console.

### What gets logged

**file-service logs:**

```
INFO  FileService     - Received upload request for file: report.txt
INFO  FileService     - File validation passed: report.txt (1024 bytes)
INFO  FileService     - FileRecord saved to DB with ID: 1
INFO  WorkerClient    - Calling worker-service at http://localhost:3002/worker/process
INFO  WorkerClient    - Worker responded with status: SUCCESS
WARN  WorkerClient    - Worker service unavailable. Returning fallback response.
ERROR FileController  - File validation failed: Only .txt and .csv files are allowed
```

**worker-service logs:**

```
INFO  WorkerService   - Received processing request for file: report.txt (fileRecordId: 1)
INFO  WorkerService   - Processing complete — chars: 1024, words: 187
INFO  WorkerService   - WorkResult saved to DB with ID: 1
```

Logs appear in the terminal where each service is running. No extra configuration is needed — Spring Boot enables console logging by default.

---

## How to Run

### Prerequisites

- Java 17 or higher
- Maven 3.8+
- No database installation needed (H2 runs in memory)

### Step 1 — Build both projects

Open a terminal in the root `Spring Boot Microservices Demo/` folder.

```bash
# Build file-service
cd file-service
mvn clean install
cd ..

# Build worker-service
cd worker-service
mvn clean install
cd ..
```

### Step 2 — Start worker-service first

Always start the worker first so file-service can reach it on startup.

```bash
cd worker-service
mvn spring-boot:run
```

You should see:

```
Started WorkerServiceApplication on port 3002
```

### Step 3 — Start file-service (new terminal)

```bash
cd file-service
mvn spring-boot:run
```

You should see:

```
Started FileServiceApplication on port 3001
```

Both services are now running independently.

---

## API Reference

### file-service — Port 3001

#### Upload a file

```
POST http://localhost:3001/file/upload
Content-Type: multipart/form-data
```

**Form field:** `file` → your `.txt` or `.csv` file

**curl example:**

```bash
curl -F "file=@report.txt" http://localhost:3001/file/upload
```

**Postman:** Select `POST`, set body to `form-data`, add key `file` (type = File), choose your file.

---

#### Get all uploaded file records

```
GET http://localhost:3001/file/all
```

```bash
curl http://localhost:3001/file/all
```

---

### worker-service — Port 3002

#### Process a file (normally called by file-service, not directly)

```
POST http://localhost:3002/worker/process
Content-Type: application/json
```

```json
{
  "fileName": "report.txt",
  "content": "Hello world this is a test file",
  "fileRecordId": 1
}
```

---

#### Get all processed results

```
GET http://localhost:3002/worker/results
```

```bash
curl http://localhost:3002/worker/results
```

---

## API Response Scenarios

### Scenario 1 — Successful upload and processing

Both services are running. You upload a valid `.txt` file.

**Request:**

```bash
curl -F "file=@report.txt" http://localhost:3001/file/upload
```

**Response — 200 OK:**

```json
{
  "status": "SUCCESS",
  "message": "File processed successfully: report.txt",
  "charCount": 342,
  "wordCount": 58
}
```

**What happened:**

- file-service validated and saved the file metadata
- file-service called worker-service via RestTemplate
- worker-service counted chars/words and saved result
- Result returned all the way back to client

---

### Scenario 2 — Empty file uploaded

**Response — 400 Bad Request:**

```json
"File must not be empty"
```

**What happened:** Validation failed at file-service before anything else ran. Worker-service was never contacted.

---

### Scenario 3 — Wrong file type (e.g. .pdf or .jpg)

**Response — 400 Bad Request:**

```json
"Only .txt and .csv files are allowed"
```

**What happened:** Validation rejected the file type. No DB write. No worker call.

---

### Scenario 4 — File too large (over 5MB)

**Response — 400 Bad Request:**

```json
"File size must be under 5MB"
```

---

### Scenario 5 — worker-service is down

You upload a valid file but worker-service is not running.

**Response — 200 OK (graceful fallback):**

```json
{
  "status": "WORKER_UNAVAILABLE",
  "message": "Worker service is down. File saved locally.",
  "charCount": 0,
  "wordCount": 0
}
```

**What happened:**

- file-service validated and saved file metadata to its own DB (still works)
- RestTemplate call to worker-service failed with a connection error
- `WorkerClient` caught the exception and returned a safe fallback response
- file-service did NOT crash

---

### Scenario 6 — Direct call to worker-service (bypassing file-service)

You can call worker-service directly on port 3002 to test it independently.

**Request:**

```bash
curl -X POST http://localhost:3002/worker/process \
  -H "Content-Type: application/json" \
  -d '{"fileName":"test.txt","content":"Hello world","fileRecordId":99}'
```

**Response — 200 OK:**

```json
{
  "status": "SUCCESS",
  "message": "File processed successfully: test.txt",
  "charCount": 11,
  "wordCount": 2
}
```

**What this proves:** worker-service runs and works independently with no dependency on file-service at all.

---

## View the Databases (H2 Console)

Both services expose an in-memory H2 database console in the browser.

| Service        | Console URL                      | JDBC URL               |
| -------------- | -------------------------------- | ---------------------- |
| file-service   | http://localhost:3001/h2-console | `jdbc:h2:mem:filedb`   |
| worker-service | http://localhost:3002/h2-console | `jdbc:h2:mem:workerdb` |

Leave username as `sa` and password empty, then click Connect.

---

## Technologies Used

| Technology        | Purpose                                     |
| ----------------- | ------------------------------------------- |
| Spring Boot 3.5   | Core framework for both services            |
| Spring Web        | REST controllers + RestTemplate             |
| Spring Data JPA   | Database access using repository interfaces |
| H2 Database       | In-memory database (no install needed)      |
| Spring Validation | File input validation in file-service       |
| SLF4J Logger      | Console logging across both services        |
| Maven             | Build tool, produces the runnable JAR       |
| Java 17           | Language version                            |

---

## Summary

This project demonstrates four core microservices principles in the simplest possible way:

1. **Single responsibility** — each service does one job only
2. **Independent deployment** — each service is its own JAR, started separately
3. **Own data store** — no shared database between services
4. **Fault tolerance** — one service crashing does not bring down the other
