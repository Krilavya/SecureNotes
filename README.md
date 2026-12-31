# Java Secure Data App — Spring Boot + Maven + Database

🚀 **Live Demo:**  (https://securenotes-fnwz.onrender.com)

💻 **GitHub Repository:** [View Source Code](https://github.com/Krilavya/SecureNotes)

A beginner-friendly full-stack Java project with a login/register page, Spring Security authentication, a protected dashboard, and per-user notes saved in a database.

## Features
- Login and account registration using email/password
- BCrypt password hashing (plain-text passwords are not stored)
- Spring Security protected dashboard and logout
- Create and delete notes; users can only access their own notes
- Spring Data JPA / Hibernate persistence
- H2 file database by default (data persists between restarts)
- Optional PostgreSQL profile
- Thymeleaf UI with responsive CSS

## Tech stack
Java 17+, Spring Boot 3.5.3, Maven, Spring MVC, Thymeleaf, Spring Security, Spring Data JPA, Hibernate, H2 or PostgreSQL.

## Live Deployment
- Application deployed on Render
- PostgreSQL database configured for production
- Environment variables used for database configuration
- Production profile enabled
- Public HTTPS access through Render

## Run with H2 (default)
1. Install JDK 17 or later and Maven 3.9+.
2. Extract the ZIP and open the `JavaSecureDataApp` folder in IntelliJ IDEA or Eclipse as a Maven project.
3. In a terminal from the project root, run:

   ```bash
   mvn spring-boot:run
   ```

4. Open http://localhost:8080 or http://localhost:8081
5. Select **Create an account**, register, then sign in.

H2 is configured as a file database at `./data/securedata`, so records persist after stopping/restarting the app. H2 console is at http://localhost:8080/h2-console or http://localhost:8081/h2-console during local development. JDBC URL: `jdbc:h2:file:./data/securedata;AUTO_SERVER=TRUE`, username `sa`, blank password.

## Run with PostgreSQL
1. Install and start PostgreSQL; create a database named `securedata`.
2. Set environment variables (recommended):
   - `DB_URL=jdbc:postgresql://localhost:5432/securedata`
   - `DB_USERNAME=postgres` (or your DB user)
   - `DB_PASSWORD=your_database_password`
3. Run:

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=postgres
   ```

## Production Deployment (Render)
The application is deployed using Render with PostgreSQL.

- Spring Boot production profile: `prod`
- Database: PostgreSQL
- Port: Render assigns the port dynamically using the `PORT` environment variable
- Database credentials are configured using environment variables

Production environment variables:

- `DB_URL` — PostgreSQL JDBC connection URL
- `DB_USERNAME` — PostgreSQL database username
- `DB_PASSWORD` — PostgreSQL database password

The application uses the PostgreSQL database for production data persistence. Database credentials are not committed to GitHub.

## Main URLs
- `/` — redirects to dashboard (login required)
- `/register` — create account
- `/login` — sign in
- `/dashboard` — protected notes dashboard
- `/h2-console` — local H2 database console (default profile only)

## Project structure
```text
src/main/java/com/example/securedata
  config/SecurityConfig.java
  controller/AuthController.java
  controller/NoteController.java
  entity/AppUser.java
  entity/Note.java
  repository/AppUserRepository.java
  repository/NoteRepository.java
  service/CustomUserDetailsService.java
  service/RegistrationService.java
  SecureDataApplication.java
src/main/resources
  application.properties
  application-prod.properties
  templates/login.html
  templates/register.html
  templates/dashboard.html
  static/css/style.css
```

## Important
This is a learning/demo starter. Before production use, add email verification, password reset, rate limiting, HTTPS, stronger operational configuration, database migrations (Flyway/Liquibase), and proper secret management. Do not expose the H2 console publicly. The default schema setting `ddl-auto=update` is convenient for learning; use migrations in production.

## Run without installing Maven globally (Windows)

This project includes `mvnw.cmd`. Open PowerShell in the project folder and run:

```powershell
.\mvnw.cmd -version
.\mvnw.cmd spring-boot:run
```

On the first run, the script downloads Apache Maven 3.9.11 into the project's `.mvn\wrapper` folder. You need an internet connection for the initial download and Java 17 installed. After Maven downloads, the script reuses the local copy. You can still use `mvn` if you have Maven installed globally.

## Author
Developed as a Java Full Stack learning and deployment project.

**Live Demo:** : https://securenotes-fnwz.onrender.com

**GitHub:** https://github.com/Krilavya/SecureNotes
```
