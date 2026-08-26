package com.wexaai.devgraph.controller;

import com.wexaai.devgraph.service.SeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Seed controller — exposes POST /api/seed for populating the database.
 */
@RestController
@RequestMapping("/api")
public class SeedController {

    private final SeedService seedService;

    public SeedController(SeedService seedService) {
        this.seedService = seedService;
    }

    @PostMapping("/seed")
    public ResponseEntity<Map<String, Object>> seed() {
        Map<String, Object> result = seedService.seedDatabase();
        int status = "SUCCESS".equals(result.get("status")) ? 200 : 207;
        return ResponseEntity.status(status).body(result);
    }
}
