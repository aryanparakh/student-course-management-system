package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentCourseView;
import com.example.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void saveStudentAssignsSelectedCoursesBeforeSaving() {
        Student student = new Student();
        student.setName("Test Student");
        List<Long> courseIds = List.of(1L, 2L);

        Course course1 = new Course();
        course1.setId(1L);
        Course course2 = new Course();
        course2.setId(2L);

        when(courseRepository.findAllById(courseIds)).thenReturn(List.of(course1, course2));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student savedStudent = studentService.saveStudent(student, courseIds);

        assertThat(savedStudent.getCourses()).hasSize(2);
        verify(studentRepository).save(student);
    }

    @Test
    void getStudentCourseReportDelegatesToRepository() {
        List<StudentCourseView> rows = List.of(new StudentCourseView("Riya", "ENR001", "Java", "CSE101"));
        when(studentRepository.fetchStudentCourseReport()).thenReturn(rows);

        List<StudentCourseView> report = studentService.getStudentCourseReport();

        assertThat(report).hasSize(1);
        assertThat(report.get(0).getStudentName()).isEqualTo("Riya");
        verify(studentRepository).fetchStudentCourseReport();
    }
}
