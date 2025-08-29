package com.deremac.studentregisteryapp.service;

import com.deremac.studentregisteryapp.entity.Course;
import com.deremac.studentregisteryapp.repo.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getAllCoursesWithStudents() {
        return courseRepository.findAllWithStudents();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Optional<Course> getCourseByIdWithStudents(Long id) {
        return courseRepository.findByIdWithStudents(id);
    }

    public void saveCourse(Course course) {
        courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public Optional<Course> getCourseByCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode);
    }

    public boolean courseCodeExists(String courseCode) {
        return courseRepository.findByCourseCode(courseCode).isPresent();
    }

    public List<Course> searchCoursesByName(String courseName) {
        return courseRepository.findByCourseNameContainingIgnoreCase(courseName);
    }

    public List<Course> getCoursesNotEnrolledByStudent(Long studentId) {
        return courseRepository.findCoursesNotEnrolledByStudent(studentId);
    }

    public Long getStudentCountByCourseId(Long courseId) {
        return courseRepository.countStudentsByCourseId(courseId);
    }
}
