package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.findAllStudents());
        return "students";
    }

    @GetMapping("/students/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.findAllCourses());
        model.addAttribute("selectedCourseIds", new ArrayList<Long>());
        model.addAttribute("formTitle", "Add Student");
        model.addAttribute("submitAction", "/students");
        model.addAttribute("submitLabel", "Create Student");
        return "student-form";
    }

    @PostMapping("/students")
    public String createStudent(@Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult,
                                @RequestParam(name = "courseIds", required = false) List<Long> courseIds,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        List<Long> selectedIds = courseIds == null ? List.of() : courseIds;
        if (bindingResult.hasErrors()) {
            model.addAttribute("validationErrors", extractErrors(bindingResult));
            populateStudentForm(model, student, selectedIds, "Add Student", "/students", "Create Student");
            return "student-form";
        }

        try {
            studentService.saveStudent(student, selectedIds);
            redirectAttributes.addFlashAttribute("successMessage", "Student saved successfully.");
            return "redirect:/students";
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("errorMessage", "Email and enrollment number must be unique.");
            populateStudentForm(model, student, selectedIds, "Add Student", "/students", "Create Student");
            return "student-form";
        }
    }

    @GetMapping("/students/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.findStudentById(id);
        List<Long> selectedIds = student.getCourses().stream()
                .map(course -> course.getId())
                .toList();

        populateStudentForm(model, student, selectedIds, "Edit Student", "/students/" + id, "Update Student");
        return "student-form";
    }

    @PostMapping("/students/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult,
                                @RequestParam(name = "courseIds", required = false) List<Long> courseIds,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        List<Long> selectedIds = courseIds == null ? List.of() : courseIds;
        if (bindingResult.hasErrors()) {
            model.addAttribute("validationErrors", extractErrors(bindingResult));
            populateStudentForm(model, student, selectedIds, "Edit Student", "/students/" + id, "Update Student");
            return "student-form";
        }

        try {
            student.setId(id);
            studentService.saveStudent(student, selectedIds);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully.");
            return "redirect:/students";
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("errorMessage", "Email and enrollment number must be unique.");
            populateStudentForm(model, student, selectedIds, "Edit Student", "/students/" + id, "Update Student");
            return "student-form";
        }
    }

    @GetMapping("/reports/student-courses")
    public String showStudentCourseReport(Model model) {
        model.addAttribute("reportRows", studentService.getStudentCourseReport());
        return "student-course-report";
    }

    private void populateStudentForm(Model model,
                                     Student student,
                                     List<Long> selectedIds,
                                     String formTitle,
                                     String submitAction,
                                     String submitLabel) {
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.findAllCourses());
        model.addAttribute("selectedCourseIds", selectedIds);
        model.addAttribute("formTitle", formTitle);
        model.addAttribute("submitAction", submitAction);
        model.addAttribute("submitLabel", submitLabel);
    }

    private String extractErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .distinct()
                .reduce((first, second) -> first + " " + second)
                .orElse("Please correct the highlighted fields.");
    }
}
