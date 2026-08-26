import { PackageSearch } from 'lucide-react'

export default function EmptyState({ icon: Icon = PackageSearch, title, description, action }) {
  return (
    <div className="flex flex-col items-center justify-center py-20 text-center">
      <div className="w-12 h-12 rounded-full bg-bg-hover border border-bg-border flex items-center justify-center mb-4">
        <Icon className="w-6 h-6 text-text-muted" />
      </div>
      <h3 className="text-sm font-semibold text-text-primary mb-1">{title || 'Nothing here yet'}</h3>
      <p className="text-xs text-text-muted max-w-xs mb-4">{description}</p>
      {action}
    </div>
  )
}
