package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentCourseView;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found for id: " + id));
    }

    public Student saveStudent(Student student, List<Long> courseIds) {
        Set<Course> selectedCourses = new LinkedHashSet<>(courseRepository.findAllById(courseIds));
        student.setCourses(selectedCourses);
        return studentRepository.save(student);
    }

    public List<StudentCourseView> getStudentCourseReport() {
        return studentRepository.fetchStudentCourseReport();
    }
}
