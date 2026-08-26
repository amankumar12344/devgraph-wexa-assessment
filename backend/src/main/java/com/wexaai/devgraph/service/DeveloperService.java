package com.wexaai.devgraph.service;

import com.wexaai.devgraph.dto.*;
import com.wexaai.devgraph.exception.ResourceNotFoundException;
import com.wexaai.devgraph.repository.DeveloperRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Developer service — contains business logic that sits above repository calls.
 *
 * Interview note: Services are the correct layer to:
 * - Merge data from multiple repository calls when needed
 * - Apply business rules (e.g., minimum similarity score threshold)
 * - Validate that a resource exists before performing operations
 * - Log business-relevant events (not low-level DB events)
 *
 * Services do NOT contain Cypher. They delegate to repositories.
 */
@Service
public class DeveloperService {

    private static final Logger log = LoggerFactory.getLogger(DeveloperService.class);
    private final DeveloperRepository developerRepository;

    public DeveloperService(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    public List<DeveloperDto> getAllDevelopers() {
        log.debug("Fetching all developers");
        return developerRepository.findAll();
    }

    public List<DeveloperDto> searchDevelopers(String query) {
        log.debug("Searching developers with query: '{}'", query);
        if (query == null || query.isBlank()) {
            return getAllDevelopers();
        }
        return developerRepository.search(query.trim());
    }

    public List<DeveloperDto> filterBySkill(String skillName) {
        log.debug("Filtering developers by skill: '{}'", skillName);
        return developerRepository.findBySkill(skillName);
    }

    public List<DeveloperDto> filterByTechnology(String techName) {
        log.debug("Filtering developers by technology: '{}'", techName);
        return developerRepository.findByTechnology(techName);
    }

    public DeveloperDto getDeveloperById(String id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Developer", id));
    }

    /**
     * Returns full profile enriched with discovered skills (skill gap analysis).
     * Two repository calls are made here — the profile and the gap analysis.
     * Both are lightweight queries and could be parallelised if latency becomes an issue.
     */
    public DeveloperProfileDto getFullProfile(String id) {
        log.debug("Fetching full profile for developer: {}", id);
        DeveloperProfileDto profile = developerRepository.findFullProfile(id)
                .orElseThrow(() -> new ResourceNotFoundException("Developer", id));

        // Enrich with discovered skills (2-hop gap analysis)
        List<DeveloperProfileDto.DiscoveredSkillDto> discovered =
                developerRepository.findDiscoveredSkills(id);
        profile.setDiscoveredSkills(discovered);

        log.debug("Profile for {} → {} skills, {} projects, {} companies, {} discovered gaps",
                id, profile.getSkillCount(), profile.getProjectCount(),
                profile.getCompanyCount(), discovered.size());
        return profile;
    }

    /**
     * Returns ranked similar developers with a minimum score threshold.
     *
     * Business rule: only return candidates with score >= 1 (at least
     * 1 shared skill or 1 shared technology). Pure strangers are excluded.
     */
    public List<SimilarDeveloperDto> getSimilarDevelopers(String id, int limit) {
        log.debug("Finding similar developers for: {}", id);
        // Ensure the developer exists first
        getDeveloperById(id);

        return developerRepository.findSimilarDevelopers(id, limit)
                .stream()
                .filter(dto -> dto.getScore() >= 1)
                .toList();
    }

    public List<DeveloperDto> getCollaborators(String id) {
        getDeveloperById(id); // existence check
        return developerRepository.findCollaborators(id);
    }
}
