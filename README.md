# Student-Course Management System

This project is a Spring Boot web application built with JSP, JPA, and H2 Database to manage two related entities:

- `Student`
- `Course`

It supports the three required operations from the assignment:

- Create
- Read
- Update

It also includes:

- JPA entity relationship mapping using `@ManyToMany`
- automatic sample data population with 10 rows in each table
- a custom JPQL inner join query
- exception handling for integrity violations
- repository and service layer tests

## Entity Relationship

- One student can enroll in multiple courses.
- One course can have multiple students.
- This is implemented using a `@ManyToMany` relationship with a join table named `student_course`.

## Features Implemented

### Student

- Add a new student
- View all students
- Update an existing student
- Assign multiple courses to a student

### Course

- Add a new course
- View all courses
- Update an existing course

### Report

- View joined student-course data generated through a custom repository query

## Technologies Used

- Java 21
- Spring Boot 3
- Spring MVC
- Spring Data JPA
- JSP with JSTL
- H2 Database
- JUnit 5
- Mockito

## Project Structure

```text
src/main/java/com/example/studentcourse
├── config
├── controller
├── entity
├── repository
├── service
└── StudentCourseApplication.java

src/main/resources
├── application.properties
└── static/css/style.css

src/main/webapp/WEB-INF/jsp
├── course-form.jsp
├── courses.jsp
├── student-course-report.jsp
├── student-form.jsp
└── students.jsp
```

## How to Run

1. Make sure Java and Maven are installed.
2. Open the project in IntelliJ IDEA, Eclipse, or VS Code.
3. Run:

```bash
mvn spring-boot:run
```

4. Open the app in your browser:

- `http://localhost:8080/students`
- `http://localhost:8080/courses`
- `http://localhost:8080/reports/student-courses`
- `http://localhost:8080/h2-console`

## Database Notes

- The application uses an in-memory H2 database.
- On startup, the `DataLoader` inserts:
  - 10 course records
  - 10 student records
- The join table is populated automatically through student-course assignments.

## Testing

The project includes:

- `StudentRepositoryTest`
- `StudentServiceTest`

Run tests with:

```bash
mvn test
```

## What to Include in the PDF Report

Use these sections in your submission PDF:

1. Introduction
2. Entity relationship design
3. JPA annotations and table structure
4. Create operation implementation
5. Read operation implementation
6. Update operation implementation
7. Custom inner join query
8. Exception handling
9. Testing approach
10. Challenges faced and solutions
11. Screenshots of the working pages
12. GitHub repository URL

## Suggested GitHub Repository Name

`student-course-management-system`

After pushing this project, add your GitHub URL here in the PDF and README if needed.
