import { useEffect, useState } from 'react'
import { GitBranch } from 'lucide-react'
import Topbar from '../components/layout/Topbar.jsx'
import Badge from '../components/ui/Badge.jsx'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import EmptyState from '../components/ui/EmptyState.jsx'
import { projectApi } from '../services/api.js'

export default function Projects() {
  const [projects, setProjects] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [domain, setDomain] = useState('all')

  const load = async () => {
    setLoading(true)
    try {
      const { data } = await projectApi.getAll()
      setProjects(data)
    } catch {
      setError('Failed to load projects')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [])

  const domains = ['all', ...new Set(projects.map(p => p.domain).filter(Boolean))]
  const filtered = domain === 'all' ? projects : projects.filter(p => p.domain === domain)

  return (
    <div>
      <Topbar title="Projects" subtitle="All projects across the developer graph" />
      <div className="px-6 py-6 animate-fade-in">

        <div className="flex flex-wrap gap-2 mb-6">
          {domains.map(d => (
            <button key={d} onClick={() => setDomain(d)}
              className={`px-3 py-1.5 rounded-full text-xs font-medium capitalize transition-all
                ${domain === d ? 'bg-accent-emerald text-bg-base' : 'bg-bg-hover text-text-muted border border-bg-border hover:border-accent-emerald/30'}`}>
              {d}
            </button>
          ))}
        </div>

        {loading ? <SkeletonList count={6} /> :
         error ? <ErrorState message={error} onRetry={load} /> :
         filtered.length === 0 ? <EmptyState icon={GitBranch} title="No projects" description="No projects in this domain" /> : (
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            {filtered.map(proj => (
              <div key={proj.id} className="card-hover">
                <div className="flex items-start justify-between gap-3 mb-2">
                  <p className="text-sm font-semibold text-text-primary">{proj.name}</p>
                  <div className="flex gap-1 shrink-0">
                    <Badge label={proj.status} category={proj.status} />
                    <Badge label={proj.domain} category={proj.domain} />
                  </div>
                </div>
                <p className="text-xs text-text-secondary leading-relaxed mb-3">{proj.description}</p>
                <div className="flex items-center justify-between text-xs text-text-muted">
                  <span className="font-mono">Year: {proj.year}</span>
                  <span>{proj.developerCount} developer{proj.developerCount !== 1 ? 's' : ''}</span>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
