package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Result DTO for the "relationally-awkward" query.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AwkwardQueryResultDto {
    private String targetDeveloper;
    private String queryDescription;
    private String whyGraphIsNatural;
    private List<OverlapResultDto> results;

    public AwkwardQueryResultDto() {}

    public AwkwardQueryResultDto(String targetDeveloper, String queryDescription, String whyGraphIsNatural, List<OverlapResultDto> results) {
        this.targetDeveloper = targetDeveloper;
        this.queryDescription = queryDescription;
        this.whyGraphIsNatural = whyGraphIsNatural;
        this.results = results;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String targetDeveloper;
        private String queryDescription;
        private String whyGraphIsNatural;
        private List<OverlapResultDto> results;

        public Builder targetDeveloper(String targetDeveloper) { this.targetDeveloper = targetDeveloper; return this; }
        public Builder queryDescription(String queryDescription) { this.queryDescription = queryDescription; return this; }
        public Builder whyGraphIsNatural(String whyGraphIsNatural) { this.whyGraphIsNatural = whyGraphIsNatural; return this; }
        public Builder results(List<OverlapResultDto> results) { this.results = results; return this; }

        public AwkwardQueryResultDto build() {
            return new AwkwardQueryResultDto(targetDeveloper, queryDescription, whyGraphIsNatural, results);
        }
    }

    public String getTargetDeveloper() { return targetDeveloper; }
    public void setTargetDeveloper(String targetDeveloper) { this.targetDeveloper = targetDeveloper; }
    public String getQueryDescription() { return queryDescription; }
    public void setQueryDescription(String queryDescription) { this.queryDescription = queryDescription; }
    public String getWhyGraphIsNatural() { return whyGraphIsNatural; }
    public void setWhyGraphIsNatural(String whyGraphIsNatural) { this.whyGraphIsNatural = whyGraphIsNatural; }
    public List<OverlapResultDto> getResults() { return results; }
    public void setResults(List<OverlapResultDto> results) { this.results = results; }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class OverlapResultDto {
        private DeveloperDto developer;
        private int sharedSkills;
        private int sharedTechnologies;
        private List<String> skillOverlap;
        private List<String> techOverlap;

        public OverlapResultDto() {}

        public OverlapResultDto(DeveloperDto developer, int sharedSkills, int sharedTechnologies, List<String> skillOverlap, List<String> techOverlap) {
            this.developer = developer;
            this.sharedSkills = sharedSkills;
            this.sharedTechnologies = sharedTechnologies;
            this.skillOverlap = skillOverlap;
            this.techOverlap = techOverlap;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private DeveloperDto developer;
            private int sharedSkills;
            private int sharedTechnologies;
            private List<String> skillOverlap;
            private List<String> techOverlap;

            public Builder developer(DeveloperDto developer) { this.developer = developer; return this; }
            public Builder sharedSkills(int sharedSkills) { this.sharedSkills = sharedSkills; return this; }
            public Builder sharedTechnologies(int sharedTechnologies) { this.sharedTechnologies = sharedTechnologies; return this; }
            public Builder skillOverlap(List<String> skillOverlap) { this.skillOverlap = skillOverlap; return this; }
            public Builder techOverlap(List<String> techOverlap) { this.techOverlap = techOverlap; return this; }

            public OverlapResultDto build() {
                return new OverlapResultDto(developer, sharedSkills, sharedTechnologies, skillOverlap, techOverlap);
            }
        }

        public DeveloperDto getDeveloper() { return developer; }
        public void setDeveloper(DeveloperDto developer) { this.developer = developer; }
        public int getSharedSkills() { return sharedSkills; }
        public void setSharedSkills(int sharedSkills) { this.sharedSkills = sharedSkills; }
        public int getSharedTechnologies() { return sharedTechnologies; }
        public void setSharedTechnologies(int sharedTechnologies) { this.sharedTechnologies = sharedTechnologies; }
        public List<String> getSkillOverlap() { return skillOverlap; }
        public void setSkillOverlap(List<String> skillOverlap) { this.skillOverlap = skillOverlap; }
        public List<String> getTechOverlap() { return techOverlap; }
        public void setTechOverlap(List<String> techOverlap) { this.techOverlap = techOverlap; }
    }
}
