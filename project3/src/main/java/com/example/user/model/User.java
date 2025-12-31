package com.example.user.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonBackReference
    private Department department;

    public Object getName() {        
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }

    public void setName(Object name2) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }

    public Object getEmail() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getEmail'");
    }

    public void setEmail(Object email2) {
       
        throw new UnsupportedOperationException("Unimplemented method 'setEmail'");
    }

    public void setDepartment(Department dept) {
       
        throw new UnsupportedOperationException("Unimplemented method 'setDepartment'");
    }
}