package com.office_entry.controller;

import java.awt.PageAttributes.MediaType;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.office_entry.entity.Employee;
import com.office_entry.repository.EmployeeRepository;
import com.office_entry.service.EmployeeService;


import org.springframework.http.ResponseEntity;
//import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepo;

    public EmployeeController(EmployeeService employeeService, EmployeeRepository employeeRepo) {
        this.employeeService = employeeService;
        this.employeeRepo = employeeRepo;
    }

    // 1️⃣ Register or Create Employee
    @PostMapping("/register")
    public ResponseEntity<Employee> registerEmployee(
            @RequestParam String employeeId,
            @RequestParam String name,
            @RequestParam String phoneNumber,
            @RequestParam String photoPath
    ) {
        Employee e = new Employee();
        e.setEmployeeId(employeeId);
        e.setName(name);
        e.setPhoneNumber(phoneNumber);
        e.setPhotoPath(photoPath);
        Employee saved = employeeService.register(e);
        return ResponseEntity.ok(saved);
    }

    // 2️⃣ Get Employee by Employee ID
    @GetMapping("/{employeeId}")
    public ResponseEntity<Employee> getEmployeeByEmpId(@PathVariable String employeeId) {
        Optional<Employee> optional = employeeRepo.findByEmployeeId(employeeId);
        return optional.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
	
}
