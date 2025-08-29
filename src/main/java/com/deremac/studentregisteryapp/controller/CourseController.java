package com.deremac.studentregisteryapp.controller;



import com.deremac.studentregisteryapp.entity.Course;
import com.deremac.studentregisteryapp.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseService.getAllCoursesWithStudents();
        model.addAttribute("courses", courses);
        return "course-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        return "course-create";
    }

    @PostMapping("/create")
    public String createCourse(@Valid @ModelAttribute("course") Course course,
                               BindingResult result) {

        if (result.hasErrors()) {
            return "course-create";
        }

        if (courseService.courseCodeExists(course.getCourseCode())) {
            result.rejectValue("courseCode", "error.course", "Course code already exists");
            return "course-create";
        }

        courseService.saveCourse(course);
        return "redirect:/courses?success";
    }

    @GetMapping("/{id}")
    public String viewCourse(@PathVariable Long id, Model model) {
        Course course = courseService.getCourseByIdWithStudents(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course ID"));
        model.addAttribute("course", course);
        return "course-view";
    }
}
