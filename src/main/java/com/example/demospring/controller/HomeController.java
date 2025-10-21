package com.example.demospring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/api/info")
    public Map<String, Object> info() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "Spring Boot Security with JWT");
        response.put("version", "1.0.0");
        response.put("status", "Running");
        response.put("port", 8088);
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("POST /api/auth/login", "Đăng nhập");
        
        response.put("endpoints", endpoints);
        
        Map<String, String> sampleAccount = new HashMap<>();
        sampleAccount.put("username", "admin");
        sampleAccount.put("password", "admin123");
        sampleAccount.put("role", "ADMIN");
        
        response.put("testAccount", sampleAccount);
        response.put("documentation", "Xem file README.md để biết thêm chi tiết");
        
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "Application is running");
        return health;
    }
}

