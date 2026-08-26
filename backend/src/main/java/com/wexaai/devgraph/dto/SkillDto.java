package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SkillDto {
    private String id;
    private String name;
    private String category;
    private String level;
    private int developerCount;

    public SkillDto() {}

    public SkillDto(String id, String name, String category, String level, int developerCount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.level = level;
        this.developerCount = developerCount;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String name;
        private String category;
        private String level;
        private int developerCount;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder level(String level) { this.level = level; return this; }
        public Builder developerCount(int developerCount) { this.developerCount = developerCount; return this; }

        public SkillDto build() {
            return new SkillDto(id, name, category, level, developerCount);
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
    public int getDeveloperCount() { return developerCount; }
    public void setDeveloperCount(int developerCount) { this.developerCount = developerCount; }
}
