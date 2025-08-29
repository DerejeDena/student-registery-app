package com.deremac.studentregisteryapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity

@Table(name = "users",schema = "student_registry_db")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String email;
    private String phone;
    private String password;
}
