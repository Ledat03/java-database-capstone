# Smart Clinic Management System

IBM Java Database capstone based on the official `okssu-java-database-capstone-template`.

## Run locally

Install Docker and Docker Compose, then from the repository root run:

```bash
docker compose up --build
```

Open http://localhost:8080. Database schema, fictional lab seed data and all three stored procedures are initialized on first startup. To start with a completely new disposable demo database, stop the application and use `docker compose down -v` (this deletes the demo database volumes).

### Demo accounts

| Role | Username / email | Demo password |
|---|---|---|
| Admin | admin | admin@1234 |
| Doctor | dr.adams@example.com | pass12345 |
| Patient | jane.doe@example.com | passJane1 |

These fictional accounts are for local coursework only. Credentials are stored as PBKDF2 hashes in the database. Override the demo database passwords and JWT secret before any nonlocal deployment. URL-path JWTs are retained for the course's REST endpoint compatibility; production applications should use secure Authorization headers.

### Start outside Docker

Create MySQL database `cms`, grant a local user access, import the SQL files in order, and start MongoDB using `database/04-mongo-init.js`. Set `MYSQL_URL`, `MYSQL_USER`, `MYSQL_PASSWORD`, `MONGODB_URI`, and `JWT_SECRET` as needed. Use Java 17 and Maven:

```bash
cd app
mvn spring-boot:run
```

## Documentation

- [Architecture](schema-architecture.md)
- [User stories](user_stories.md)
- [Database design](schema-design.md)
- [SQL schema, seed and stored procedures](database/)
- [GitHub Actions](.github/workflows/)

After pushing this repository to GitHub, enable Issues if disabled. To create the individual issues requested by the course, authenticate GitHub CLI and run `python scripts/create-issues.py` from the repository root (once).

## REST endpoints

- POST /admin; POST /doctor/login; POST /patient/login
- GET /doctor; GET /doctor/filter/{name}/{time}/{speciality}; POST /doctor/{token}
- GET /doctor/availability/{user}/{doctorId}/{date}/{token}
- PUT /doctor/{token}; DELETE /doctor/{id}/{token}
- POST /patient; GET /patient/{token}; GET /patient/{id}/{user}/{token}
- GET /patient/filter/{condition}/{name}/{token}
- GET /appointments/{date}/{patientName}/{token}; POST, PUT /appointments/{token}; DELETE /appointments/{id}/{token}
- POST /prescription/{token}; GET /prescription/{appointmentId}/{token}

Use `null` for omitted path filters; date is YYYY-MM-DD and time can be AM, PM or an hour-long slot such as 09:00-10:00.

Historical seed appointments are preserved from the lab PDF. Some PDF lines are visually clipped, so unshown phone numbers and time slots are filled with deterministic fictional demo values. Phone numbers are normalized to satisfy ten-digit bean validation.

### Reproduce the graded portal screenshots

1. Open the landing page, select Admin or Doctor, and capture the login dialog. Select Patient, then Login, for the patient login dialog.
2. Use the demo accounts above (the loopback-only **Use demo account** button is a shortcut to the normal login endpoint).
3. In Admin Dashboard select **Add Doctor**, enter a fictional profile, choose a specialty and at least one available hour, and save. The resulting success message and doctor card confirm a database insert.
4. In Patient Dashboard, log in and search for the doctor by name.
5. In Doctor Dashboard, select **All Appointments** to view the complete list assigned to the doctor.

The source and demo data are exclusively for coursework; use separately secured deployments for real clinical data.
