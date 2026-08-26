import { useEffect, useState } from 'react'
import { Search, Filter, X } from 'lucide-react'
import DeveloperCard from '../components/developer/DeveloperCard.jsx'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'
import EmptyState from '../components/ui/EmptyState.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import Topbar from '../components/layout/Topbar.jsx'
import { developerApi, skillApi } from '../services/api.js'
import { Users } from 'lucide-react'

export default function DeveloperExplorer() {
  const [developers, setDevelopers] = useState([])
  const [skills, setSkills] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [query, setQuery] = useState('')
  const [filterSkill, setFilterSkill] = useState('')
  const [debounced, setDebounced] = useState('')

  // Debounce search
  useEffect(() => {
    const t = setTimeout(() => setDebounced(query), 350)
    return () => clearTimeout(t)
  }, [query])

  useEffect(() => {
    skillApi.getAll().then(r => setSkills(r.data)).catch(() => {})
  }, [])

  const load = async () => {
    setLoading(true)
    setError(null)
    try {
      const params = {}
      if (debounced) params.query = debounced
      if (filterSkill && !debounced) params.skill = filterSkill
      const { data } = await developerApi.getAll(params)
      setDevelopers(data)
    } catch {
      setError('Failed to load developers')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [debounced, filterSkill])

  const clearFilters = () => { setQuery(''); setFilterSkill('') }

  return (
    <div>
      <Topbar title="Developer Explorer" subtitle="Browse and filter all developers" />
      <div className="px-6 py-6 animate-fade-in">

        {/* Filters */}
        <div className="flex gap-3 mb-6 flex-wrap">
          <div className="relative flex-1 min-w-48">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-3.5 h-3.5 text-text-muted" />
            <input
              value={query}
              onChange={e => setQuery(e.target.value)}
              placeholder="Search by name, title, location…"
              className="input-base pl-9"
            />
          </div>
          <select
            value={filterSkill}
            onChange={e => setFilterSkill(e.target.value)}
            className="input-base w-auto min-w-40"
            disabled={!!query}
          >
            <option value="">All Skills</option>
            {skills.map(s => <option key={s.id} value={s.name}>{s.name}</option>)}
          </select>
          {(query || filterSkill) && (
            <button onClick={clearFilters} className="btn-ghost text-xs gap-1">
              <X className="w-3.5 h-3.5" /> Clear
            </button>
          )}
        </div>

        {/* Results header */}
        <div className="flex items-center justify-between mb-4">
          <p className="text-xs text-text-muted">
            {loading ? '…' : `${developers.length} developer${developers.length !== 1 ? 's' : ''} found`}
            {filterSkill && !query && <span className="ml-1 text-accent-blue">with {filterSkill}</span>}
          </p>
        </div>

        {/* Results */}
        {loading ? (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            {Array.from({ length: 6 }).map((_, i) => (
              <div key={i} className="card animate-pulse">
                <div className="flex gap-3 mb-4">
                  <div className="skeleton w-10 h-10 rounded-full" />
                  <div className="flex-1">
                    <div className="skeleton h-4 w-32 mb-1 rounded" />
                    <div className="skeleton h-3 w-24 rounded" />
                  </div>
                </div>
                <div className="skeleton h-3 w-3/4 rounded mb-3" />
                <div className="flex gap-1.5">
                  <div className="skeleton h-5 w-14 rounded-full" />
                  <div className="skeleton h-5 w-16 rounded-full" />
                </div>
              </div>
            ))}
          </div>
        ) : error ? (
          <ErrorState message={error} onRetry={load} />
        ) : developers.length === 0 ? (
          <EmptyState
            icon={Users}
            title="No developers found"
            description={query ? `No developers match "${query}"` : 'Try adjusting your filters'}
          />
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            {developers.map(dev => <DeveloperCard key={dev.id} developer={dev} />)}
          </div>
        )}
      </div>
    </div>
  )
}
