import { useRef, useEffect, useCallback, useState } from 'react'
import ForceGraph2D from 'react-force-graph-2d'
import { X } from 'lucide-react'

// Node color mapping by group (entity type)
const GROUP_COLORS = {
  Developer:  { fill: '#3b82f6', ring: '#1d4ed8', label: '#e0f2fe' },
  Skill:      { fill: '#8b5cf6', ring: '#6d28d9', label: '#ede9fe' },
  Project:    { fill: '#10b981', ring: '#059669', label: '#d1fae5' },
  Technology: { fill: '#f59e0b', ring: '#d97706', label: '#fef3c7' },
  Company:    { fill: '#06b6d4', ring: '#0891b2', label: '#cffafe' },
}

const LINK_COLORS = {
  HAS_SKILL:         '#8b5cf6',
  WORKED_ON:         '#10b981',
  USES:              '#f59e0b',
  WORKED_AT:         '#06b6d4',
  COLLABORATED_WITH: '#f43f5e',
  default:           '#334155',
}

export default function GraphCanvas({ data, height = 560 }) {
  const fgRef = useRef()
  const [selectedNode, setSelectedNode] = useState(null)

  // Custom node paint — circular node with label
  const paintNode = useCallback((node, ctx, globalScale) => {
    const colors = GROUP_COLORS[node.group] || GROUP_COLORS.Developer
    const r = node.group === 'Developer' ? 8 : 6
    const fontSize = Math.max(4, 11 / globalScale)

    // Glow ring for focal node
    if (node.id === data?.focalNodeId || node === selectedNode) {
      ctx.beginPath()
      ctx.arc(node.x, node.y, r + 3, 0, 2 * Math.PI)
      ctx.fillStyle = colors.fill + '40'
      ctx.fill()
    }

    // Main circle
    ctx.beginPath()
    ctx.arc(node.x, node.y, r, 0, 2 * Math.PI)
    ctx.fillStyle = colors.fill
    ctx.fill()

    // Border ring
    ctx.beginPath()
    ctx.arc(node.x, node.y, r, 0, 2 * Math.PI)
    ctx.strokeStyle = colors.ring
    ctx.lineWidth = 1.5
    ctx.stroke()

    // Label
    if (globalScale >= 0.8) {
      ctx.font = `${fontSize}px Inter, sans-serif`
      ctx.textAlign = 'center'
      ctx.textBaseline = 'top'
      ctx.fillStyle = colors.label
      const label = node.label?.length > 18 ? node.label.slice(0, 16) + '…' : node.label
      ctx.fillText(label, node.x, node.y + r + 2)
    }
  }, [data?.focalNodeId, selectedNode])

  const paintLink = useCallback((link, ctx) => {
    const color = LINK_COLORS[link.label] || LINK_COLORS.default
    ctx.strokeStyle = color + 'aa'
    ctx.lineWidth = 1
  }, [])

  // Cool-down and zoom-to-fit after initial layout
  useEffect(() => {
    if (fgRef.current && data?.nodes?.length > 0) {
      setTimeout(() => fgRef.current?.zoomToFit(400, 40), 800)
    }
  }, [data])

  if (!data?.nodes?.length) {
    return (
      <div className="flex items-center justify-center h-64 bg-bg-surface rounded-xl border border-bg-border">
        <p className="text-text-muted text-sm">No graph data available</p>
      </div>
    )
  }

  return (
    <div className="relative rounded-xl overflow-hidden border border-bg-border bg-bg-surface">
      <ForceGraph2D
        ref={fgRef}
        graphData={{ nodes: data.nodes, links: data.links }}
        height={height}
        backgroundColor="#0f1629"
        nodeCanvasObject={paintNode}
        nodeCanvasObjectMode={() => 'replace'}
        linkColor={link => LINK_COLORS[link.label] || LINK_COLORS.default}
        linkWidth={1}
        linkDirectionalArrowLength={4}
        linkDirectionalArrowRelPos={1}
        linkLabel={link => link.label}
        onNodeClick={node => setSelectedNode(node === selectedNode ? null : node)}
        nodePointerAreaPaint={(node, color, ctx) => {
          ctx.fillStyle = color
          ctx.beginPath()
          ctx.arc(node.x, node.y, 8, 0, 2 * Math.PI)
          ctx.fill()
        }}
        d3AlphaDecay={0.02}
        d3VelocityDecay={0.3}
        cooldownTicks={120}
      />

      {/* Node detail popup */}
      {selectedNode && (
        <div className="absolute top-4 right-4 w-56 card border border-bg-border shadow-2xl animate-fade-in">
          <div className="flex items-start justify-between mb-2">
            <div
              className="w-2.5 h-2.5 rounded-full mt-1 shrink-0"
              style={{ background: GROUP_COLORS[selectedNode.group]?.fill }}
            />
            <button
              onClick={() => setSelectedNode(null)}
              className="text-text-muted hover:text-text-primary ml-auto"
            >
              <X className="w-3.5 h-3.5" />
            </button>
          </div>
          <p className="text-xs font-semibold text-text-primary mb-0.5">{selectedNode.label}</p>
          <p className="text-[10px] text-accent-blue uppercase tracking-wider font-mono mb-2">{selectedNode.group}</p>
          {selectedNode.subtitle && <p className="text-[11px] text-text-muted">{selectedNode.subtitle}</p>}
          {selectedNode.detail   && <p className="text-[11px] text-text-muted">{selectedNode.detail}</p>}
        </div>
      )}

      {/* Stats bar */}
      <div className="absolute bottom-3 left-3 flex items-center gap-3">
        {Object.entries(GROUP_COLORS).map(([group, c]) => (
          <div key={group} className="flex items-center gap-1">
            <div className="w-2 h-2 rounded-full" style={{ background: c.fill }} />
            <span className="text-[10px] text-text-muted font-mono">{group}</span>
          </div>
        ))}
      </div>
    </div>
  )
}
