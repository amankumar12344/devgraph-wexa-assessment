package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Dashboard statistics DTO — powers the main dashboard view.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DashboardStatsDto {
    private long totalDevelopers;
    private long totalSkills;
    private long totalProjects;
    private long totalTechnologies;
    private long totalCompanies;
    private long totalRelationships;
    private List<SkillDto> topSkills;
    private List<TechnologyDto> topTechnologies;
    private List<DeveloperDto> mostConnectedDevelopers;
    private String dbStatus;

    public DashboardStatsDto() {}

    public DashboardStatsDto(long totalDevelopers, long totalSkills, long totalProjects, long totalTechnologies, long totalCompanies, long totalRelationships, List<SkillDto> topSkills, List<TechnologyDto> topTechnologies, List<DeveloperDto> mostConnectedDevelopers, String dbStatus) {
        this.totalDevelopers = totalDevelopers;
        this.totalSkills = totalSkills;
        this.totalProjects = totalProjects;
        this.totalTechnologies = totalTechnologies;
        this.totalCompanies = totalCompanies;
        this.totalRelationships = totalRelationships;
        this.topSkills = topSkills;
        this.topTechnologies = topTechnologies;
        this.mostConnectedDevelopers = mostConnectedDevelopers;
        this.dbStatus = dbStatus;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private long totalDevelopers;
        private long totalSkills;
        private long totalProjects;
        private long totalTechnologies;
        private long totalCompanies;
        private long totalRelationships;
        private List<SkillDto> topSkills;
        private List<TechnologyDto> topTechnologies;
        private List<DeveloperDto> mostConnectedDevelopers;
        private String dbStatus;

        public Builder totalDevelopers(long totalDevelopers) { this.totalDevelopers = totalDevelopers; return this; }
        public Builder totalSkills(long totalSkills) { this.totalSkills = totalSkills; return this; }
        public Builder totalProjects(long totalProjects) { this.totalProjects = totalProjects; return this; }
        public Builder totalTechnologies(long totalTechnologies) { this.totalTechnologies = totalTechnologies; return this; }
        public Builder totalCompanies(long totalCompanies) { this.totalCompanies = totalCompanies; return this; }
        public Builder totalRelationships(long totalRelationships) { this.totalRelationships = totalRelationships; return this; }
        public Builder topSkills(List<SkillDto> topSkills) { this.topSkills = topSkills; return this; }
        public Builder topTechnologies(List<TechnologyDto> topTechnologies) { this.topTechnologies = topTechnologies; return this; }
        public Builder mostConnectedDevelopers(List<DeveloperDto> mostConnectedDevelopers) { this.mostConnectedDevelopers = mostConnectedDevelopers; return this; }
        public Builder dbStatus(String dbStatus) { this.dbStatus = dbStatus; return this; }

        public DashboardStatsDto build() {
            return new DashboardStatsDto(totalDevelopers, totalSkills, totalProjects, totalTechnologies, totalCompanies, totalRelationships, topSkills, topTechnologies, mostConnectedDevelopers, dbStatus);
        }
    }

    public long getTotalDevelopers() { return totalDevelopers; }
    public void setTotalDevelopers(long totalDevelopers) { this.totalDevelopers = totalDevelopers; }
    public long getTotalSkills() { return totalSkills; }
    public void setTotalSkills(long totalSkills) { this.totalSkills = totalSkills; }
    public long getTotalProjects() { return totalProjects; }
    public void setTotalProjects(long totalProjects) { this.totalProjects = totalProjects; }
    public long getTotalTechnologies() { return totalTechnologies; }
    public void setTotalTechnologies(long totalTechnologies) { this.totalTechnologies = totalTechnologies; }
    public long getTotalCompanies() { return totalCompanies; }
    public void setTotalCompanies(long totalCompanies) { this.totalCompanies = totalCompanies; }
    public long getTotalRelationships() { return totalRelationships; }
    public void setTotalRelationships(long totalRelationships) { this.totalRelationships = totalRelationships; }
    public List<SkillDto> getTopSkills() { return topSkills; }
    public void setTopSkills(List<SkillDto> topSkills) { this.topSkills = topSkills; }
    public List<TechnologyDto> getTopTechnologies() { return topTechnologies; }
    public void setTopTechnologies(List<TechnologyDto> topTechnologies) { this.topTechnologies = topTechnologies; }
    public List<DeveloperDto> getMostConnectedDevelopers() { return mostConnectedDevelopers; }
    public void setMostConnectedDevelopers(List<DeveloperDto> mostConnectedDevelopers) { this.mostConnectedDevelopers = mostConnectedDevelopers; }
    public String getDbStatus() { return dbStatus; }
    public void setDbStatus(String dbStatus) { this.dbStatus = dbStatus; }
}
