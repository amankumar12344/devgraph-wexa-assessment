import { useEffect, useState } from 'react'
import { useParams, Link } from 'react-router-dom'
import {
  MapPin, Briefcase, Github, Mail, ArrowLeft,
  Zap, GitBranch, Building2, Network, Star, ChevronRight, Lightbulb
} from 'lucide-react'
import Badge from '../components/ui/Badge.jsx'
import SimilarDeveloperCard from '../components/developer/SimilarDeveloperCard.jsx'
import GraphCanvas from '../components/graph/GraphCanvas.jsx'
import { SkeletonProfile } from '../components/ui/SkeletonLoader.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import Topbar from '../components/layout/Topbar.jsx'
import { developerApi } from '../services/api.js'

export default function DeveloperDetail() {
  const { id } = useParams()
  const [profile, setProfile] = useState(null)
  const [similar, setSimilar] = useState([])
  const [graph, setGraph] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [activeTab, setActiveTab] = useState('overview')

  useEffect(() => {
    const load = async () => {
      setLoading(true)
      setError(null)
      try {
        const [profileRes, similarRes, graphRes] = await Promise.allSettled([
          developerApi.getProfile(id),
          developerApi.getSimilar(id),
          developerApi.getGraph(id),
        ])
        if (profileRes.status === 'fulfilled') setProfile(profileRes.value.data)
        else setError('Developer not found')
        if (similarRes.status === 'fulfilled') setSimilar(similarRes.value.data)
        if (graphRes.status === 'fulfilled') setGraph(graphRes.value.data)
      } catch {
        setError('Failed to load developer profile')
      } finally {
        setLoading(false)
      }
    }
    load()
  }, [id])

  if (loading) return (
    <div>
      <Topbar title="Developer Profile" />
      <div className="px-6 py-6"><SkeletonProfile /></div>
    </div>
  )
  if (error) return (
    <div>
      <Topbar title="Developer Profile" />
      <div className="px-6 py-6"><ErrorState message={error} /></div>
    </div>
  )

  const dev = profile?.developer
  const tabs = ['overview', 'graph', 'similar']

  return (
    <div>
      <Topbar title={dev?.name} subtitle={dev?.title} />
      <div className="px-6 py-6 space-y-5 animate-fade-in">

        {/* Back */}
        <Link to="/developers" className="inline-flex items-center gap-1.5 text-xs text-text-muted hover:text-text-primary transition-colors">
          <ArrowLeft className="w-3.5 h-3.5" /> All Developers
        </Link>

        {/* Hero Card */}
        <div className="card bg-gradient-to-r from-accent-blue/5 to-transparent border-accent-blue/20">
          <div className="flex items-start gap-4">
            <img
              src={dev?.avatarUrl || `https://api.dicebear.com/8.x/avataaars/svg?seed=${dev?.name}`}
              alt={dev?.name}
              className="w-16 h-16 rounded-xl border border-bg-border"
              onError={e => { e.target.src = `https://ui-avatars.com/api/?name=${dev?.name}&background=131d35&color=3b82f6&size=64` }}
            />
            <div className="flex-1">
              <h2 className="text-xl font-bold text-text-primary">{dev?.name}</h2>
              <p className="text-sm text-accent-blue mb-2">{dev?.title}</p>
              <div className="flex flex-wrap gap-3 text-xs text-text-muted mb-3">
                {dev?.location && <span className="flex items-center gap-1"><MapPin className="w-3 h-3" />{dev.location}</span>}
                {dev?.experienceYears > 0 && <span className="flex items-center gap-1"><Briefcase className="w-3 h-3" />{dev.experienceYears} years experience</span>}
                {dev?.githubHandle && <a href={`https://github.com/${dev.githubHandle}`} target="_blank" rel="noopener noreferrer" className="flex items-center gap-1 hover:text-accent-blue transition-colors"><Github className="w-3 h-3" />@{dev.githubHandle}</a>}
              </div>
              {dev?.bio && <p className="text-xs text-text-secondary leading-relaxed">{dev.bio}</p>}
            </div>
            {/* Summary counts */}
            <div className="flex gap-3 shrink-0">
              {[
                { label: 'Skills', value: profile?.skillCount, color: 'text-accent-violet' },
                { label: 'Projects', value: profile?.projectCount, color: 'text-accent-emerald' },
                { label: 'Companies', value: profile?.companyCount, color: 'text-accent-cyan' },
              ].map(({ label, value, color }) => (
                <div key={label} className="text-center">
                  <p className={`text-2xl font-bold tabular-nums ${color}`}>{value ?? 0}</p>
                  <p className="text-[10px] text-text-muted">{label}</p>
                </div>
              ))}
            </div>
          </div>
        </div>

        {/* Tabs */}
        <div className="flex gap-1 border-b border-bg-border">
          {tabs.map(tab => (
            <button
              key={tab}
              onClick={() => setActiveTab(tab)}
              className={`px-4 py-2 text-xs font-medium capitalize transition-colors border-b-2 -mb-px
                ${activeTab === tab
                  ? 'text-accent-blue border-accent-blue'
                  : 'text-text-muted border-transparent hover:text-text-primary'}`}
            >
              {tab === 'similar' ? 'Similar Devs' : tab === 'graph' ? 'Graph View' : 'Overview'}
            </button>
          ))}
        </div>

        {/* ── TAB: Overview ────────────────────────────── */}
        {activeTab === 'overview' && (
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-5 animate-fade-in">

            {/* Skills */}
            <div className="card">
              <p className="section-title flex items-center gap-2"><Zap className="w-4 h-4 text-accent-violet" /> Skills</p>
              <div className="space-y-2">
                {profile?.skills?.map(skill => (
                  <div key={skill.id} className="flex items-center gap-3">
                    <Badge label={skill.name} category={skill.category} />
                    <div className="flex-1 bg-bg-hover rounded-full h-1.5 overflow-hidden">
                      <div className="h-full bg-accent-violet/70 rounded-full" style={{ width: `${(skill.proficiency / 10) * 100}%` }} />
                    </div>
                    <span className="text-[10px] text-text-muted font-mono w-12 text-right">
                      {skill.proficiency}/10 · {skill.yearsUsed}yr
                    </span>
                  </div>
                ))}
              </div>

              {/* Discovered skills */}
              {profile?.discoveredSkills?.length > 0 && (
                <div className="mt-4 pt-4 border-t border-bg-border">
                  <p className="text-xs font-semibold text-text-muted flex items-center gap-1.5 mb-2">
                    <Lightbulb className="w-3.5 h-3.5 text-accent-amber" />
                    Skill Gaps (discovered through projects)
                  </p>
                  <div className="space-y-1.5">
                    {profile.discoveredSkills.map((s, i) => (
                      <div key={i} className="flex items-center gap-2">
                        <Badge label={s.skillName} category={s.category} />
                        <span className="text-[10px] text-text-muted">via {s.discoveredViaProject}</span>
                      </div>
                    ))}
                  </div>
                </div>
              )}
            </div>

            {/* Projects */}
            <div className="card">
              <p className="section-title flex items-center gap-2"><GitBranch className="w-4 h-4 text-accent-emerald" /> Projects</p>
              <div className="space-y-3">
                {profile?.projects?.map(proj => (
                  <div key={proj.id} className="p-3 rounded-lg bg-bg-surface border border-bg-border">
                    <div className="flex items-start justify-between gap-2 mb-1">
                      <p className="text-xs font-semibold text-text-primary">{proj.name}</p>
                      <div className="flex gap-1 shrink-0">
                        <Badge label={proj.role} category={proj.role} />
                        <Badge label={proj.status} category={proj.status} />
                      </div>
                    </div>
                    <Badge label={proj.domain} category={proj.domain} />
                    <p className="text-[11px] text-text-muted mt-1.5 leading-relaxed">{proj.contribution}</p>
                  </div>
                ))}
              </div>
            </div>

            {/* Companies */}
            <div className="card">
              <p className="section-title flex items-center gap-2"><Building2 className="w-4 h-4 text-accent-cyan" /> Companies</p>
              <div className="space-y-2">
                {profile?.companies?.map(c => (
                  <div key={c.id} className="flex items-center gap-3 py-2 border-b border-bg-border last:border-0">
                    <div className="w-8 h-8 rounded-lg bg-accent-cyan/10 border border-accent-cyan/20 flex items-center justify-center">
                      <Building2 className="w-4 h-4 text-accent-cyan" />
                    </div>
                    <div className="flex-1">
                      <p className="text-xs font-semibold text-text-primary">{c.name}</p>
                      <p className="text-[11px] text-text-muted">{c.industry} · {c.location}</p>
                    </div>
                    <div className="text-right">
                      <p className="text-[11px] text-text-secondary font-mono">
                        {c.startYear}–{c.endYear ?? 'Present'}
                      </p>
                      <Badge label={c.employmentType} category="backend" />
                    </div>
                  </div>
                ))}
              </div>
            </div>

          </div>
        )}

        {/* ── TAB: Graph ───────────────────────────────── */}
        {activeTab === 'graph' && (
          <div className="animate-fade-in space-y-3">
            <div className="flex items-center gap-2">
              <Network className="w-4 h-4 text-accent-blue" />
              <p className="text-sm font-semibold text-text-primary">
                {dev?.name}'s 2-Hop Graph Neighbourhood
              </p>
              <span className="badge badge-blue">{graph?.nodeCount} nodes</span>
              <span className="badge badge-emerald">{graph?.linkCount} edges</span>
            </div>
            <p className="text-xs text-text-muted">Click any node to see its details. Relationships are directional (arrows show direction).</p>
            <GraphCanvas data={graph} height={560} />
          </div>
        )}

        {/* ── TAB: Similar ─────────────────────────────── */}
        {activeTab === 'similar' && (
          <div className="animate-fade-in">
            <p className="text-xs text-text-muted mb-4">
              Ranked by composite score: (shared skills × 2) + shared technologies.
              This is a 3-hop graph traversal in CognoDB.
            </p>
            {similar.length === 0 ? (
              <p className="text-sm text-text-muted text-center py-8">No similar developers found</p>
            ) : (
              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                {similar.map(s => <SimilarDeveloperCard key={s.developer.id} data={s} />)}
              </div>
            )}
          </div>
        )}

      </div>
    </div>
  )
}
