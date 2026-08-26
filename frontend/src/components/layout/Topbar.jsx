import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { Search, Bell, Github } from 'lucide-react'

export default function Topbar({ title, subtitle }) {
  const [query, setQuery] = useState('')
  const navigate = useNavigate()

  const handleSearch = (e) => {
    e.preventDefault()
    if (query.trim()) {
      navigate(`/search?q=${encodeURIComponent(query.trim())}`)
      setQuery('')
    }
  }

  return (
    <header className="sticky top-0 z-30 bg-bg-surface/80 backdrop-blur-md border-b border-bg-border px-6 py-3 flex items-center justify-between gap-4">
      {/* Page Title */}
      <div>
        <h1 className="text-sm font-semibold text-text-primary">{title}</h1>
        {subtitle && <p className="text-xs text-text-muted">{subtitle}</p>}
      </div>

      {/* Global Search */}
      <form onSubmit={handleSearch} className="flex-1 max-w-sm">
        <div className="relative">
          <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-3.5 h-3.5 text-text-muted" />
          <input
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            placeholder="Search developers, skills, projects…"
            className="input-base pl-8 py-1.5 text-xs"
          />
        </div>
      </form>

      {/* Right Actions */}
      <div className="flex items-center gap-2">
        <a
          href="https://github.com"
          target="_blank"
          rel="noopener noreferrer"
          className="p-1.5 rounded-lg text-text-muted hover:text-text-primary hover:bg-bg-hover transition-colors"
        >
          <Github className="w-4 h-4" />
        </a>
      </div>
    </header>
  )
}
