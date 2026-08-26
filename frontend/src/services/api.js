import axios from 'axios'
import toast from 'react-hot-toast'

const api = axios.create({
  baseURL: '/api',
  timeout: 15000,
  headers: { 'Content-Type': 'application/json' },
})

// Response interceptor — global error handling
api.interceptors.response.use(
  (response) => response,
  (error) => {
    const status  = error.response?.status
    const message = error.response?.data?.message

    if (status === 503) {
      toast.error('Graph database is temporarily unavailable. Please try again shortly.', { duration: 6000 })
    } else if (status === 404) {
      // Let components handle 404 individually — don't toast
    } else if (status >= 500) {
      toast.error('An unexpected server error occurred.')
    } else if (!error.response) {
      toast.error('Cannot reach the backend server. Is it running?')
    }

    return Promise.reject(error)
  }
)

// ── Developer API ──────────────────────────────────────────────
export const developerApi = {
  getAll:           (params = {}) => api.get('/developers', { params }),
  getById:          (id)          => api.get(`/developers/${id}`),
  getProfile:       (id)          => api.get(`/developers/${id}/profile`),
  getSimilar:       (id, limit=8) => api.get(`/developers/${id}/similar`, { params: { limit } }),
  getCollaborators: (id)          => api.get(`/developers/${id}/collaborators`),
  getGraph:         (id)          => api.get(`/developers/${id}/graph`),
}

// ── Skill API ──────────────────────────────────────────────────
export const skillApi = {
  getAll:    ()   => api.get('/skills'),
  getById:   (id) => api.get(`/skills/${id}`),
}

// ── Project API ────────────────────────────────────────────────
export const projectApi = {
  getAll:  ()   => api.get('/projects'),
  getById: (id) => api.get(`/projects/${id}`),
}

// ── Technology API ─────────────────────────────────────────────
export const technologyApi = {
  getAll: () => api.get('/technologies'),
}

// ── Graph / Meta API ───────────────────────────────────────────
export const graphApi = {
  health:        ()     => api.get('/health'),
  dashboard:     ()     => api.get('/dashboard'),
  search:        (q)    => api.get('/graph/search', { params: { query: q } }),
  awkwardQuery:  (name) => api.get('/graph/awkward-query', { params: { name } }),
  seed:          ()     => api.post('/seed'),
}

export default api
