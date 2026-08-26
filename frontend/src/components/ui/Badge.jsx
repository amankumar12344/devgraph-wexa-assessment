import clsx from 'clsx'

// categoryColor maps entity/skill categories to badge class names
const categoryMap = {
  // Skill categories
  backend:  'badge-blue',
  frontend: 'badge-violet',
  devops:   'badge-cyan',
  data:     'badge-emerald',
  mobile:   'badge-amber',
  design:   'badge-rose',
  // Technology categories
  framework: 'badge-blue',
  platform:  'badge-cyan',
  database:  'badge-emerald',
  cloud:     'badge-violet',
  tool:      'badge-amber',
  protocol:  'badge-rose',
  // Project domains
  fintech:    'badge-emerald',
  healthtech: 'badge-cyan',
  ecommerce:  'badge-blue',
  devtools:   'badge-violet',
  security:   'badge-rose',
  analytics:  'badge-amber',
  saas:       'badge-blue',
  ml:         'badge-emerald',
  // Status
  active:    'badge-emerald',
  completed: 'badge-blue',
  archived:  'badge-amber',
  // Misc
  lead:        'badge-violet',
  contributor: 'badge-blue',
  reviewer:    'badge-cyan',
}

export default function Badge({ label, category, className }) {
  const colorClass = categoryMap[category?.toLowerCase()] || 'badge-blue'
  return (
    <span className={clsx(colorClass, className)}>
      {label}
    </span>
  )
}
