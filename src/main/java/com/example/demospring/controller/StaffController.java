package com.example.demospring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getStaffDashboard() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Chào mừng STAFF! Bạn có quyền quản lý.");
        response.put("username", authentication.getName());
        response.put("authorities", authentication.getAuthorities());
        response.put("staffLevel", "MANAGEMENT_ACCESS");
        response.put("timestamp", System.currentTimeMillis());
        
        return ResponseEntity.ok(response);
    }
}

