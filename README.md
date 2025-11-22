# RECIPE EXPLORER- FULL STACK APPLICATION

A full-stack web application built using **Spring Boot (Java)** for the backend and **ReactJS** for the frontend.  
The project demonstrates clean architecture, containerization, testing, API documentation via Swagger, and modern frontend principles like atomic design and lazy loading.

---

## Table of Contents

1. Overview
2. Architecture
3. Features
4. Tech Stack
5. Setup Instructions
6. API Documentation (Swagger)
7. Docker Containerization
8. Logging
9. Caching
10. Testing (Backend & Frontend)
11. Exception Handling & Validation
12. SOLID Principles Used
13. Frontend Implementation
14. NFRs & Trade-offs
15. Screenshots
16. Author

---

## Overview

The **Recipe Explorer App** allows users to:

- Fetch and display recipes from the **DummyJSON API**
- Store recipes in an in-memory **H2 database**
- Filter, sort, and search recipes on an interactive **React UI**
- Explore full recipe details dynamically via modals
- Use Swagger UI to test and visualize backend APIs

---

## Architecture

```
Frontend (React)
│
├── Components (Atomic Design)
│   ├── RecipeCard
│   ├── RecipeList
│   ├── SearchBar
│   ├── RecipeModal
│
Backend (Spring Boot)
│
├── Controller   → REST endpoints
├── Service      → Business logic, WebClient integration
├── Repository   → JPA/H2 data handling
├── Model        → Recipe entity
├── Config       → Swagger, CORS, Test configuration
├── Exception    → Centralized error handling
│
└── Tests        → JUnit + Mockito + React Testing Library
```

---

## Features

