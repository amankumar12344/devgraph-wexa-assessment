package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Full Developer profile DTO — used for the /profile endpoint.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeveloperProfileDto {

    private DeveloperDto developer;
    private List<SkillWithProficiencyDto> skills;
    private List<ProjectWithRoleDto> projects;
    private List<CompanyWithTenureDto> companies;
    private List<DiscoveredSkillDto> discoveredSkills;
    private int skillCount;
    private int projectCount;
    private int companyCount;

    public DeveloperProfileDto() {}

    public DeveloperProfileDto(DeveloperDto developer, List<SkillWithProficiencyDto> skills, List<ProjectWithRoleDto> projects, List<CompanyWithTenureDto> companies, List<DiscoveredSkillDto> discoveredSkills, int skillCount, int projectCount, int companyCount) {
        this.developer = developer;
        this.skills = skills;
        this.projects = projects;
        this.companies = companies;
        this.discoveredSkills = discoveredSkills;
        this.skillCount = skillCount;
        this.projectCount = projectCount;
        this.companyCount = companyCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private DeveloperDto developer;
        private List<SkillWithProficiencyDto> skills;
        private List<ProjectWithRoleDto> projects;
        private List<CompanyWithTenureDto> companies;
        private List<DiscoveredSkillDto> discoveredSkills;
        private int skillCount;
        private int projectCount;
        private int companyCount;

        public Builder developer(DeveloperDto developer) { this.developer = developer; return this; }
        public Builder skills(List<SkillWithProficiencyDto> skills) { this.skills = skills; return this; }
        public Builder projects(List<ProjectWithRoleDto> projects) { this.projects = projects; return this; }
        public Builder companies(List<CompanyWithTenureDto> companies) { this.companies = companies; return this; }
        public Builder discoveredSkills(List<DiscoveredSkillDto> discoveredSkills) { this.discoveredSkills = discoveredSkills; return this; }
        public Builder skillCount(int skillCount) { this.skillCount = skillCount; return this; }
        public Builder projectCount(int projectCount) { this.projectCount = projectCount; return this; }
        public Builder companyCount(int companyCount) { this.companyCount = companyCount; return this; }

        public DeveloperProfileDto build() {
            return new DeveloperProfileDto(developer, skills, projects, companies, discoveredSkills, skillCount, projectCount, companyCount);
        }
    }

    public DeveloperDto getDeveloper() { return developer; }
    public void setDeveloper(DeveloperDto developer) { this.developer = developer; }
    public List<SkillWithProficiencyDto> getSkills() { return skills; }
    public void setSkills(List<SkillWithProficiencyDto> skills) { this.skills = skills; }
    public List<ProjectWithRoleDto> getProjects() { return projects; }
    public void setProjects(List<ProjectWithRoleDto> projects) { this.projects = projects; }
    public List<CompanyWithTenureDto> getCompanies() { return companies; }
    public void setCompanies(List<CompanyWithTenureDto> companies) { this.companies = companies; }
    public List<DiscoveredSkillDto> getDiscoveredSkills() { return discoveredSkills; }
    public void setDiscoveredSkills(List<DiscoveredSkillDto> discoveredSkills) { this.discoveredSkills = discoveredSkills; }
    public int getSkillCount() { return skillCount; }
    public void setSkillCount(int skillCount) { this.skillCount = skillCount; }
    public int getProjectCount() { return projectCount; }
    public void setProjectCount(int projectCount) { this.projectCount = projectCount; }
    public int getCompanyCount() { return companyCount; }
    public void setCompanyCount(int companyCount) { this.companyCount = companyCount; }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class SkillWithProficiencyDto {
        private String id;
        private String name;
        private String category;
        private String level;
        private int proficiency;
        private int yearsUsed;
        private int endorsements;

        public SkillWithProficiencyDto() {}
        public SkillWithProficiencyDto(String id, String name, String category, String level, int proficiency, int yearsUsed, int endorsements) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.level = level;
            this.proficiency = proficiency;
            this.yearsUsed = yearsUsed;
            this.endorsements = endorsements;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String id;
            private String name;
            private String category;
            private String level;
            private int proficiency;
            private int yearsUsed;
            private int endorsements;

            public Builder id(String id) { this.id = id; return this; }
            public Builder name(String name) { this.name = name; return this; }
            public Builder category(String category) { this.category = category; return this; }
            public Builder level(String level) { this.level = level; return this; }
            public Builder proficiency(int proficiency) { this.proficiency = proficiency; return this; }
            public Builder yearsUsed(int yearsUsed) { this.yearsUsed = yearsUsed; return this; }
            public Builder endorsements(int endorsements) { this.endorsements = endorsements; return this; }

            public SkillWithProficiencyDto build() {
                return new SkillWithProficiencyDto(id, name, category, level, proficiency, yearsUsed, endorsements);
            }
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public String getLevel() { return level; }
        public void setLevel(String level) { this.level = level; }
        public int getProficiency() { return proficiency; }
        public void setProficiency(int proficiency) { this.proficiency = proficiency; }
        public int getYearsUsed() { return yearsUsed; }
        public void setYearsUsed(int yearsUsed) { this.yearsUsed = yearsUsed; }
        public int getEndorsements() { return endorsements; }
        public void setEndorsements(int endorsements) { this.endorsements = endorsements; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ProjectWithRoleDto {
        private String id;
        private String name;
        private String description;
        private String domain;
        private String status;
        private int year;
        private String role;
        private String contribution;

        public ProjectWithRoleDto() {}
        public ProjectWithRoleDto(String id, String name, String description, String domain, String status, int year, String role, String contribution) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.domain = domain;
            this.status = status;
            this.year = year;
            this.role = role;
            this.contribution = contribution;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String id;
            private String name;
            private String description;
            private String domain;
            private String status;
            private int year;
            private String role;
            private String contribution;

            public Builder id(String id) { this.id = id; return this; }
            public Builder name(String name) { this.name = name; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder domain(String domain) { this.domain = domain; return this; }
            public Builder status(String status) { this.status = status; return this; }
            public Builder year(int year) { this.year = year; return this; }
            public Builder role(String role) { this.role = role; return this; }
            public Builder contribution(String contribution) { this.contribution = contribution; return this; }

            public ProjectWithRoleDto build() {
                return new ProjectWithRoleDto(id, name, description, domain, status, year, role, contribution);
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
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public String getContribution() { return contribution; }
        public void setContribution(String contribution) { this.contribution = contribution; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class CompanyWithTenureDto {
        private String id;
        private String name;
        private String industry;
        private String location;
        private String size;
        private int startYear;
        private Integer endYear;
        private String employmentType;

        public CompanyWithTenureDto() {}
        public CompanyWithTenureDto(String id, String name, String industry, String location, String size, int startYear, Integer endYear, String employmentType) {
            this.id = id;
            this.name = name;
            this.industry = industry;
            this.location = location;
            this.size = size;
            this.startYear = startYear;
            this.endYear = endYear;
            this.employmentType = employmentType;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String id;
            private String name;
            private String industry;
            private String location;
            private String size;
            private int startYear;
            private Integer endYear;
            private String employmentType;

            public Builder id(String id) { this.id = id; return this; }
            public Builder name(String name) { this.name = name; return this; }
            public Builder industry(String industry) { this.industry = industry; return this; }
            public Builder location(String location) { this.location = location; return this; }
            public Builder size(String size) { this.size = size; return this; }
            public Builder startYear(int startYear) { this.startYear = startYear; return this; }
            public Builder endYear(Integer endYear) { this.endYear = endYear; return this; }
            public Builder employmentType(String employmentType) { this.employmentType = employmentType; return this; }

            public CompanyWithTenureDto build() {
                return new CompanyWithTenureDto(id, name, industry, location, size, startYear, endYear, employmentType);
            }
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getIndustry() { return industry; }
        public void setIndustry(String industry) { this.industry = industry; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public String getSize() { return size; }
        public void setSize(String size) { this.size = size; }
        public int getStartYear() { return startYear; }
        public void setStartYear(int startYear) { this.startYear = startYear; }
        public Integer getEndYear() { return endYear; }
        public void setEndYear(Integer endYear) { this.endYear = endYear; }
        public String getEmploymentType() { return employmentType; }
        public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class DiscoveredSkillDto {
        private String skillId;
        private String skillName;
        private String category;
        private String discoveredViaProject;

        public DiscoveredSkillDto() {}
        public DiscoveredSkillDto(String skillId, String skillName, String category, String discoveredViaProject) {
            this.skillId = skillId;
            this.skillName = skillName;
            this.category = category;
            this.discoveredViaProject = discoveredViaProject;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String skillId;
            private String skillName;
            private String category;
            private String discoveredViaProject;

            public Builder skillId(String skillId) { this.skillId = skillId; return this; }
            public Builder skillName(String skillName) { this.skillName = skillName; return this; }
            public Builder category(String category) { this.category = category; return this; }
            public Builder discoveredViaProject(String discoveredViaProject) { this.discoveredViaProject = discoveredViaProject; return this; }

            public DiscoveredSkillDto build() {
                return new DiscoveredSkillDto(skillId, skillName, category, discoveredViaProject);
            }
        }

        public String getSkillId() { return skillId; }
        public void setSkillId(String skillId) { this.skillId = skillId; }
        public String getSkillName() { return skillName; }
        public void setSkillName(String skillName) { this.skillName = skillName; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public String getDiscoveredViaProject() { return discoveredViaProject; }
        public void setDiscoveredViaProject(String discoveredViaProject) { this.discoveredViaProject = discoveredViaProject; }
    }
}
