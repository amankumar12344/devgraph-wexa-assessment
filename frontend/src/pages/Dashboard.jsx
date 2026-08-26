import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { Users, Zap, GitBranch, Cpu, Link2, Building2, Database, ArrowRight, PlayCircle } from 'lucide-react'
import StatCard from '../components/ui/StatCard.jsx'
import { SkeletonStatCard } from '../components/ui/SkeletonLoader.jsx'
import ErrorState from '../components/ui/ErrorState.jsx'
import Badge from '../components/ui/Badge.jsx'
import Topbar from '../components/layout/Topbar.jsx'
import { graphApi } from '../services/api.js'
import toast from 'react-hot-toast'

export default function Dashboard() {
  const [stats, setStats] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [seeding, setSeeding] = useState(false)

  const load = async () => {
    try {
      setLoading(true)
      setError(null)
      const { data } = await graphApi.dashboard()
      setStats(data)
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to load dashboard')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { load() }, [])

  const handleSeed = async () => {
    setSeeding(true)
    try {
      const { data } = await graphApi.seed()
      toast.success(`Seed complete — ${data.statementsRun} statements executed`)
      load()
    } catch {
      toast.error('Seed failed. Check server logs.')
    } finally {
      setSeeding(false)
    }
  }

  return (
    <div>
      <Topbar title="Dashboard" subtitle="Developer Intelligence Graph — powered by CognoDB" />
      <div className="px-6 py-6 space-y-6 animate-fade-in">

        {/* Hero */}
        <div className="card bg-gradient-to-r from-accent-blue/5 via-bg-card to-accent-violet/5 border-accent-blue/20">
          <div className="flex items-start justify-between">
            <div>
              <h2 className="text-xl font-bold text-text-primary mb-1">
                Developer Skill & Project
                <span className="text-gradient"> Intelligence Graph</span>
              </h2>
              <p className="text-sm text-text-secondary max-w-xl">
                Explore relationships between developers, skills, projects, technologies and companies
                through native graph traversals on CognoDB — where relationships are first-class citizens.
              </p>
            </div>
            <button
              onClick={handleSeed}
              disabled={seeding}
              className="btn-ghost text-xs shrink-0"
            >
              <PlayCircle className="w-3.5 h-3.5" />
              {seeding ? 'Seeding…' : 'Seed Database'}
            </button>
          </div>
        </div>

        {/* Stats Grid */}
        <div>
          <p className="text-xs font-semibold text-text-muted uppercase tracking-widest mb-3">Graph Statistics</p>
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-6 gap-3">
            {loading ? (
              Array.from({ length: 6 }).map((_, i) => <SkeletonStatCard key={i} />)
            ) : error ? (
              <div className="col-span-6"><ErrorState message={error} onRetry={load} /></div>
            ) : (
              <>
                <StatCard icon={Users}    label="Developers"    value={stats?.totalDevelopers}    color="blue"    subtitle="across all companies" />
                <StatCard icon={Zap}      label="Skills"        value={stats?.totalSkills}         color="violet"  subtitle="unique skill nodes" />
                <StatCard icon={GitBranch} label="Projects"     value={stats?.totalProjects}       color="emerald" subtitle="real & in-progress" />
                <StatCard icon={Cpu}      label="Technologies"  value={stats?.totalTechnologies}   color="amber"   subtitle="stack items" />
                <StatCard icon={Building2} label="Companies"    value={stats?.totalCompanies}      color="cyan"    subtitle="employers / clients" />
                <StatCard icon={Link2}    label="Relationships" value={stats?.totalRelationships}  color="rose"    subtitle="total graph edges" />
              </>
            )}
          </div>
        </div>

        {/* Two-column widgets */}
        {!loading && !error && stats && (
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">

            {/* Top Skills */}
            <div className="card">
              <div className="flex items-center justify-between mb-4">
                <p className="section-title mb-0">Most In-Demand Skills</p>
                <Link to="/skills" className="text-xs text-accent-blue hover:underline flex items-center gap-1">
                  View all <ArrowRight className="w-3 h-3" />
                </Link>
              </div>
              <div className="space-y-2">
                {stats.topSkills?.map((skill, i) => (
                  <div key={skill.id} className="flex items-center gap-3">
                    <span className="text-xs text-text-muted w-4 tabular-nums">#{i + 1}</span>
                    <div className="flex-1 flex items-center gap-2">
                      <Badge label={skill.name} category={skill.category} />
                      <div className="flex-1 bg-bg-hover rounded-full h-1.5 overflow-hidden">
                        <div
                          className="h-full bg-accent-blue/60 rounded-full"
                          style={{ width: `${Math.min(100, (skill.developerCount / (stats.totalDevelopers || 1)) * 100)}%` }}
                        />
                      </div>
                    </div>
                    <span className="text-xs text-text-muted tabular-nums">{skill.developerCount} devs</span>
                  </div>
                ))}
              </div>
            </div>

            {/* Top Technologies */}
            <div className="card">
              <div className="flex items-center justify-between mb-4">
                <p className="section-title mb-0">Popular Technologies</p>
                <Link to="/technologies" className="text-xs text-accent-blue hover:underline flex items-center gap-1">
                  View all <ArrowRight className="w-3 h-3" />
                </Link>
              </div>
              <div className="space-y-2">
                {stats.topTechnologies?.map((tech, i) => (
                  <div key={tech.id} className="flex items-center gap-3">
                    <span className="text-xs text-text-muted w-4 tabular-nums">#{i + 1}</span>
                    <div className="flex-1 flex items-center gap-2">
                      <Badge label={tech.name} category={tech.category} />
                      <div className="flex-1 bg-bg-hover rounded-full h-1.5 overflow-hidden">
                        <div
                          className="h-full bg-accent-amber/60 rounded-full"
                          style={{ width: `${Math.min(100, (tech.projectCount / (stats.totalProjects || 1)) * 100)}%` }}
                        />
                      </div>
                    </div>
                    <span className="text-xs text-text-muted tabular-nums">{tech.projectCount} projects</span>
                  </div>
                ))}
              </div>
            </div>

            {/* Most Connected */}
            <div className="card lg:col-span-2">
              <div className="flex items-center justify-between mb-4">
                <p className="section-title mb-0">Most Connected Developers</p>
                <span className="badge badge-blue">Degree Centrality</span>
              </div>
              <div className="grid grid-cols-2 md:grid-cols-5 gap-3">
                {stats.mostConnectedDevelopers?.map((dev) => (
                  <Link key={dev.id} to={`/developers/${dev.id}`}>
                    <div className="card-hover flex flex-col items-center text-center p-3 gap-2">
                      <img
                        src={dev.avatarUrl || `https://api.dicebear.com/8.x/avataaars/svg?seed=${dev.name}`}
                        alt={dev.name}
                        className="w-10 h-10 rounded-full border border-bg-border"
                        onError={e => { e.target.src = `https://ui-avatars.com/api/?name=${dev.name}&background=131d35&color=3b82f6` }}
                      />
                      <div>
                        <p className="text-xs font-semibold text-text-primary truncate w-full">{dev.name.split(' ')[0]}</p>
                        <p className="text-[10px] text-text-muted truncate">{dev.title?.split(' ')[0]}</p>
                      </div>
                    </div>
                  </Link>
                ))}
              </div>
            </div>

          </div>
        )}

        {/* Graph Value Callout */}
        <div className="card border-accent-violet/20 bg-accent-violet/5">
          <div className="flex items-start gap-3">
            <Database className="w-5 h-5 text-accent-violet mt-0.5 shrink-0" />
            <div>
              <p className="text-sm font-semibold text-text-primary mb-1">Why a Graph Database?</p>
              <p className="text-xs text-text-secondary leading-relaxed">
                Relationships are first-class data here. Queries like "find developers who share skills 
                with Aman and have worked on projects using technologies also used by Aman" are 3-hop 
                graph traversals — elegant in Cypher, but 8 JOINs in SQL. CognoDB's native graph engine 
                makes these relationship-oriented questions efficient and readable.
              </p>
            </div>
          </div>
        </div>

      </div>
    </div>
  )
}
