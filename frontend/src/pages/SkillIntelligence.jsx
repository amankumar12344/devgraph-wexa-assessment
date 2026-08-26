import { useEffect, useState } from 'react'
import { Zap, TrendingUp } from 'lucide-react'
import Topbar from '../components/layout/Topbar.jsx'
import Badge from '../components/ui/Badge.jsx'
import { SkeletonList } from '../components/ui/SkeletonLoader.jsx'
import EmptyState from '../components/ui/EmptyState.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import { skillApi } from '../services/api.js'

export default function SkillIntelligence() {
  const [skills, setSkills] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [category, setCategory] = useState('all')

  const load = async () => {
    setLoading(true)
    try {
      const { data } = await skillApi.getAll()
      setSkills(data)
    } catch {
      setError('Failed to load skills')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [])

  const categories = ['all', ...new Set(skills.map(s => s.category).filter(Boolean))]
  const filtered = category === 'all' ? skills : skills.filter(s => s.category === category)
  const maxCount = Math.max(...skills.map(s => s.developerCount), 1)

  return (
    <div>
      <Topbar title="Skill Intelligence" subtitle="Explore skill distribution across the graph" />
      <div className="px-6 py-6 animate-fade-in">

        {/* Category filter pills */}
        <div className="flex flex-wrap gap-2 mb-6">
          {categories.map(cat => (
            <button
              key={cat}
              onClick={() => setCategory(cat)}
              className={`px-3 py-1.5 rounded-full text-xs font-medium capitalize transition-all
                ${category === cat
                  ? 'bg-accent-blue text-white'
                  : 'bg-bg-hover text-text-muted border border-bg-border hover:border-accent-blue/30'}`}
            >
              {cat}
            </button>
          ))}
        </div>

        {loading ? <SkeletonList count={6} /> :
         error ? <ErrorState message={error} onRetry={load} /> :
         filtered.length === 0 ? <EmptyState icon={Zap} title="No skills" description="No skills match this category" /> : (
          <div className="grid grid-cols-1 md:grid-cols-2 gap-3">
            {filtered.map(skill => (
              <div key={skill.id} className="card-hover">
                <div className="flex items-center gap-3 mb-2">
                  <Badge label={skill.name} category={skill.category} />
                  <span className="text-[10px] text-text-muted capitalize">{skill.level}</span>
                  <div className="ml-auto flex items-center gap-1">
                    <TrendingUp className="w-3 h-3 text-accent-blue" />
                    <span className="text-xs font-semibold text-text-primary tabular-nums">{skill.developerCount}</span>
                    <span className="text-[10px] text-text-muted">devs</span>
                  </div>
                </div>
                <div className="bg-bg-hover rounded-full h-1.5 overflow-hidden">
                  <div
                    className="h-full bg-gradient-to-r from-accent-blue to-accent-violet rounded-full transition-all duration-500"
                    style={{ width: `${(skill.developerCount / maxCount) * 100}%` }}
                  />
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
