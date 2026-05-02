package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.service.CourseService;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.findAllCourses());
        return "courses";
    }

    @GetMapping("/courses/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("formTitle", "Add Course");
        model.addAttribute("submitAction", "/courses");
        model.addAttribute("submitLabel", "Create Course");
        return "course-form";
    }

    @PostMapping("/courses")
    public String createCourse(@Valid @ModelAttribute("course") Course course,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Add Course");
            model.addAttribute("submitAction", "/courses");
            model.addAttribute("submitLabel", "Create Course");
            model.addAttribute("validationErrors", extractErrors(bindingResult));
            return "course-form";
        }

        try {
            courseService.saveCourse(course);
            redirectAttributes.addFlashAttribute("successMessage", "Course saved successfully.");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("errorMessage", "Course code must be unique.");
            model.addAttribute("formTitle", "Add Course");
            model.addAttribute("submitAction", "/courses");
            model.addAttribute("submitLabel", "Create Course");
            return "course-form";
        }
    }

    @GetMapping("/courses/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.findCourseById(id));
        model.addAttribute("formTitle", "Edit Course");
        model.addAttribute("submitAction", "/courses/" + id);
        model.addAttribute("submitLabel", "Update Course");
        return "course-form";
    }

    @PostMapping("/courses/{id}")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("course") Course course,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Edit Course");
            model.addAttribute("submitAction", "/courses/" + id);
            model.addAttribute("submitLabel", "Update Course");
            model.addAttribute("validationErrors", extractErrors(bindingResult));
            return "course-form";
        }

        try {
            course.setId(id);
            courseService.saveCourse(course);
            redirectAttributes.addFlashAttribute("successMessage", "Course updated successfully.");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("errorMessage", "Course code must be unique.");
            model.addAttribute("formTitle", "Edit Course");
            model.addAttribute("submitAction", "/courses/" + id);
            model.addAttribute("submitLabel", "Update Course");
            return "course-form";
        }
    }

    private String extractErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .distinct()
                .reduce((first, second) -> first + " " + second)
                .orElse("Please correct the highlighted fields.");
    }
}
