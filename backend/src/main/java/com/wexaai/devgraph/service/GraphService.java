package com.wexaai.devgraph.service;

import com.wexaai.devgraph.dto.*;
import com.wexaai.devgraph.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GraphService {

    private static final Logger log = LoggerFactory.getLogger(GraphService.class);

    private final GraphRepository graphRepository;
    private final SkillRepository skillRepository;
    private final TechnologyRepository technologyRepository;

    public GraphService(GraphRepository graphRepository, SkillRepository skillRepository, TechnologyRepository technologyRepository) {
        this.graphRepository = graphRepository;
        this.skillRepository = skillRepository;
        this.technologyRepository = technologyRepository;
    }

    public boolean isDatabaseHealthy() {
        return graphRepository.isHealthy();
    }

    /**
     * Assembles the full dashboard statistics in 4 repository calls.
     * Ordering: counts first (fast), then top lists (aggregated queries).
     */
    public DashboardStatsDto getDashboardStats() {
        log.debug("Building dashboard stats");

        // 1. Node counts
        var counts = graphRepository.getDashboardCounts();
        long totalRels = graphRepository.getTotalRelationships();

        // 2. Top skills and technologies for widgets
        List<SkillDto> topSkills = skillRepository.findTopSkills(8);
        List<TechnologyDto> topTechs = technologyRepository.findTopTechnologies(8);

        // 3. Most connected developers
        List<DeveloperDto> mostConnected = graphRepository.getMostConnectedDevelopers(5);

        String dbStatus = graphRepository.isHealthy() ? "CONNECTED" : "DEGRADED";

        return DashboardStatsDto.builder()
                .totalDevelopers(counts.getOrDefault("developers", 0L))
                .totalSkills(counts.getOrDefault("skills", 0L))
                .totalProjects(counts.getOrDefault("projects", 0L))
                .totalTechnologies(counts.getOrDefault("technologies", 0L))
                .totalCompanies(counts.getOrDefault("companies", 0L))
                .totalRelationships(totalRels)
                .topSkills(topSkills)
                .topTechnologies(topTechs)
                .mostConnectedDevelopers(mostConnected)
                .dbStatus(dbStatus)
                .build();
    }

    public GraphDataDto getDeveloperGraph(String developerId) {
        log.debug("Building graph data for developer: {}", developerId);
        return graphRepository.buildDeveloperGraph(developerId);
    }

    public List<SearchResultDto> globalSearch(String query) {
        if (query == null || query.isBlank()) return List.of();
        return graphRepository.globalSearch(query.trim());
    }

    public AwkwardQueryResultDto runAwkwardQuery(String developerName) {
        log.debug("Running relationally-awkward query for: {}", developerName);
        return graphRepository.runAwkwardQuery(developerName);
    }
}
