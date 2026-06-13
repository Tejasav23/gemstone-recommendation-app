# Gemstone Recommendation App

A full-stack application for Hamara Pandit's take-home assignment. Users can sign up, log in, get personalized gemstone recommendations based on their birth date, and view their recommendation history. Admins can create other admins and view all users' histories.

## Tech Stack

### Backend
- Java 17
- Spring Boot 3.5.x
- Spring Data JPA
- Spring Security + JWT
- MySQL
- Maven

### Frontend
- React (Vite)
- React Router
- Axios
- Material UI

## Prerequisites

- Java 17+
- Node.js 20+
- MySQL 8+

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE gemstone_db;
```

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gemstone_db
spring.datasource.username=root
spring.datasource.password=your_password
```

Tables are created automatically via `spring.jpa.hibernate.ddl-auto=update`.

On first startup, the app seeds:
- All 12 zodiac gemstone mappings
- A default admin user: `admin` / `admin123`

## Running the Backend

```bash
cd gemstone-app
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8081`.

## Running the Frontend

```bash
cd frontend
npm install
npm run dev
```

The UI runs at `http://localhost:5173`.

## API Endpoints

### Public

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/signup` | Register a new user (role: USER) |
| POST | `/auth/login` | Login and receive JWT |

### Authenticated (Bearer token required)

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| POST | `/api/recommend` | USER, ADMIN | Get gemstone recommendation |
| GET | `/history` | USER, ADMIN | Get own recommendation history |

### Admin Only

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/admin/create` | Create a new admin user |
| GET | `/history/all` | View all users' histories |

## Example Requests

### Signup

```bash
curl -X POST http://localhost:8081/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"tejasav","password":"1234"}'
```

### Login

```bash
curl -X POST http://localhost:8081/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"tejasav","password":"1234"}'
```

### Get Recommendation

```bash
curl -X POST http://localhost:8081/api/recommend \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{"birthDate":"2004-05-15"}'
```

Response:

```json
{
  "zodiacSign": "Taurus",
  "gemstone": "Emerald",
  "color": "Green",
  "planet": "Venus",
  "benefits": "Prosperity and harmony"
}
```

## Project Structure

```
gemstone-app/
├── src/main/java/com/hamarapandit/gemstone_app/
│   ├── config/          # Security, CORS, data seeding
│   ├── controller/      # REST endpoints
│   ├── dto/             # Request/response objects
│   ├── entity/          # JPA entities
│   ├── jwt/             # JWT filter and service
│   ├── repository/      # Spring Data repositories
│   └── service/         # Business logic
├── frontend/            # React application
├── README.md
└── AI_USAGE.md
```

## Security

- All endpoints except `/auth/**` require a valid JWT
- Role-based access via `@PreAuthorize` and Spring Security
- Passwords are hashed with BCrypt
- CORS enabled for `http://localhost:5173` and `http://localhost:3000`

## Default Credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |

Create regular users via `/auth/signup`. Only admins can create other admins via `/admin/create`.
