import { Link } from 'react-router-dom'
import { MapPin, Briefcase, Star, ArrowRight } from 'lucide-react'
import Badge from '../ui/Badge.jsx'

export default function DeveloperCard({ developer, skills = [] }) {
  const { id, name, title, experienceYears, location, avatarUrl, githubHandle } = developer

  return (
    <Link to={`/developers/${id}`}>
      <div className="card-hover group cursor-pointer animate-fade-in">
        {/* Avatar + name row */}
        <div className="flex items-center gap-3 mb-4">
          <img
            src={avatarUrl || `https://api.dicebear.com/8.x/avataaars/svg?seed=${name}`}
            alt={name}
            className="w-10 h-10 rounded-full border border-bg-border bg-bg-hover"
            onError={e => { e.target.src = `https://ui-avatars.com/api/?name=${name}&background=131d35&color=3b82f6` }}
          />
          <div className="flex-1 min-w-0">
            <p className="text-sm font-semibold text-text-primary truncate">{name}</p>
            <p className="text-xs text-text-muted truncate">{title}</p>
          </div>
          <ArrowRight className="w-4 h-4 text-text-muted opacity-0 group-hover:opacity-100 transition-opacity" />
        </div>

        {/* Meta */}
        <div className="flex items-center gap-3 text-xs text-text-muted mb-3">
          {location && (
            <span className="flex items-center gap-1">
              <MapPin className="w-3 h-3" />
              {location}
            </span>
          )}
          {experienceYears > 0 && (
            <span className="flex items-center gap-1">
              <Briefcase className="w-3 h-3" />
              {experienceYears}y exp
            </span>
          )}
        </div>

        {/* Skill badges */}
        {skills.length > 0 && (
          <div className="flex flex-wrap gap-1.5">
            {skills.slice(0, 4).map(skill => (
              <Badge key={skill.id || skill.name} label={skill.name} category={skill.category} />
            ))}
            {skills.length > 4 && (
              <span className="badge bg-bg-hover text-text-muted">+{skills.length - 4}</span>
            )}
          </div>
        )}
      </div>
    </Link>
  )
}
