package com.deremac.studentregisteryapp.controller;


import com.deremac.studentregisteryapp.entity.Course;
import com.deremac.studentregisteryapp.entity.Student;
import com.deremac.studentregisteryapp.pojo.StudentPojo;
import com.deremac.studentregisteryapp.service.CourseService;
import com.deremac.studentregisteryapp.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        List<Course> course = courseService.getAllCourses();
        model.addAttribute("courses", course);
        model.addAttribute("student", new Student());
        return "student-register";
    }

    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("student") Student student,
                                  BindingResult result, Model model) {
        List<Course> course = courseService.getAllCourses();
        model.addAttribute("courses", course);

        if (result.hasErrors()) {
            return "student-register";
        }

        if (studentService.emailExists(student.getEmail())) {
            model.addAttribute("error", "Email already exists");
            return "student-register";
        }
        studentService.saveStudent(student);
        return "redirect:/students/list?success";
    }

    @GetMapping("/list")
    public String listStudents(Model model) {
        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        return "student-list";
    }

    @GetMapping("/by-course/{courseId}")
    public String listStudentsByCourse(@PathVariable Long courseId, Model model) {
        List<Student> students = studentService.getStudentsByCourseId(courseId);
        Course course = courseService.getCourseById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course ID"));
        model.addAttribute("students", students);
        model.addAttribute("courseName", course.getCourseName());
        return "student-list-by-course";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        List<Course> course = courseService.getAllCourses();
        Student student = studentService.getStudentById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + id));
        model.addAttribute("student", student);
        model.addAttribute("courses", course);
        return "student-edit";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id, @Valid @ModelAttribute("student") Student student,
                                BindingResult result, Model model) {
        List<Course> course = courseService.getAllCourses();
        model.addAttribute("courses", course);
        student.setStudentId(id);
        if (result.hasErrors()) {
            return "student-edit";
        }

        studentService.updateStudent(student);
        return "redirect:/students/list?updated";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students/list?deleted";
    }

    @GetMapping("/search")
    public String searchStudents(@RequestParam("lastName") String lastName, Model model) {
        List<Student> students = studentService.searchStudentsByLastName(lastName);
        model.addAttribute("students", students);
        model.addAttribute("searchTerm", lastName);
        return "student-list";
    }
}
