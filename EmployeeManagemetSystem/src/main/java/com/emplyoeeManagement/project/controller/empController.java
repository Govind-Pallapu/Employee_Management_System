package com.emplyoeeManagement.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emplyoeeManagement.project.entity.User;
import com.emplyoeeManagement.project.service.empService;

@RestController
@RequestMapping("/employee")
public class empController {
	
	private final empService service;

    public empController(empService service) {
        this.service = service;
    }

    // ✅ Add Employee
    @PostMapping("/add")
    public ResponseEntity<User> addEmployee(@RequestBody User user) {
        User savedUser = service.addEmploye(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // ✅ Get All Employees
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllEmployees() {
        return ResponseEntity.ok(service.getEmpList());
    }

    // ✅ Update Employee By ID
    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateEmployee(@PathVariable int id, @RequestBody User user) {

        User updatedUser = service.updateEmp(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // ✅ Delete Employee By ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        String message = service.deleteEmp(id);
        return ResponseEntity.ok(message);
    }


}
