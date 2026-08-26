package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Search result item — cross-entity result for global search.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchResultDto {
    private String id;
    private String name;
    private String entityType;
    private String subtitle;

    public SearchResultDto() {}

    public SearchResultDto(String id, String name, String entityType, String subtitle) {
        this.id = id;
        this.name = name;
        this.entityType = entityType;
        this.subtitle = subtitle;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String name;
        private String entityType;
        private String subtitle;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder entityType(String entityType) { this.entityType = entityType; return this; }
        public Builder subtitle(String subtitle) { this.subtitle = subtitle; return this; }

        public SearchResultDto build() {
            return new SearchResultDto(id, name, entityType, subtitle);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
}
