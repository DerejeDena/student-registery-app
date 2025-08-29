package com.deremac.studentregisteryapp.repo;

import com.deremac.studentregisteryapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);
    Optional<Course> findByCourseName(String courseName);
    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.students WHERE c.courseId = :id")
    Optional<Course> findByIdWithStudents(@Param("id") Long id);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.students")
    List<Course> findAllWithStudents();

    @Query("SELECT c FROM Course c WHERE c NOT IN (SELECT c2 FROM Student s JOIN s.courses c2 WHERE s.studentId = :studentId)")
    List<Course> findCoursesNotEnrolledByStudent(@Param("studentId") Long studentId);

    @Query("SELECT COUNT(s) FROM Student s JOIN s.courses c WHERE c.courseId = :courseId")
    Long countStudentsByCourseId(@Param("courseId") Long courseId);
}
