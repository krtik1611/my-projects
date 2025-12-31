package com.example.user.controller;

import com.example.user.model.User;
import com.example.user.reposiotry.DeptRepository;
import com.example.user.reposiotry.UserRepository;
import com.example.user.model.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private DeptRepository deptRepo;

    // 1. ADD USER
    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userRepo.save(user);
    }

    // 2. GET ALL USERS
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // 3. UPDATE USER
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User details) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(details.getName());
        user.setEmail(details.getEmail());
        return userRepo.save(user);
    }

    // 4. DELETE USER
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);
        return "User " + id + " deleted successfully.";
    }

    // 5. ADD DEPARTMENT
    @PostMapping("/depts")
    public Department createDept(@RequestBody Department dept) {
        return deptRepo.save(dept);
    }

    // 6. TASK: ASSIGN USER TO DEPARTMENT (The two-table task)
    @PutMapping("/users/{userId}/assign/{deptId}")
    public User assignUserToDept(@PathVariable Long userId, @PathVariable Long deptId) {
        User user = userRepo.findById(userId).orElseThrow();
        Department dept = deptRepo.findById(deptId).orElseThrow();
        
        user.setDepartment(dept); 
        return userRepo.save(user); 
    }
}