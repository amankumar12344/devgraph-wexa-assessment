import { AlertCircle, RefreshCw } from 'lucide-react'

export default function ErrorState({ message, onRetry }) {
  return (
    <div className="flex flex-col items-center justify-center py-20 text-center">
      <div className="w-12 h-12 rounded-full bg-accent-rose/10 border border-accent-rose/20 flex items-center justify-center mb-4">
        <AlertCircle className="w-6 h-6 text-accent-rose" />
      </div>
      <h3 className="text-sm font-semibold text-text-primary mb-1">Something went wrong</h3>
      <p className="text-xs text-text-muted max-w-xs mb-4">
        {message || 'An unexpected error occurred. Please try again.'}
      </p>
      {onRetry && (
        <button onClick={onRetry} className="btn-ghost text-xs gap-1.5">
          <RefreshCw className="w-3.5 h-3.5" />
          Retry
        </button>
      )}
    </div>
  )
}
