# Project Management Tool

A full-stack project and task management application built with React and Spring Boot.

## Features
- Dashboard with project, task, progress and overdue summaries
- Create, view, edit and delete projects
- Create, edit, delete and assign tasks to projects
- Task priorities: LOW, MEDIUM, HIGH, URGENT
- Task statuses: TODO, IN_PROGRESS, REVIEW, DONE
- Due dates and assignees
- Search and filter tasks by status and priority
- Project progress calculated from completed tasks
- Responsive dashboard UI
- H2 file database for persistent local development data
- Sample projects and tasks inserted automatically on first run

## Tech stack
- Frontend: React 18, Vite, Lucide React, CSS
- Backend: Java 17+, Spring Boot 3.5.7, Spring Web, Spring Data JPA, Validation
- Database: H2

## Requirements
- JDK 17 or later
- Maven 3.6.3 or later
- Node.js 18+ and npm

## Run backend
```bash
cd backend
mvn spring-boot:run
```
Backend: http://localhost:8080

H2 console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/projectdb`
- Username: `sa`
- Password: leave blank

## Run frontend
Open a second terminal:
```bash
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5173

## API endpoints

### Projects
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/projects` | List projects |
| GET | `/api/projects/{id}` | Get project |
| POST | `/api/projects` | Create project |
| PUT | `/api/projects/{id}` | Update project |
| DELETE | `/api/projects/{id}` | Delete project |

### Tasks
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | List tasks; optional `projectId`, `status`, `priority`, `search` |
| GET | `/api/tasks/{id}` | Get task |
| POST | `/api/tasks` | Create task |
| PUT | `/api/tasks/{id}` | Update task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |

### Dashboard
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/dashboard` | Dashboard summary |

## Example project body
```json
{
  "name": "Website Redesign",
  "description": "Redesign the company website",
  "owner": "Darshan",
  "status": "ACTIVE",
  "startDate": "2026-12-01",
  "endDate": "2027-01-15"
}
```

## Example task body
```json
{
  "title": "Create landing page",
  "description": "Build the first version of the landing page",
  "assignee": "Darshan",
  "priority": "HIGH",
  "status": "TODO",
  "dueDate": "2026-12-15",
  "projectId": 1
}
```

## Notes
This is a local project/task coordination tool. It does not currently include user authentication, live collaboration, email notifications, or cloud deployment. Add authentication, role-based permissions, pagination, database migrations and audit logs before production use.
