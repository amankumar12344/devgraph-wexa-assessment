import { useEffect, useState } from 'react'
import { Search } from 'lucide-react'
import Topbar from '../components/layout/Topbar.jsx'
import GraphCanvas from '../components/graph/GraphCanvas.jsx'
import { developerApi } from '../services/api.js'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'
import { graphApi } from '../services/api.js'

export default function GraphExplorer() {
  const [developers, setDevelopers] = useState([])
  const [selectedId, setSelectedId] = useState('')
  const [graphData, setGraphData] = useState(null)
  const [loading, setLoading] = useState(false)
  const [awkward, setAwkward] = useState(null)
  const [awLoading, setAwLoading] = useState(false)

  useEffect(() => {
    developerApi.getAll().then(r => {
      setDevelopers(r.data)
      if (r.data.length > 0) {
        const first = r.data[0]
        setSelectedId(first.id)
        loadGraph(first.id)
      }
    }).catch(() => {})
  }, [])

  const loadGraph = async (id) => {
    setLoading(true)
    try {
      const { data } = await developerApi.getGraph(id)
      setGraphData(data)
    } catch {
      setGraphData(null)
    } finally {
      setLoading(false)
    }
  }

  const runAwkward = async () => {
    const dev = developers.find(d => d.id === selectedId)
    if (!dev) return
    setAwLoading(true)
    try {
      const { data } = await graphApi.awkwardQuery(dev.name)
      setAwkward(data)
    } catch {
      setAwkward(null)
    } finally {
      setAwLoading(false)
    }
  }

  return (
    <div>
      <Topbar title="Graph Explorer" subtitle="Visualise relationship networks" />
      <div className="px-6 py-6 space-y-6 animate-fade-in">

        {/* Developer selector */}
        <div className="flex gap-3 items-center">
          <select
            value={selectedId}
            onChange={e => { setSelectedId(e.target.value); loadGraph(e.target.value) }}
            className="input-base w-auto max-w-xs"
          >
            {developers.map(d => <option key={d.id} value={d.id}>{d.name}</option>)}
          </select>
          <button onClick={runAwkward} disabled={awLoading} className="btn-ghost text-xs">
            {awLoading ? 'Running…' : 'Run Relationally-Awkward Query'}
          </button>
        </div>

        {/* Graph canvas */}
        <div>
          {loading ? (
            <div className="flex items-center justify-center h-64 bg-bg-surface rounded-xl border border-bg-border">
              <div className="flex items-center gap-2 text-sm text-text-muted">
                <div className="w-4 h-4 border-2 border-accent-blue border-t-transparent rounded-full animate-spin" />
                Building graph…
              </div>
            </div>
          ) : <GraphCanvas data={graphData} height={520} />}
        </div>

        {/* Awkward query results */}
        {awkward && (
          <div className="card border-accent-violet/20 animate-slide-up">
            <p className="text-sm font-semibold text-text-primary mb-1">
              Relationally-Awkward Query Result
            </p>
            <p className="text-xs text-accent-violet mb-2 font-mono">{awkward.queryDescription}</p>
            <div className="p-3 rounded-lg bg-bg-surface border border-bg-border mb-4">
              <p className="text-[11px] text-text-secondary leading-relaxed">{awkward.whyGraphIsNatural}</p>
            </div>
            <div className="space-y-2">
              {awkward.results?.map((r, i) => (
                <div key={i} className="flex items-center gap-3 p-2 rounded-lg bg-bg-hover border border-bg-border">
                  <img
                    src={r.developer.avatarUrl || `https://api.dicebear.com/8.x/avataaars/svg?seed=${r.developer.name}`}
                    alt={r.developer.name}
                    className="w-7 h-7 rounded-full border border-bg-border"
                    onError={e => { e.target.src = `https://ui-avatars.com/api/?name=${r.developer.name}&background=131d35&color=8b5cf6` }}
                  />
                  <span className="text-xs font-semibold text-text-primary flex-1">{r.developer.name}</span>
                  <span className="badge badge-violet">{r.sharedSkills} shared skills</span>
                  <span className="badge badge-cyan">{r.sharedTechnologies} shared tech</span>
                </div>
              ))}
            </div>
          </div>
        )}

      </div>
    </div>
  )
}
