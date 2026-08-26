import { useEffect, useState } from 'react'
import { Cpu } from 'lucide-react'
import Topbar from '../components/layout/Topbar.jsx'
import Badge from '../components/ui/Badge.jsx'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import EmptyState from '../components/ui/EmptyState.jsx'
import { technologyApi } from '../services/api.js'

export default function Technologies() {
  const [technologies, setTechnologies] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [category, setCategory] = useState('all')

  const load = async () => {
    setLoading(true)
    try {
      const { data } = await technologyApi.getAll()
      setTechnologies(data)
    } catch {
      setError('Failed to load technologies')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [])

  const categories = ['all', ...new Set(technologies.map(t => t.category).filter(Boolean))]
  const filtered = category === 'all' ? technologies : technologies.filter(t => t.category === category)

  return (
    <div>
      <Topbar title="Technologies" subtitle="Technology stack across all projects" />
      <div className="px-6 py-6 animate-fade-in">

        <div className="flex flex-wrap gap-2 mb-6">
          {categories.map(cat => (
            <button key={cat} onClick={() => setCategory(cat)}
              className={`px-3 py-1.5 rounded-full text-xs font-medium capitalize transition-all
                ${category === cat ? 'bg-accent-amber text-bg-base' : 'bg-bg-hover text-text-muted border border-bg-border hover:border-accent-amber/30'}`}>
              {cat}
            </button>
          ))}
        </div>

        {loading ? <SkeletonList count={6} /> :
         error ? <ErrorState message={error} onRetry={load} /> :
         filtered.length === 0 ? <EmptyState icon={Cpu} title="No technologies" description="No technologies in this category" /> : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-3">
            {filtered.map(tech => (
              <div key={tech.id} className="card-hover flex items-center gap-4">
                <div className="w-9 h-9 rounded-lg bg-accent-amber/10 border border-accent-amber/20 flex items-center justify-center shrink-0">
                  <Cpu className="w-4 h-4 text-accent-amber" />
                </div>
                <div className="flex-1 min-w-0">
                  <p className="text-sm font-semibold text-text-primary">{tech.name}</p>
                  <div className="flex items-center gap-2 mt-0.5">
                    <Badge label={tech.category} category={tech.category} />
                    {tech.version && <span className="text-[10px] text-text-muted font-mono">v{tech.version}</span>}
                  </div>
                </div>
                <div className="text-right shrink-0">
                  <p className="text-lg font-bold text-accent-amber tabular-nums">{tech.projectCount}</p>
                  <p className="text-[10px] text-text-muted">projects</p>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
