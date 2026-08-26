import { Link } from 'react-router-dom'
import { Users, Star, Zap } from 'lucide-react'
import Badge from '../ui/Badge.jsx'

export default function SimilarDeveloperCard({ data }) {
  const { developer, sharedSkills, sharedTechnologies, score, sharedSkillNames, sharedTechNames } = data

  return (
    <div className="card-hover animate-slide-up">
      <div className="flex items-center gap-3 mb-3">
        <img
          src={developer.avatarUrl || `https://api.dicebear.com/8.x/avataaars/svg?seed=${developer.name}`}
          alt={developer.name}
          className="w-9 h-9 rounded-full border border-bg-border"
          onError={e => { e.target.src = `https://ui-avatars.com/api/?name=${developer.name}&background=131d35&color=8b5cf6` }}
        />
        <div className="flex-1 min-w-0">
          <Link to={`/developers/${developer.id}`}>
            <p className="text-sm font-semibold text-text-primary hover:text-accent-blue transition-colors truncate">
              {developer.name}
            </p>
          </Link>
          <p className="text-xs text-text-muted truncate">{developer.title}</p>
        </div>
        {/* Score badge */}
        <div className="flex items-center gap-1 px-2 py-0.5 rounded-full bg-accent-violet/10 border border-accent-violet/20">
          <Star className="w-3 h-3 text-accent-violet" />
          <span className="text-xs font-bold text-accent-violet">{score}</span>
        </div>
      </div>

      {/* Overlap stats */}
      <div className="flex gap-4 text-xs text-text-muted mb-3">
        <span className="flex items-center gap-1">
          <Zap className="w-3 h-3 text-accent-blue" />
          {sharedSkills} shared skills
        </span>
        <span className="flex items-center gap-1">
          <Users className="w-3 h-3 text-accent-cyan" />
          {sharedTechnologies} shared tech
        </span>
      </div>

      {/* Skill overlap preview */}
      {sharedSkillNames?.length > 0 && (
        <div className="flex flex-wrap gap-1">
          {sharedSkillNames.slice(0, 3).map(s => (
            <Badge key={s} label={s} category="backend" />
          ))}
          {sharedSkillNames.length > 3 && (
            <span className="badge bg-bg-hover text-text-muted">+{sharedSkillNames.length - 3}</span>
          )}
        </div>
      )}
    </div>
  )
}
