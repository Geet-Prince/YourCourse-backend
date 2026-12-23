# YourCourse Backend

Backend service for **YourCourse**, built with Spring Boot and PostgreSQL to manage YouTube video-based courses and their ordered modules.

## Tech Stack

- **Java 27** & **Spring Boot 4.2.1** (WebMVC, Data JPA, Validation)
- **PostgreSQL**
- **Maven** (`./mvnw`) & **Lombok**

## Architecture

- **Models** (`Course`, `Module`): JPA entities mapping courses (YouTube metadata and sync timestamps) to ordered modules (`one-to-many` with cascade and orphan removal).
- **Repository** (`CourseRepository`): Spring Data JPA repository supporting lookups by `youtubeVideoId`.
- **Service** (`CourseService`): Parses YouTube video IDs (`watch`, `embed`, `live`, `shorts`, `youtu.be`) and resolves existing courses; YouTube Data API integration is in progress.

## Project Structure

```text
src/
├── main/
│   ├── java/me/geetprince/YourCourse/
│   │   ├── YourCourseApplication.java
│   │   ├── model/
│   │   │   ├── Course.java
│   │   │   └── Module.java
│   │   ├── repository/
│   │   │   └── CourseRepository.java
│   │   └── service/
│   │       └── CourseService.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/me/geetprince/YourCourse/
        └── YourCourseApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 27
- PostgreSQL (database: `yourcourse`)

### Configuration

Update `src/main/resources/application.properties` with your local PostgreSQL credentials and YouTube Data API v3 key:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/yourcourse
spring.datasource.username=postgres
spring.datasource.password=your_password
youtube.api.key=YOUR_YOUTUBE_API_KEY
```

### Run & Test

```bash
./mvnw spring-boot:run
./mvnw test
```
