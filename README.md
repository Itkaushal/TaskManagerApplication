# Task Manager REST API (Spring Boot + MySQL)

Simple CRUD Task Manager — fresher portfolio ke liye perfect project.

## Features
- Create, Read, Update, Delete tasks
- Filter tasks by status (PENDING / IN_PROGRESS / COMPLETED)
- Search tasks by title
- Input validation
- Proper error handling (404, 400)

## Tech Stack
- Java 17
- Spring Boot 3.3
- Spring Data JPA + Hibernate
- MySQL
- Maven
- Lombok

## Setup Steps

### 1. Prerequisites install karo
- JDK 17: `java -version` se check karo
- Maven: `mvn -version` se check karo
- MySQL Server chalu hona chahiye

### 2. Database banao
MySQL me login karke ye run karo (ya skip karo, code khud bana dega):
```sql
CREATE DATABASE taskmanager_db;
```

### 3. application.properties update karo
`src/main/resources/application.properties` file me apna MySQL password daalo:
```
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 4. Project run karo
Terminal me project folder ke andar jaake:
```bash
mvn spring-boot:run
```
App start ho jayega: `http://localhost:8080`

## API Endpoints (Postman se test karo)

| Method | URL | Kaam |
|--------|-----|------|
| GET | /api/tasks | Sab tasks dikhao |
| GET | /api/tasks/1 | Ek task dikhao (id=1) |
| POST | /api/tasks | Naya task banao |
| PUT | /api/tasks/1 | Task update karo |
| DELETE | /api/tasks/1 | Task delete karo |
| GET | /api/tasks/status/PENDING | Status se filter |
| GET | /api/tasks/search?keyword=report | Title se search |

### Sample POST body (JSON)
```json
{
  "title": "Complete resume",
  "description": "Update resume with new project",
  "status": "PENDING",
  "dueDate": "2026-08-10"
}
```

## Learning Tips
1. Pehle app run karke Postman se sab endpoints test karo.
2. `Task.java` (entity), `TaskRepository.java`, `TaskService.java`, `TaskController.java` — ye 4 files layer-by-layer padho, samjho MVC pattern kaise kaam karta hai.
3. Khud se ek naya field add karo (e.g. `priority`) aur pura flow (entity -> repo -> service -> controller) khud implement karo — yahi sabse best practice hai.
4. Isko GitHub pe push karo, README achhe se likho — resume me is project ka link daalo.

## Next Steps (Optional, skills badhane ke liye)
- Spring Security add karo (login/JWT authentication)
- Frontend banao (React ya simple Thymeleaf)
- Unit tests likho (JUnit + Mockito)
- Docker se containerize karo
