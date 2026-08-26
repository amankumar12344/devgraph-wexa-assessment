package com.wexaai.devgraph.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Bundles nodes + edges for the graph visualisation endpoint.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GraphDataDto {
    private String focalNodeId;
    private List<GraphNodeDto> nodes;
    private List<GraphEdgeDto> links;
    private int nodeCount;
    private int linkCount;

    public GraphDataDto() {}

    public GraphDataDto(String focalNodeId, List<GraphNodeDto> nodes, List<GraphEdgeDto> links, int nodeCount, int linkCount) {
        this.focalNodeId = focalNodeId;
        this.nodes = nodes;
        this.links = links;
        this.nodeCount = nodeCount;
        this.linkCount = linkCount;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String focalNodeId;
        private List<GraphNodeDto> nodes;
        private List<GraphEdgeDto> links;
        private int nodeCount;
        private int linkCount;

        public Builder focalNodeId(String focalNodeId) { this.focalNodeId = focalNodeId; return this; }
        public Builder nodes(List<GraphNodeDto> nodes) { this.nodes = nodes; return this; }
        public Builder links(List<GraphEdgeDto> links) { this.links = links; return this; }
        public Builder nodeCount(int nodeCount) { this.nodeCount = nodeCount; return this; }
        public Builder linkCount(int linkCount) { this.linkCount = linkCount; return this; }

        public GraphDataDto build() {
            return new GraphDataDto(focalNodeId, nodes, links, nodeCount, linkCount);
        }
    }

    public String getFocalNodeId() { return focalNodeId; }
    public void setFocalNodeId(String focalNodeId) { this.focalNodeId = focalNodeId; }
    public List<GraphNodeDto> getNodes() { return nodes; }
    public void setNodes(List<GraphNodeDto> nodes) { this.nodes = nodes; }
    public List<GraphEdgeDto> getLinks() { return links; }
    public void setLinks(List<GraphEdgeDto> links) { this.links = links; }
    public int getNodeCount() { return nodeCount; }
    public void setNodeCount(int nodeCount) { this.nodeCount = nodeCount; }
    public int getLinkCount() { return linkCount; }
    public void setLinkCount(int linkCount) { this.linkCount = linkCount; }
}
