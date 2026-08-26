import { useEffect, useState } from 'react'
import { useSearchParams } from 'react-router-dom'
import { Search, Users, Zap, GitBranch, Cpu } from 'lucide-react'
import { Link } from 'react-router-dom'
import Topbar from '../components/layout/Topbar.jsx'
import { graphApi } from '../services/api.js'
import EmptyState from '../components/ui/EmptyState.jsx'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'

const ENTITY_CONFIG = {
  Developer:  { icon: Users,     color: 'badge-blue',    route: '/developers' },
  Skill:      { icon: Zap,       color: 'badge-violet',  route: '/skills' },
  Project:    { icon: GitBranch, color: 'badge-emerald', route: '/projects' },
  Technology: { icon: Cpu,       color: 'badge-amber',   route: '/technologies' },
}

export default function SearchResults() {
  const [searchParams, setSearchParams] = useSearchParams()
  const [results, setResults] = useState([])
  const [loading, setLoading] = useState(false)
  const [query, setQuery] = useState(searchParams.get('q') || '')

  const runSearch = async (q) => {
    if (!q.trim()) { setResults([]); return }
    setLoading(true)
    try {
      const { data } = await graphApi.search(q.trim())
      setResults(data)
    } catch {
      setResults([])
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    const q = searchParams.get('q') || ''
    setQuery(q)
    runSearch(q)
  }, [searchParams])

  const handleSubmit = (e) => {
    e.preventDefault()
    setSearchParams({ q: query })
  }

  // Group results by entity type
  const grouped = results.reduce((acc, r) => {
    if (!acc[r.entityType]) acc[r.entityType] = []
    acc[r.entityType].push(r)
    return acc
  }, {})

  return (
    <div>
      <Topbar title="Global Search" subtitle="Search across all entities" />
      <div className="px-6 py-6 animate-fade-in">

        {/* Search Input */}
        <form onSubmit={handleSubmit} className="mb-6">
          <div className="relative max-w-xl">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-text-muted" />
            <input
              value={query}
              onChange={e => setQuery(e.target.value)}
              placeholder="Search developers, skills, projects, technologies…"
              className="input-base pl-10 py-3 text-sm"
              autoFocus
            />
            <button type="submit" className="absolute right-2 top-1/2 -translate-y-1/2 btn-primary text-xs py-1 px-3">
              Search
            </button>
          </div>
        </form>

        {loading ? <SkeletonList count={4} /> : (
          results.length === 0 && query ? (
            <EmptyState icon={Search} title="No results found" description={`No entities match "${query}"`} />
          ) : (
            <div className="space-y-6">
              {Object.entries(grouped).map(([type, items]) => {
                const config = ENTITY_CONFIG[type] || {}
                const Icon = config.icon || Search
                const route = config.route || '/'
                return (
                  <div key={type}>
                    <div className="flex items-center gap-2 mb-3">
                      <Icon className="w-4 h-4 text-text-muted" />
                      <p className="text-sm font-semibold text-text-primary">{type}s</p>
                      <span className="badge bg-bg-hover text-text-muted">{items.length}</span>
                    </div>
                    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-3">
                      {items.map(item => (
                        <Link
                          key={item.id}
                          to={type === 'Developer' ? `/developers/${item.id}` : route}
                        >
                          <div className="card-hover flex items-center gap-3">
                            <div className="w-8 h-8 rounded-lg bg-bg-hover border border-bg-border flex items-center justify-center shrink-0">
                              <Icon className="w-4 h-4 text-text-muted" />
                            </div>
                            <div className="min-w-0">
                              <p className="text-sm font-medium text-text-primary truncate">{item.name}</p>
                              <p className="text-xs text-text-muted truncate">{item.subtitle}</p>
                            </div>
                          </div>
                        </Link>
                      ))}
                    </div>
                  </div>
                )
              })}
            </div>
          )
        )}
      </div>
    </div>
  )
}
