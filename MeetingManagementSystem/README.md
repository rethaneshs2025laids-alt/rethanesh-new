# Meeting Management System — MeetFlow

A Spring Boot MVC project for scheduling and organizing meetings.


## Features
- Spring Security form login/logout
- Dashboard summary and meeting listing
- Create, edit, and delete meetings
- Meeting title, organizer, location, date/time, status, and agenda fields
- Thymeleaf templates and responsive CSS
- H2 in-memory database for simple local development

## Technology stack
Java 17, Spring Boot 3.3.5, Spring MVC, Spring Security, Spring Data JPA, Thymeleaf, H2, Maven.

## Run
1. Open this folder in IntelliJ IDEA as a Maven project.
2. Ensure Java 17 is selected and let Maven import dependencies.
3. Run `MeetingManagementApplication` or `mvn spring-boot:run`.
4. Visit http://localhost:8080 and log in.

## Demo login
- Username: `meetinguser`
- Password: `meeting123`

Meetings are stored in an in-memory H2 database and reset when the application restarts.
