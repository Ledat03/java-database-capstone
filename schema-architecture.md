# Smart Clinic Management System — Architecture

## 1. Architecture summary

The application uses a three-tier architecture. The presentation layer contains static HTML, CSS and JavaScript for the patient portal and server-rendered Thymeleaf pages for admin and doctor dashboards. MVC controllers validate sessions and render dashboards, whereas REST controllers provide JSON endpoints for authentication, doctor management, appointments and prescriptions. Spring Boot's application/service layer centralizes role-based access checks, business logic and validation. Repository interfaces isolate persistence using Spring Data JPA (MySQL) and Spring Data MongoDB.

MySQL stores structured relational records: administrators, doctors, availability slots, patients, and appointments. MongoDB stores prescription documents linked by an appointment identifier. The logical modules are authentication, doctor directory and scheduling, patient management, appointments, prescriptions, and reporting. They run within a single Spring Boot deployment for this capstone; the modular boundaries allow later extraction into microservices. Docker packages the application, and GitHub Actions checks frontend, Java, compilation and Dockerfile changes.

## 2. Numbered flow of data and control

1. A visitor selects the Admin, Doctor or Patient portal; JavaScript submits credentials or searches the doctor directory.
2. Spring MVC routes dashboard requests to Thymeleaf controllers and API requests to the corresponding REST controller.
3. Controllers validate request bodies (Jakarta Validation) and signed JWTs for restricted operations.
4. Controllers delegate domain operations to the service layer, where ownership, appointment availability and other business rules are checked.
5. Services invoke JPA or MongoDB repositories. SQL transactions protect updates such as booking a time slot.
6. MySQL or MongoDB retrieves or persists data; results are mapped to entity/document models or appointment DTOs.
7. REST controllers serialize response data as JSON or MVC returns the appropriate template; JavaScript updates the displayed cards, tables or messages.

```mermaid
flowchart TD
    U[Admin / Doctor / Patient] --> F[HTML CSS JS / Thymeleaf]
    F --> C[REST and MVC controllers]
    C --> S[Services and JWT validation]
    S --> J[JPA repositories]
    S --> M[MongoDB repository]
    J --> DB[(MySQL cms)]
    M --> P[(MongoDB prescriptions)]
```
