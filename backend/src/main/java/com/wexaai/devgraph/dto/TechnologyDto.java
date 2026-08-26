package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TechnologyDto {
    private String id;
    private String name;
    private String category;
    private String version;
    private int projectCount;

    public TechnologyDto() {}

    public TechnologyDto(String id, String name, String category, String version, int projectCount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.version = version;
        this.projectCount = projectCount;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String name;
        private String category;
        private String version;
        private int projectCount;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder version(String version) { this.version = version; return this; }
        public Builder projectCount(int projectCount) { this.projectCount = projectCount; return this; }

        public TechnologyDto build() {
            return new TechnologyDto(id, name, category, version, projectCount);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public int getProjectCount() { return projectCount; }
    public void setProjectCount(int projectCount) { this.projectCount = projectCount; }
}
