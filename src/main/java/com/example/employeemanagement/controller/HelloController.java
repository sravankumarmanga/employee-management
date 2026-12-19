package com.example.employeemanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Employee Management API is running!";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello! Your first Spring Boot application is working.";
    }

    @GetMapping("/api/status")
    public ApiStatus status() {
        return new ApiStatus("UP", "employee-management");
    }

    public record ApiStatus(String status, String application) {
    }
}
