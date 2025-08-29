package com.deremac.studentregisteryapp.entity;

import com.deremac.studentregisteryapp.pojo.StudentPojo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    @NotNull(message = "First Name is required")
    private String firstName;
    @NotNull(message = "Last Name is required")
    private String lastName;
    @NotNull(message = "Email is required")
    private String email;
    private String phone;
    @NotNull(message = "Date of Birth is required")
    private LocalDate dateOfBirth;
    private LocalDate registrationDate;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    private Long courseId;

    public Student() {}

    public Student(StudentPojo studentPojo) {
        this.firstName = studentPojo.getFirstName();
        this.lastName = studentPojo.getLastName();
        this.email = studentPojo.getEmail();
        this.phone = studentPojo.getPhone();
        this.dateOfBirth = studentPojo.getDateOfBirth();
        this.registrationDate = studentPojo.getRegistrationDate();
        this.createdAt = studentPojo.getCreatedAt();
        this.updatedAt = studentPojo.getUpdatedAt();
        this.courseId = studentPojo.getCourseId();
    }

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    @NotEmpty(message = "At least one course is required")
    private Set<Course> courses = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        this.registrationDate = LocalDate.now();
        this.courseId = courses.iterator().next().getCourseId();
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", registrationDate=" + registrationDate +
                '}';
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(studentId, email);
    }
}
