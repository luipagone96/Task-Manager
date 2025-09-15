# Task Manager - Spring Boot Full

This repository contains a full-featured **Task Manager API** implemented with **Spring Boot 3, Java 17, Spring Data JPA, H2, and OpenAPI/Swagger**.

## 🚀 Features
- Manage **Users**, **Projects**, and **Tasks**
- CRUD operations with validation
- Filter tasks by **status** or **assignee**
- Global error handling
- Auto-generated database schema using H2
- Preloaded demo data
- Interactive API documentation with Swagger UI

---

## 🛠️ Getting Started

### Requirements
- Java 17+
- Maven 3.8+

### Run the app
```bash
mvn spring-boot:run
```

### Access the app
- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- H2 Database Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:mem:taskdb`
  - User: `sa`
  - Password: *(empty)*

---

## 📖 REST API Endpoints

### 🔹 Users
- `GET /api/users` → List all users
- `POST /api/users` → Create new user
- `GET /api/users/{id}` → Get user by ID

Example:
```bash
curl -X POST http://localhost:8080/api/users   -H "Content-Type: application/json"   -d '{"name":"Charlie","email":"charlie@example.com"}'
```

---

### 🔹 Projects
- `GET /api/projects` → List all projects
- `POST /api/projects` → Create new project
- `GET /api/projects/{id}` → Get project by ID

Example:
```bash
curl -X POST http://localhost:8080/api/projects   -H "Content-Type: application/json"   -d '{"name":"Mobile App","description":"React Native client"}'
```

---

### 🔹 Tasks
- `GET /api/tasks` → List all tasks
- `GET /api/tasks?status=IN_PROGRESS` → Filter tasks by status
- `GET /api/tasks?assignee=1` → Filter tasks by assignee
- `GET /api/tasks/{id}` → Get task by ID
- `POST /api/tasks` → Create task
- `PUT /api/tasks/{id}` → Update task
- `DELETE /api/tasks/{id}` → Delete task

Example: create a task
```bash
curl -X POST http://localhost:8080/api/tasks   -H "Content-Type: application/json"   -d '{"title":"Write docs","description":"Complete API documentation","status":"TODO","assignedToId":1,"projectId":1}'
```

Example: update a task
```bash
curl -X PUT http://localhost:8080/api/tasks/1   -H "Content-Type: application/json"   -d '{"title":"Design DB schema","description":"Updated ER model","status":"REVIEW"}'
```

Example: delete a task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

---

## 🧪 Demo Data (preloaded)
At startup, the following demo data is inserted automatically:

- **Users**: Alice, Bob
- **Projects**: Core Platform, Website
- **Tasks**:
  - Design DB schema (IN_PROGRESS, Alice, Core)
  - Implement auth (TODO, Bob, Core)
  - Landing page revamp (REVIEW, Alice, Website)

---

## ✅ Next Steps
- Add authentication (JWT, OAuth2)
- Add task priorities, deadlines, and comments
- Deploy with Docker and CI/CD pipeline

---

Made with ❤️ using **Spring Boot 3**.
