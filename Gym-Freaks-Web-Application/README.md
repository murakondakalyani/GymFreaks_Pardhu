# GYM FREAKS Management Web Application

A responsive gym-management web app based on the supplied Java console project. It includes a Spring Boot REST backend, MySQL persistence, and a browser frontend served by the same Spring Boot application.

## Features
- Dashboard: member count, trainer count, number of payments and total collection
- Register/list/remove members
- Add/list/remove trainers
- Record gym-fee payments and view payment history
- Responsive dark red/black interface

## Run locally (Docker recommended)
1. Install Docker Desktop.
2. Extract this project.
3. In the project folder run:
   ```bash
   docker compose up --build
   ```
4. Open **http://localhost:8080** in Chrome.

MySQL data is stored in the `gymdata` Docker volume.

## Run without Docker
Requirements: Java 21, Maven, MySQL 8.
1. Create a database named `gym_freaks`.
2. Set environment variables if your MySQL credentials differ:
   - `DB_USERNAME`
   - `DB_PASSWORD`
   - `DATABASE_URL` (JDBC URL, e.g. `jdbc:mysql://localhost:3306/gym_freaks`)
3. Run `mvn spring-boot:run`.
4. Open http://localhost:8080.

## Deploy to a public URL
This project is container-ready. One beginner-friendly route is Railway:
1. Create a Railway account and create a new project.
2. Add a **MySQL** database service.
3. Add this project from a GitHub repository as a service (upload/push the extracted project to GitHub first).
4. Railway detects the `Dockerfile` and builds the Java application.
5. In the app service, add environment variables using the MySQL service's connection details:
   - `DATABASE_URL` must be a JDBC URL beginning `jdbc:mysql://` (use the MySQL private host, port and database name; append `?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC`).
   - `DB_USERNAME` = MySQL username
   - `DB_PASSWORD` = MySQL password
6. Generate a public domain for the app service in Railway's Networking settings.
7. Open the generated `https://...` URL. The same URL serves the frontend and API.

**Important:** Never publish database credentials in GitHub or share them publicly. Keep the database service private and expose only the web app. A hosted database and app may incur charges depending on the provider's current plan.

## API endpoints
- `GET/POST /api/members`; `DELETE /api/members/{id}`
- `GET/POST /api/trainers`; `DELETE /api/trainers/{id}`
- `GET/POST /api/payments`
- `GET /api/dashboard`

## Notes
- This is a starter project for an academic/demo gym system. It does not include login/authentication, online payment gateway integration, receipts, or role-based access. Add authentication before using it with real customer data.
- Hibernate creates/updates tables automatically (`spring.jpa.hibernate.ddl-auto=update`).
