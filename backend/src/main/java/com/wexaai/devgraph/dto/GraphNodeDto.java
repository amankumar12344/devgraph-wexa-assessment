package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Graph node DTO for frontend graph visualisation (react-force-graph-2d).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GraphNodeDto {
    private String id;
    private String label;
    private String group;
    private String subtitle;
    private String detail;
    private Integer value;

    public GraphNodeDto() {}

    public GraphNodeDto(String id, String label, String group, String subtitle, String detail, Integer value) {
        this.id = id;
        this.label = label;
        this.group = group;
        this.subtitle = subtitle;
        this.detail = detail;
        this.value = value;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String label;
        private String group;
        private String subtitle;
        private String detail;
        private Integer value;

        public Builder id(String id) { this.id = id; return this; }
        public Builder label(String label) { this.label = label; return this; }
        public Builder group(String group) { this.group = group; return this; }
        public Builder subtitle(String subtitle) { this.subtitle = subtitle; return this; }
        public Builder detail(String detail) { this.detail = detail; return this; }
        public Builder value(Integer value) { this.value = value; return this; }

        public GraphNodeDto build() {
            return new GraphNodeDto(id, label, group, subtitle, detail, value);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
}
