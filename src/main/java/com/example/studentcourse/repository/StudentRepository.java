package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Override
    @EntityGraph(attributePaths = "courses")
    List<Student> findAll();

    @Override
    @EntityGraph(attributePaths = "courses")
    Optional<Student> findById(Long id);

    @Query("""
            select new com.example.studentcourse.repository.StudentCourseView(
                s.name,
                s.enrollmentNumber,
                c.title,
                c.courseCode
            )
            from Student s
            join s.courses c
            order by s.name, c.title
            """)
    List<StudentCourseView> fetchStudentCourseReport();
}
