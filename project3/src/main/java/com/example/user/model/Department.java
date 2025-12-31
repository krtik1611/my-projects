package com.example.user.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Data
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String deptName;

    @OneToMany(mappedBy = "department")
    @JsonManagedReference // Prevents infinite loops in JSON
    private List<User> users;
}