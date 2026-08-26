package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Ranked similar developer DTO.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SimilarDeveloperDto {
    private DeveloperDto developer;
    private int sharedSkills;
    private int sharedTechnologies;
    private int score;
    private List<String> sharedSkillNames;
    private List<String> sharedTechNames;

    public SimilarDeveloperDto() {}

    public SimilarDeveloperDto(DeveloperDto developer, int sharedSkills, int sharedTechnologies, int score, List<String> sharedSkillNames, List<String> sharedTechNames) {
        this.developer = developer;
        this.sharedSkills = sharedSkills;
        this.sharedTechnologies = sharedTechnologies;
        this.score = score;
        this.sharedSkillNames = sharedSkillNames;
        this.sharedTechNames = sharedTechNames;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private DeveloperDto developer;
        private int sharedSkills;
        private int sharedTechnologies;
        private int score;
        private List<String> sharedSkillNames;
        private List<String> sharedTechNames;

        public Builder developer(DeveloperDto developer) { this.developer = developer; return this; }
        public Builder sharedSkills(int sharedSkills) { this.sharedSkills = sharedSkills; return this; }
        public Builder sharedTechnologies(int sharedTechnologies) { this.sharedTechnologies = sharedTechnologies; return this; }
        public Builder score(int score) { this.score = score; return this; }
        public Builder sharedSkillNames(List<String> sharedSkillNames) { this.sharedSkillNames = sharedSkillNames; return this; }
        public Builder sharedTechNames(List<String> sharedTechNames) { this.sharedTechNames = sharedTechNames; return this; }

        public SimilarDeveloperDto build() {
            return new SimilarDeveloperDto(developer, sharedSkills, sharedTechnologies, score, sharedSkillNames, sharedTechNames);
        }
    }

    public DeveloperDto getDeveloper() { return developer; }
    public void setDeveloper(DeveloperDto developer) { this.developer = developer; }
    public int getSharedSkills() { return sharedSkills; }
    public void setSharedSkills(int sharedSkills) { this.sharedSkills = sharedSkills; }
    public int getSharedTechnologies() { return sharedTechnologies; }
    public void setSharedTechnologies(int sharedTechnologies) { this.sharedTechnologies = sharedTechnologies; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public List<String> getSharedSkillNames() { return sharedSkillNames; }
    public void setSharedSkillNames(List<String> sharedSkillNames) { this.sharedSkillNames = sharedSkillNames; }
    public List<String> getSharedTechNames() { return sharedTechNames; }
    public void setSharedTechNames(List<String> sharedTechNames) { this.sharedTechNames = sharedTechNames; }
}
