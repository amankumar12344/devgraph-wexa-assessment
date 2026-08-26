package com.wexaai.devgraph.controller;

import com.wexaai.devgraph.dto.*;
import com.wexaai.devgraph.service.DeveloperService;
import com.wexaai.devgraph.service.GraphService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Developer REST controller — HTTP concerns only.
 *
 * Interview note: Controllers are deliberately thin:
 * - Parse and validate HTTP input
 * - Delegate to service layer
 * - Return appropriate HTTP status codes
 * - Never contain business logic or Cypher
 */
@RestController
@RequestMapping("/api/developers")
@Validated
public class DeveloperController {

    private final DeveloperService developerService;
    private final GraphService graphService;

    public DeveloperController(DeveloperService developerService, GraphService graphService) {
        this.developerService = developerService;
        this.graphService = graphService;
    }

    @GetMapping
    public ResponseEntity<List<DeveloperDto>> getAllDevelopers(
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) String technology,
            @RequestParam(required = false) String query) {

        if (query != null && !query.isBlank()) {
            return ResponseEntity.ok(developerService.searchDevelopers(query));
        }
        if (skill != null && !skill.isBlank()) {
            return ResponseEntity.ok(developerService.filterBySkill(skill));
        }
        if (technology != null && !technology.isBlank()) {
            return ResponseEntity.ok(developerService.filterByTechnology(technology));
        }
        return ResponseEntity.ok(developerService.getAllDevelopers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperDto> getDeveloper(@PathVariable String id) {
        return ResponseEntity.ok(developerService.getDeveloperById(id));
    }

    @GetMapping("/{id}/profile")
    public ResponseEntity<DeveloperProfileDto> getFullProfile(@PathVariable String id) {
        return ResponseEntity.ok(developerService.getFullProfile(id));
    }

    @GetMapping("/{id}/similar")
    public ResponseEntity<List<SimilarDeveloperDto>> getSimilarDevelopers(
            @PathVariable String id,
            @RequestParam(defaultValue = "10") @Min(1) @Max(50) int limit) {
        return ResponseEntity.ok(developerService.getSimilarDevelopers(id, limit));
    }

    @GetMapping("/{id}/collaborators")
    public ResponseEntity<List<DeveloperDto>> getCollaborators(@PathVariable String id) {
        return ResponseEntity.ok(developerService.getCollaborators(id));
    }

    @GetMapping("/{id}/graph")
    public ResponseEntity<GraphDataDto> getDeveloperGraph(@PathVariable String id) {
        return ResponseEntity.ok(graphService.getDeveloperGraph(id));
    }
}
