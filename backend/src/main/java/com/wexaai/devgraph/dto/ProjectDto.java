package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProjectDto {
    private String id;
    private String name;
    private String description;
    private String domain;
    private String status;
    private int year;
    private List<TechnologyDto> technologies;
    private List<SkillDto> requiredSkills;
    private int developerCount;

    public ProjectDto() {}

    public ProjectDto(String id, String name, String description, String domain, String status, int year, List<TechnologyDto> technologies, List<SkillDto> requiredSkills, int developerCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.domain = domain;
        this.status = status;
        this.year = year;
        this.technologies = technologies;
        this.requiredSkills = requiredSkills;
        this.developerCount = developerCount;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String name;
        private String description;
        private String domain;
        private String status;
        private int year;
        private List<TechnologyDto> technologies;
        private List<SkillDto> requiredSkills;
        private int developerCount;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder domain(String domain) { this.domain = domain; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder year(int year) { this.year = year; return this; }
        public Builder technologies(List<TechnologyDto> technologies) { this.technologies = technologies; return this; }
        public Builder requiredSkills(List<SkillDto> requiredSkills) { this.requiredSkills = requiredSkills; return this; }
        public Builder developerCount(int developerCount) { this.developerCount = developerCount; return this; }

        public ProjectDto build() {
            return new ProjectDto(id, name, description, domain, status, year, technologies, requiredSkills, developerCount);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public List<TechnologyDto> getTechnologies() { return technologies; }
    public void setTechnologies(List<TechnologyDto> technologies) { this.technologies = technologies; }
    public List<SkillDto> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<SkillDto> requiredSkills) { this.requiredSkills = requiredSkills; }
    public int getDeveloperCount() { return developerCount; }
    public void setDeveloperCount(int developerCount) { this.developerCount = developerCount; }
}
