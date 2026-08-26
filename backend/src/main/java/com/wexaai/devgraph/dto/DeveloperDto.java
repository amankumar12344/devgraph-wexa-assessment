package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Flat Developer DTO — returned in list views and search results.
 * Does NOT include nested skills/projects to keep payloads small.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeveloperDto {
    private String id;
    private String name;
    private String title;
    private int experienceYears;
    private String location;
    private String email;
    private String bio;
    private String githubHandle;
    private String avatarUrl;

    public DeveloperDto() {}

    public DeveloperDto(String id, String name, String title, int experienceYears, String location, String email, String bio, String githubHandle, String avatarUrl) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.experienceYears = experienceYears;
        this.location = location;
        this.email = email;
        this.bio = bio;
        this.githubHandle = githubHandle;
        this.avatarUrl = avatarUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String id;
        private String name;
        private String title;
        private int experienceYears;
        private String location;
        private String email;
        private String bio;
        private String githubHandle;
        private String avatarUrl;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder experienceYears(int experienceYears) { this.experienceYears = experienceYears; return this; }
        public Builder location(String location) { this.location = location; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder bio(String bio) { this.bio = bio; return this; }
        public Builder githubHandle(String githubHandle) { this.githubHandle = githubHandle; return this; }
        public Builder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }

        public DeveloperDto build() {
            return new DeveloperDto(id, name, title, experienceYears, location, email, bio, githubHandle, avatarUrl);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getGithubHandle() { return githubHandle; }
    public void setGithubHandle(String githubHandle) { this.githubHandle = githubHandle; }
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
}
