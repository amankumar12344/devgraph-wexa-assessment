package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Graph edge DTO for frontend visualisation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GraphEdgeDto {
    private String source;
    private String target;
    private String label;
    private String detail;

    public GraphEdgeDto() {}

    public GraphEdgeDto(String source, String target, String label, String detail) {
        this.source = source;
        this.target = target;
        this.label = label;
        this.detail = detail;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String source;
        private String target;
        private String label;
        private String detail;

        public Builder source(String source) { this.source = source; return this; }
        public Builder target(String target) { this.target = target; return this; }
        public Builder label(String label) { this.label = label; return this; }
        public Builder detail(String detail) { this.detail = detail; return this; }

        public GraphEdgeDto build() {
            return new GraphEdgeDto(source, target, label, detail);
        }
    }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
}
