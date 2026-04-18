package com.careercompass.ai.controller;

import com.careercompass.ai.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/stats")
    public ResponseEntity<Object> getStats() {
        return ResponseEntity.ok(adminService.getAdminStats());
    }

    @GetMapping("/results")
    public ResponseEntity<Object> getAllResults() {
        return ResponseEntity.ok(adminService.getAllResults());
    }
}
