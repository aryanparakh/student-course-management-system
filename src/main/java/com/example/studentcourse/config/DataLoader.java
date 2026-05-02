package com.example.studentcourse.config;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleData(StudentRepository studentRepository, CourseRepository courseRepository) {
        return args -> {
            if (studentRepository.count() > 0 || courseRepository.count() > 0) {
                return;
            }

            List<Course> seededCourses = List.of(
                    buildCourse("Java Fundamentals", "CSE101", "Dr. Meera Shah", 8),
                    buildCourse("Spring Boot", "CSE102", "Prof. Arjun Rao", 6),
                    buildCourse("Database Systems", "CSE103", "Dr. Ravi Iyer", 10),
                    buildCourse("Web Development", "CSE104", "Prof. Kavya Nair", 7),
                    buildCourse("Data Structures", "CSE105", "Dr. Nitin Verma", 9),
                    buildCourse("Cloud Basics", "CSE106", "Prof. Ritu Menon", 5),
                    buildCourse("Software Testing", "CSE107", "Dr. Pooja Sethi", 4),
                    buildCourse("Microservices", "CSE108", "Prof. Aman Joshi", 6),
                    buildCourse("Operating Systems", "CSE109", "Dr. Sana Thomas", 8),
                    buildCourse("Computer Networks", "CSE110", "Prof. Vivek Kumar", 7)
            );

            List<Course> savedCourses = courseRepository.saveAll(seededCourses);

            for (int index = 1; index <= 10; index++) {
                Student student = new Student();
                student.setName("Student " + index);
                student.setEnrollmentNumber("ENR2026" + String.format("%03d", index));
                student.setEmail("student" + index + "@college.edu");
                student.setCourses(pickCourses(savedCourses, index));
                studentRepository.save(student);
            }
        };
    }

    private Course buildCourse(String title, String code, String instructor, int durationWeeks) {
        Course course = new Course();
        course.setTitle(title);
        course.setCourseCode(code);
        course.setInstructor(instructor);
        course.setDurationWeeks(durationWeeks);
        return course;
    }

    private Set<Course> pickCourses(List<Course> courses, int index) {
        Set<Course> picked = new LinkedHashSet<>();
        picked.add(courses.get((index - 1) % courses.size()));
        picked.add(courses.get(index % courses.size()));
        picked.add(courses.get((index + 2) % courses.size()));
        return picked;
    }
}