✅ Fetches live recipes from [DummyJSON API](https://dummyjson.com/recipes)  
✅ Stores them in **H2 in-memory DB**  
✅ Provides REST APIs for CRUD and search operations  
✅ Fully documented with **Swagger UI**  
✅ React frontend with **search, sort, filter, modal view**  
✅ **Dockerized** for easy containerized deployment  
✅ Built following **SOLID principles & clean architecture**  
✅ **Logging** enabled across all backend layers
✅ **Caching** enabled to avoid repeated API data fetch
✅ Includes **TDD/BDD test coverage** for backend services

---

## Tech Stack

**Backend:**

- Java 17
- Spring Boot 3.2
- Spring Data JPA + H2
- Spring WebFlux (WebClient)
- Swagger (Springdoc OpenAPI)
- Maven
- Docker

**Frontend:**

- React 18
- Axios
- CSS3 (modular styling + blur background)

**Testing:**

- JUnit 5 (TDD)
- Mockito (BDD mocking)
- React Testing Library

---

## Setup Instructions

### Backend Setup (Spring Boot)

```bash
cd recipes-backend
mvn clean install
mvn spring-boot:run
```

Runs on: `http://localhost:8082`

If port 8082 is already in use, **kill it** by running:

#### Kill the Port (Windows)

```bash
netstat -ano | findstr :8082
taskkill /PID <process_id> /F
```

#### Kill the Port (Mac/Linux)

```bash
lsof -i :8082
kill -9 <process_id>
```

### Frontend Setup (React)

```bash
cd recipes-frontend
npm install
npm start
```

Runs on: `http://localhost:3000`

---

### H2-Console (DB)

Open H2-Console at
**[http://localhost:8082/h2-console/l]**

Post connect execute
query: SELECT \* FROM RECIPES;

## API Documentation (Swagger)

Once backend is running:  
👉 Open Swagger UI at  
**[http://localhost:8082/swagger-ui.html]**

**Endpoints:**
| Method | Endpoint | Description |
|--------|-----------|--------------|
| `GET` | `/api/recipes` | Get all recipes from DB |
| `GET` | `/api/recipes/{id}` | Get recipe by ID |
| `GET` | `/api/recipes/search?text=` | Search recipes by name/cuisine |
| `POST` | `/api/recipes/load` | Load recipes from DummyJSON API into DB |

---

## Docker Containerization

### Dockerfile

Builds and runs the backend.

```bash
docker build -t recipes-backend .
docker run -p 8082:8082 recipes-backend
```

---

## Logging

Enabled using SLF4J:

logging.file.name=logs/app.log

- File with name **'recipe-app.log'** in /recipes-backend will be created after running the backend.

---

## Caching

@Cacheable("recipes") for getAll()  
@CacheEvict(value="recipes", allEntries=true) when reloading data

---

## Testing (TDD & BDD)

Backend: mvn test  
Frontend: npm test

### Frontend Test Cases

Tests implemented under:

```
src/test/
```

- **RecipeCard.java** → displays recipe & handles click
- **RecipeList.java** → opens modal
- **SearchBar.java** → triggers search callback

Run tests via React:

```bash
npm test
```

### Backend Test Cases

Tests implemented under:

```
src/test/java/com/example/recipes/
```

- **RecipeServiceTest.java** → Validates business logic
- **RecipeControllerTest.java** → Verifies REST endpoints
- **RecipesBackendApplicationTests.java** → Context loading test

Run tests via Maven:

```bash
mvn test
```

---

## Exception Handling & Validation

Handled centrally using:

```java
@RestControllerAdvice
public class GlobalExceptionHandler
```

- Returns structured JSON error responses
- Handles:
  - ResourceNotFoundException
  - Validation errors (`@Valid`)
  - Generic exceptions

✅ Improves maintainability and user experience by providing meaningful error messages.

---

## SOLID Principles Used

| Principle                     | How It’s Applied                                                                                                |
| ----------------------------- | --------------------------------------------------------------------------------------------------------------- |
| **S – Single Responsibility** | Each layer (Controller, Service, Repository) has a distinct concern.                                            |
| **O – Open/Closed**           | New features (e.g., new data sources) can be added without changing existing classes.                           |
| **L – Liskov Substitution**   | Service and Repository interfaces follow contract-based design.                                                 |
| **I – Interface Segregation** | Repository only exposes relevant methods (e.g., `findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase`). |
| **D – Dependency Inversion**  | Controller depends on abstractions (`RecipeService`), not implementations.                                      |

---

## Frontend Implementation

Built with **Atomic Design principles**:

- **Atoms:** Buttons, Inputs
- **Molecules:** RecipeCard, SearchBar
- **Organisms:** RecipeList, RecipeModal
- **Page:** App.js

Includes:

- **Lazy loading**
- **Filter & Sort dropdowns**
- **Blurred background**
- **Dynamic modal view for recipe details**

---

## NFRs (Non-Functional Requirements) & Trade-offs

| Category        | Description                                                              | Trade-offs                                  |
| --------------- | ------------------------------------------------------------------------ | ------------------------------------------- |
| **Performance** | H2 in-memory DB ensures fast load time & Caching makes responses faster. | Not persistent on restart.                  |
| **Scalability** | Stateless REST APIs can scale horizontally.                              | Local H2 not suitable for production-scale. |
| **Reliability** | Error handling ensures system doesn’t crash on bad API data.             | Limited retries on external API failures.   |
| **Security**    | CORS enabled only for specific origins via `CorsConfig`.                 | No authentication (kept simple for demo).   |
| **Logging**     | Debugging and traceability improved                                      | Increased log storage                       |

---

## Screenshots

**Backend :**
![alt text](<Screenshot 2025-11-02 at 5.42.56 PM.png>)

**Frontend :**
![alt text](<Screenshot 2025-11-02 at 5.46.54 PM.png>)

### Search:

![alt text](<Screenshot 2025-11-02 at 5.48.08 PM.png>)

### Sort:

![alt text](<Screenshot 2025-11-02 at 5.51.46 PM.png>)

### Filter:

![alt text](<Screenshot 2025-11-02 at 5.50.14 PM.png>)

**Swagger UI :**
![alt text](<Screenshot 2025-11-02 at 5.53.44 PM.png>)

![alt text](<Screenshot 2025-11-02 at 5.54.20 PM.png>)

**H2-Console :**
![alt text](<Screenshot 2025-11-02 at 5.56.07 PM.png>)

![alt text](<Screenshot 2025-11-02 at 5.55.49 PM.png>)

**Docker :**
![alt text](<Screenshot 2025-11-02 at 5.58.39 PM.png>)

## 👨‍💻 Author

**Mayank Dhama**  
📧 mayankdhama49@gmail.com  
💼 Developed as part of a full-stack coding assignment demonstrating clean architecture, SOLID principles, and containerized deployment.
