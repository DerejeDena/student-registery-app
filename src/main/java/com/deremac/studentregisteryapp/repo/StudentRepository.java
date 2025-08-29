package com.deremac.studentregisteryapp.repo;

import com.deremac.studentregisteryapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    List<Student> findByLastNameContainingIgnoreCase(String lastName);
    boolean existsByEmail(String email);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.courses WHERE s.studentId = :id")
    Optional<Student> findByIdWithCourses(@Param("id") Long id);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.courses")
    List<Student> findAllWithCourses();

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.courseId = :courseId")
    List<Student> findByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT COUNT(c) FROM Course c JOIN c.students s WHERE s.studentId = :studentId")
    Long countCoursesByStudentId(@Param("studentId") Long studentId);
}
