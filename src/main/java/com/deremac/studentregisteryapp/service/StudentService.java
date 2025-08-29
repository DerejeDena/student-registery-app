package com.deremac.studentregisteryapp.service;

import com.deremac.studentregisteryapp.entity.Course;
import com.deremac.studentregisteryapp.entity.Student;
import com.deremac.studentregisteryapp.pojo.StudentPojo;
import com.deremac.studentregisteryapp.repo.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAllWithCourses();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByIdWithCourses(Long id) {
        return studentRepository.findByIdWithCourses(id);
    }

    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    @Transactional
    public void updateStudent(Student student) {
        Student existingStudent = studentRepository.findById(student.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
       // existingStudent.setEmail(student.getEmail());
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setCourses(student.getCourses());
        existingStudent.setCourseId(existingStudent.getCourseId());
        studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    public List<Student> searchStudentsByLastName(String lastName) {
        return studentRepository.findByLastNameContainingIgnoreCase(lastName);
    }

    public List<Student> getStudentsByCourseId(Long courseId) {
        return studentRepository.findByCourseId(courseId);
    }

    public Long getCourseCountByStudentId(Long studentId) {
        return studentRepository.countCoursesByStudentId(studentId);
    }
}
