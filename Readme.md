# Trivia Quiz Application

A simple trivia quiz application built with Spring Boot and Vue.js.

## Project Structure

```
trivia-app/
├── backend/          # SpringBoot
└── frontend/         # Vue 3 with Tailwind
```

## Prerequisites

- Java 17 or higher
- Node.js 16 or higher
- Maven (included via Maven Wrapper)

## Installation & Setup

### Backend (SpringBoot)

Navigate to the backend directory and run:

```bash
cd backend
./mvnw clean install
./mvnw spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend (Vue)

Navigate to the frontend directory and run:

```bash
cd frontend
npm install
npm run dev
```

The frontend will start on `http://localhost:5173`

## API Endpoints

- `GET /api/questions` - Get 10 random trivia questions
- `POST /api/checkanswers` - Submit answers and get results

## Configuration

Backend configuration can be modified in `backend/src/main/resources/application.properties`:

```properties
spring.application.name=backend
server.port=8080

trivia.api.url=https://opentdb.com/api.php
trivia.api.amount=10
```

## Usage

1. Start the backend server
2. Start the frontend server
3. Open your browser to `http://localhost:5173`
4. Click "Start Quiz" to begin
5. Answer 10 questions
6. View your results

## Technologies Used

### Backend
- Spring Boot 4.0.1
- Java 17
- Maven

### Frontend
- Vue 3
- Vite
- Tailwind CSS 4
- Axios

## Testing

### Backend Unit Tests

Run the unit tests for the Spring Boot application:

```bash
cd backend
./mvnw test
```

The test suite includes:
- Question answer validation
- Score calculation logic
- Other case handling (empty answers, invalid indexes)

Test results will be displayed in the console with pass/fail.

## External API

Questions are fetched from the [Open Trivia Database](https://opentdb.com/)
