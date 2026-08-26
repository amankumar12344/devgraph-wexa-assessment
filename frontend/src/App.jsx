import { Routes, Route } from 'react-router-dom'
import Layout from './components/layout/Layout.jsx'
import Dashboard from './pages/Dashboard.jsx'
import DeveloperExplorer from './pages/DeveloperExplorer.jsx'
import DeveloperDetail from './pages/DeveloperDetail.jsx'
import GraphExplorer from './pages/GraphExplorer.jsx'
import SkillIntelligence from './pages/SkillIntelligence.jsx'
import Technologies from './pages/Technologies.jsx'
import Projects from './pages/Projects.jsx'
import SearchResults from './pages/SearchResults.jsx'

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Layout />}>
        <Route index element={<Dashboard />} />
        <Route path="developers" element={<DeveloperExplorer />} />
        <Route path="developers/:id" element={<DeveloperDetail />} />
        <Route path="graph" element={<GraphExplorer />} />
        <Route path="skills" element={<SkillIntelligence />} />
        <Route path="technologies" element={<Technologies />} />
        <Route path="projects" element={<Projects />} />
        <Route path="search" element={<SearchResults />} />
      </Route>
    </Routes>
  )
}
