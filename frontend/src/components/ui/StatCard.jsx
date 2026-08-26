import { TrendingUp } from 'lucide-react'
import clsx from 'clsx'

const colorMap = {
  blue:    { bg: 'bg-accent-blue/10',    border: 'border-accent-blue/20',    text: 'text-accent-blue',    icon: 'bg-accent-blue/20' },
  violet:  { bg: 'bg-accent-violet/10',  border: 'border-accent-violet/20',  text: 'text-accent-violet',  icon: 'bg-accent-violet/20' },
  cyan:    { bg: 'bg-accent-cyan/10',    border: 'border-accent-cyan/20',    text: 'text-accent-cyan',    icon: 'bg-accent-cyan/20' },
  emerald: { bg: 'bg-accent-emerald/10', border: 'border-accent-emerald/20', text: 'text-accent-emerald', icon: 'bg-accent-emerald/20' },
  amber:   { bg: 'bg-accent-amber/10',   border: 'border-accent-amber/20',   text: 'text-accent-amber',   icon: 'bg-accent-amber/20' },
  rose:    { bg: 'bg-accent-rose/10',    border: 'border-accent-rose/20',    text: 'text-accent-rose',    icon: 'bg-accent-rose/20' },
}

export default function StatCard({ icon: Icon = TrendingUp, label, value, subtitle, color = 'blue' }) {
  const c = colorMap[color] || colorMap.blue
  return (
    <div className={clsx('card border', c.border, 'hover:shadow-lg transition-all duration-200')}>
      <div className="flex items-start justify-between mb-3">
        <div className={clsx('w-8 h-8 rounded-lg flex items-center justify-center', c.icon)}>
          <Icon className={clsx('w-4 h-4', c.text)} />
        </div>
      </div>
      <p className="stat-number">{value?.toLocaleString() ?? '—'}</p>
      <p className="text-xs font-medium text-text-secondary mt-0.5">{label}</p>
      {subtitle && <p className="text-[11px] text-text-muted mt-1">{subtitle}</p>}
    </div>
  )
}
