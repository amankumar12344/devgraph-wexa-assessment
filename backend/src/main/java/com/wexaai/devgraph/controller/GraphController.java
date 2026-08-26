package com.wexaai.devgraph.controller;

import com.wexaai.devgraph.dto.*;
import com.wexaai.devgraph.service.GraphService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Graph controller — exposes dashboard, search, and showcase queries.
 */
@RestController
@RequestMapping("/api")
public class GraphController {

    private final GraphService graphService;

    public GraphController(GraphService graphService) {
        this.graphService = graphService;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        boolean healthy = graphService.isDatabaseHealthy();
        return ResponseEntity
                .status(healthy ? 200 : 503)
                .body(Map.of(
                        "status", healthy ? "UP" : "DOWN",
                        "database", healthy ? "CONNECTED" : "UNAVAILABLE",
                        "service", "DevGraph API"
                ));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsDto> getDashboard() {
        return ResponseEntity.ok(graphService.getDashboardStats());
    }

    @GetMapping("/graph/search")
    public ResponseEntity<List<SearchResultDto>> globalSearch(
            @RequestParam(required = false, defaultValue = "") String query) {
        return ResponseEntity.ok(graphService.globalSearch(query));
    }

    @GetMapping("/graph/awkward-query")
    public ResponseEntity<AwkwardQueryResultDto> awkwardQuery(
            @RequestParam String name) {
        return ResponseEntity.ok(graphService.runAwkwardQuery(name));
    }
}
