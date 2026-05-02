package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.LinkedHashSet;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void fetchStudentCourseReportReturnsJoinedRows() {
        Course course = new Course();
        course.setTitle("Spring Data");
        course.setCourseCode("SPR201");
        course.setInstructor("Dr. Roy");
        course.setDurationWeeks(5);
        course = courseRepository.save(course);

        Student student = new Student();
        student.setName("Aarav");
        student.setEnrollmentNumber("ENR900");
        student.setEmail("aarav@example.com");
        student.setCourses(new LinkedHashSet<>(List.of(course)));
        studentRepository.save(student);

        List<StudentCourseView> report = studentRepository.fetchStudentCourseReport();

        assertThat(report).isNotEmpty();
        assertThat(report.get(0).getStudentName()).isEqualTo("Aarav");
        assertThat(report.get(0).getCourseCode()).isEqualTo("SPR201");
    }
}
