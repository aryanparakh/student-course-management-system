# Student Course Management System

## 1. Introduction

This project is a Spring Boot based web application developed to manage information for two entities: `Student` and `Course`. The application demonstrates core CRUD-style operations required by the assignment, specifically create, read, and update. It uses JSP for the presentation layer, Spring MVC for request handling, Spring Data JPA for persistence, and H2 as the database.

## 2. Entity Relationship Design

The system contains two entities:

- `Student`
- `Course`

The relationship between these entities is many-to-many:

- One student can enroll in multiple courses.
- One course can have multiple students.

This relationship is implemented using JPA annotations with a join table named `student_course`.

## 3. Entity Design Details

### Student

Attributes:

- `id`
- `name`
- `enrollmentNumber`
- `email`

Constraints:

- `enrollmentNumber` is unique
- `email` is unique
- `name`, `enrollmentNumber`, and `email` are mandatory

### Course

Attributes:

- `id`
- `title`
- `courseCode`
- `instructor`
- `durationWeeks`

Constraints:

- `courseCode` is unique
- `title`, `courseCode`, and `instructor` are mandatory

## 4. Database Population

The database tables are created automatically using JPA and Hibernate. On application startup, a `CommandLineRunner` inserts sample data into both entities:

- 10 students
- 10 courses

The student-course mappings are also created automatically in the join table.

## 5. Implementation of Create Operation

The create operation is implemented using JSP forms and Spring MVC controller methods.

### Student Create

- A JSP page displays the student form.
- The form captures name, enrollment number, email, and selected courses.
- The controller receives the submitted data and passes it to the service layer.
- The service layer saves the student and links the selected courses.

### Course Create

- A JSP form is used to capture course details.
- The submitted form is handled by the course controller and saved through the course service.

## 6. Implementation of Read Operation

The read operation is implemented using JSP list pages and repository methods.

### Student Read

- All student records are fetched from the service layer.
- The controller binds them to the JSP page using the model.
- The JSP displays student details along with assigned courses.

### Course Read

- All course records are displayed in a separate JSP list page.

### Inner Join Query

A custom JPQL query was created in the repository layer to perform an inner join between students and courses. This query returns:

- student name
- enrollment number
- course title
- course code

The result is displayed in a separate report page.

## 7. Implementation of Update Operation

Update functionality is implemented for both students and courses.

### Student Update

- The existing student data is loaded into a JSP form.
- The user edits the data and submits the form.
- The updated student is saved through the service layer.

### Course Update

- Existing course information is loaded into the course form.
- The edited values are saved using the course service.

## 8. Exception Handling

Integrity violations are handled in the controller layer. For example:

- duplicate email
- duplicate enrollment number
- duplicate course code

If such a violation occurs, the user is shown a helpful error message on the JSP page instead of the application crashing.

## 9. Repository and Service Layer

The repository layer uses interfaces extending `JpaRepository` for both entities.

The service layer contains business logic such as:

- retrieving all records
- finding records by id
- saving entities
- assigning courses to students
- fetching joined report data

This separation improves maintainability and follows the layered architecture of Spring Boot applications.

## 10. Testing

Two kinds of tests were included:

- Repository test using `@DataJpaTest`
- Service test using `JUnit` and `Mockito`

The repository test verifies the custom inner join query.

The service test verifies:

- course assignment before saving a student
- correct delegation to the repository for report generation

## 11. Challenges Faced and Solutions

### Challenge 1: Many-to-Many Mapping

It was important to correctly define the relationship between students and courses. This was solved using `@ManyToMany` and `@JoinTable`.

### Challenge 2: Binding Course Selections from JSP

Handling multiple course selections in the student form required collecting course ids and mapping them to `Course` entities in the service layer.

### Challenge 3: Preventing Duplicate Data

Unique constraints on fields such as email, enrollment number, and course code caused integrity exceptions when duplicates were entered. This was handled with exception handling in the controllers.

## 12. Screenshots

Add the following screenshots in this section:

1. Students list page
2. Add student form
3. Edit student form
4. Courses list page
5. Add course form
6. Edit course form
7. Student-course join report
8. H2 console showing tables

## 13. GitHub Repository URL

Add your GitHub repository link here after pushing the project:

`https://github.com/aryanparakh/student-course-management-system`

## 14. Conclusion

This project successfully implements a Student Course Management System using Spring Boot, JSP, and JPA. It fulfills the assignment requirements by supporting create, read, and update operations, database population, custom join queries, layered architecture, exception handling, and testing.
