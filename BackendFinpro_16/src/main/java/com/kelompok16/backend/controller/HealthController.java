package com.kelompok16.backend.controller;

import com.kelompok16.backend.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    /**
     * Health check endpoint
     * GET /api/health
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Map<String, Object>>> healthCheck() {
        Map<String, Object> healthInfo = new HashMap<>();
        healthInfo.put("status", "UP");
        healthInfo.put("service", "PvZ Backend API");
        healthInfo.put("version", "1.0.0");
        healthInfo.put("timestamp", LocalDateTime.now().toString());
        
        return ResponseEntity.ok(ApiResponse.success("Service is healthy", healthInfo));
    }

    /**
     * Root endpoint
     * GET /api
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, String>>> root() {
        Map<String, String> info = new HashMap<>();
        info.put("service", "PvZ Backend API");
        info.put("version", "1.0.0");
        info.put("documentation", "Use /api/health for health check");
        
        return ResponseEntity.ok(ApiResponse.success("Welcome to PvZ Backend API", info));
    }
}
