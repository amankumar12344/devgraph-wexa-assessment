import { NavLink } from 'react-router-dom'
import {
  LayoutDashboard, Users, Network, Zap, Search,
  GitBranch, Layers, Cpu, ChevronRight
} from 'lucide-react'
import clsx from 'clsx'

const navItems = [
  { to: '/',          icon: LayoutDashboard, label: 'Dashboard',        end: true },
  { to: '/developers', icon: Users,          label: 'Developer Explorer' },
  { to: '/graph',      icon: Network,        label: 'Graph Explorer' },
  { to: '/skills',     icon: Zap,            label: 'Skill Intelligence' },
  { to: '/search',     icon: Search,         label: 'Global Search' },
]

const entityItems = [
  { to: '/projects',     icon: GitBranch, label: 'Projects' },
  { to: '/technologies', icon: Cpu,       label: 'Technologies' },
]

export default function Sidebar() {
  return (
    <aside className="w-60 shrink-0 flex flex-col bg-bg-surface border-r border-bg-border h-screen sticky top-0 overflow-y-auto">
      {/* Logo */}
      <div className="px-4 py-5 border-b border-bg-border">
        <div className="flex items-center gap-2.5">
          <div className="w-8 h-8 rounded-lg bg-gradient-to-br from-accent-blue to-accent-violet flex items-center justify-center">
            <Layers className="w-4 h-4 text-white" />
          </div>
          <div>
            <p className="text-sm font-bold text-text-primary tracking-tight">DevGraph</p>
            <p className="text-[10px] text-text-muted font-mono uppercase tracking-widest">Intelligence</p>
          </div>
        </div>
      </div>

      {/* Nav */}
      <nav className="flex-1 px-2 py-4 space-y-0.5">
        <p className="px-3 mb-2 text-[10px] font-semibold text-text-muted uppercase tracking-widest">
          Main
        </p>
        {navItems.map(({ to, icon: Icon, label, end }) => (
          <NavLink key={to} to={to} end={end}>
            {({ isActive }) => (
              <div className={clsx(isActive ? 'nav-item-active' : 'nav-item')}>
                <Icon className="w-4 h-4 shrink-0" />
                <span className="flex-1">{label}</span>
                {isActive && <ChevronRight className="w-3 h-3 opacity-60" />}
              </div>
            )}
          </NavLink>
        ))}

        <div className="divider" />
        <p className="px-3 mb-2 text-[10px] font-semibold text-text-muted uppercase tracking-widest">
          Entities
        </p>
        {entityItems.map(({ to, icon: Icon, label }) => (
          <NavLink key={to} to={to}>
            {({ isActive }) => (
              <div className={clsx(isActive ? 'nav-item-active' : 'nav-item')}>
                <Icon className="w-4 h-4 shrink-0" />
                <span className="flex-1">{label}</span>
              </div>
            )}
          </NavLink>
        ))}
      </nav>

      {/* Footer */}
      <div className="px-4 py-4 border-t border-bg-border">
        <div className="flex items-center gap-2">
          <div className="w-2 h-2 rounded-full bg-accent-emerald animate-pulse-slow" />
          <span className="text-[11px] text-text-muted font-mono">CognoDB Connected</span>
        </div>
        <p className="text-[10px] text-text-muted mt-1">WEXA AI Assessment · 2024</p>
      </div>
    </aside>
  )
}
