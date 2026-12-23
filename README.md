# YourCourse (`rbackend`)

Backend service for **YourCourse**, built with Spring Boot and PostgreSQL to model YouTube video-based courses and their ordered modules.

## Tech Stack

- **Java** 27
- **Spring Boot** 4.2.1 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`)
- **Database** PostgreSQL
- **Build Tool** Maven (`./mvnw`)
- **Utilities** Lombok

## Current Implementation

### Domain Models (`me.geetprince.YourCourse.model`)

- **`Course`** (`courses` table)
  - Fields: `id`, `youtubeVideoId` (unique, non-null), `title` (non-null), `channelName`, `thumbnailUrl`, `durationSeconds`, `viewCount`, `likeCount`, `lastSyncedAt`
  - Relationship: `@OneToMany` `modules` ordered by `orderIndex ASC` (`CascadeType.ALL`, `orphanRemoval = true`)
- **`Module`** (`modules` table)
  - Fields: `id`, `orderIndex` (non-null), `title` (non-null), `startSeconds`, `endSeconds`, `durationSeconds`
  - Relationship: `@ManyToOne(fetch = FetchType.LAZY)` `course` (`course_id`, non-null)

### Repositories (`me.geetprince.YourCourse.repository`)

- **`CourseRepository`** — extends `JpaRepository<Course, Long>` with `Optional<Course> findByYoutubeVideoId(String youtubeVideoId)`

## Project Structure

```text
src/
├── main/
│   ├── java/me/geetprince/YourCourse/
│   │   ├── YourCourseApplication.java
│   │   ├── model/
│   │   │   ├── Course.java
│   │   │   └── Module.java
│   │   └── repository/
│   │       └── CourseRepository.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/me/geetprince/YourCourse/
        └── YourCourseApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 27
- PostgreSQL

### Run Locally

```bash
./mvnw spring-boot:run
```

### Run Tests

```bash
./mvnw test
```
