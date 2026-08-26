export function SkeletonCard({ lines = 3 }) {
  return (
    <div className="card animate-pulse">
      <div className="skeleton h-4 w-32 mb-3 rounded" />
      {Array.from({ length: lines }).map((_, i) => (
        <div key={i} className={`skeleton h-3 rounded mb-2 ${i === lines - 1 ? 'w-3/4' : 'w-full'}`} />
      ))}
    </div>
  )
}

export function SkeletonStatCard() {
  return (
    <div className="card animate-pulse">
      <div className="skeleton h-3 w-20 mb-3 rounded" />
      <div className="skeleton h-8 w-16 mb-1 rounded" />
      <div className="skeleton h-2.5 w-28 rounded" />
    </div>
  )
}

export function SkeletonList({ count = 5 }) {
  return (
    <div className="space-y-3">
      {Array.from({ length: count }).map((_, i) => (
        <SkeletonCard key={i} lines={2} />
      ))}
    </div>
  )
}

export function SkeletonProfile() {
  return (
    <div className="space-y-6 animate-pulse">
      <div className="card flex items-center gap-4">
        <div className="skeleton w-16 h-16 rounded-full" />
        <div className="flex-1">
          <div className="skeleton h-5 w-48 mb-2 rounded" />
          <div className="skeleton h-3 w-32 mb-1 rounded" />
          <div className="skeleton h-3 w-24 rounded" />
        </div>
      </div>
      <div className="grid grid-cols-3 gap-4">
        {[0, 1, 2].map(i => <SkeletonStatCard key={i} />)}
      </div>
      <SkeletonList count={4} />
    </div>
  )
}
