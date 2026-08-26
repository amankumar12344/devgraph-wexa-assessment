# Developer Skill & Project Intelligence Graph

> A production-quality graph database application built for the WEXA AI take-home assessment.
> Powered by **CognoDB** (openCypher over Bolt), **Spring Boot 3**, and **React + Vite + Tailwind CSS**.

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Problem Statement](#2-problem-statement)
3. [Why Graph Database?](#3-why-graph-database)
4. [Key Features](#4-key-features)
5. [Technology Stack](#5-technology-stack)
6. [Architecture](#6-architecture)
7. [Graph Data Model](#7-graph-data-model)
8. [Graph Diagram](#8-graph-diagram)
9. [API Documentation](#9-api-documentation)
10. [Important Cypher Queries](#10-important-cypher-queries)
11. [Multi-Hop Traversal Explanation](#11-multi-hop-traversal-explanation)
12. [Relationally-Awkward Query Explanation](#12-relationally-awkward-query-explanation)
13. [Local Setup](#13-local-setup)
14. [CognoDB Setup](#14-cognodb-setup)
15. [Environment Variables](#15-environment-variables)
16. [Seed Data Instructions](#16-seed-data-instructions)
17. [Running Backend](#17-running-backend)
18. [Running Frontend](#18-running-frontend)
19. [Testing](#19-testing)
20. [Screenshots](#20-screenshots)
21. [Hosted Demo](#21-hosted-demo)
22. [Known Limitations](#22-known-limitations)
23. [Future Improvements](#23-future-improvements)

---

## 1. Project Overview

**DevGraph** is a "Developer Skill & Project Intelligence Graph" — an application that lets non-technical users explore relationships between developers, skills, projects, technologies, and companies.

The application is intentionally graph-first: every core product feature relies on a multi-hop graph traversal. No feature could be implemented as simply or efficiently using a relational database.

---

## 2. Problem Statement

Engineering hiring managers and team leads need to answer questions like:

- *Who are the most connected developers on our team?*
- *Who shares skills with Aman and has also worked with his technology stack?*
- *What skill gaps does a developer have based on the projects they've worked on?*
- *Which technologies are most popular across our active projects?*

These questions are inherently relational — they require navigating a network of connections, not querying isolated rows. A graph database models this problem space naturally.

---

## 3. Why Graph Database?

### The Core Argument

In a property graph, **relationships are first-class citizens** — stored as native edges with their own properties, not derived via JOIN operations.

Consider this question:

> *"Find developers who share skills with Aman AND have worked on projects using technologies also used by Aman."*

**In SQL (PostgreSQL):**
```sql
SELECT DISTINCT c.*
FROM developers target
JOIN developer_skills ds1      ON target.id = ds1.developer_id   -- target's skills
JOIN skills s                  ON ds1.skill_id = s.id
JOIN developer_skills ds2      ON s.id = ds2.skill_id            -- shared skill
JOIN developers c              ON ds2.developer_id = c.id AND c.id != target.id
JOIN developer_projects dp1    ON target.id = dp1.developer_id   -- target's projects
JOIN projects p1               ON dp1.project_id = p1.id
JOIN project_technologies pt1  ON p1.id = pt1.project_id         -- target's techs
JOIN technologies t            ON pt1.technology_id = t.id
JOIN project_technologies pt2  ON t.id = pt2.technology_id       -- shared tech
JOIN projects p2               ON pt2.project_id = p2.id
JOIN developer_projects dp2    ON p2.id = dp2.project_id AND dp2.developer_id = c.id
WHERE target.name = 'Aman Kumar'
GROUP BY c.id
HAVING COUNT(DISTINCT s.id) > 0 AND COUNT(DISTINCT t.id) > 0;
```
**That is 10 JOINs across 8 tables.**

**In Cypher (CognoDB):**
```cypher
MATCH (target:Developer {name: $name})-[:HAS_SKILL]->(s:Skill)<-[:HAS_SKILL]-(candidate:Developer)
WHERE candidate <> target
WITH target, candidate, COUNT(DISTINCT s) AS sharedSkills, COLLECT(DISTINCT s.name) AS skillOverlap
MATCH (target)-[:WORKED_ON]->(:Project)-[:USES]->(tech:Technology)
      <-[:USES]-(:Project)<-[:WORKED_ON]-(candidate)
RETURN candidate, sharedSkills, COUNT(DISTINCT tech) AS sharedTech, skillOverlap
ORDER BY sharedSkills DESC, sharedTech DESC
```

**Three traversal hops. Reads like English. No JOIN tables needed.**

### Additional Graph Advantages in This Domain

| Problem | Relational | Graph |
|---------|------------|-------|
| Developer similarity ranking | 4+ JOIN chains + HAVING | 3-hop traversal with scoring |
| Skill gap analysis | NOT EXISTS subquery | `WHERE NOT (d)-[:HAS_SKILL]->(s)` |
| Degree centrality | COUNT across all association tables | `SIZE([(d)--() \| 1])` |
| 2nd-degree collaborators | Self-join with intermediate table | `[:COLLABORATED_WITH*1..2]` |
| Graph visualisation data | Separate queries per entity type | Single OPTIONAL MATCH branch |

---

## 4. Key Features

| Feature | Description |
|---------|-------------|
| 🔍 **Developer Explorer** | Search, filter by skill/technology, view profiles |
| 🧠 **Graph Visualisation** | 2-hop graph canvas with node/edge type colour-coding |
| 💡 **Skill Intelligence** | Direct skills + skill gaps discovered through project requirements |
| 👥 **Similar Developers** | 3-hop ranked recommendation (score = 2×skills + tech) |
| ⭐ **Awkward Query Demo** | The relationally-awkward query with live results and SQL comparison |
| 📊 **Dashboard** | Stats, top skills/tech widgets, most connected developers |
| 🔎 **Global Search** | Cross-entity UNION search — developers, skills, projects, technologies |
| 🌱 **Seed API** | One-click database seeding from the UI |

---

## 5. Technology Stack

### Backend
| Component | Technology |
|-----------|------------|
| Runtime   | Java 21 |
| Framework | Spring Boot 3.2 |
| DB Driver | Neo4j Java Driver 5.20 (Bolt protocol) |
| Build     | Maven |
| Testing   | JUnit 5 + Mockito |

### Database
| Component | Technology |
|-----------|------------|
| Database  | CognoDB (cloud-managed) |
| Query Language | openCypher |
| Protocol  | Bolt v5.0–5.4 |

### Frontend
| Component | Technology |
|-----------|------------|
| Framework | React 18 |
| Build     | Vite 5 |
| Styling   | Tailwind CSS 3 |
| HTTP      | Axios |
| Routing   | React Router v6 |
| Graph Viz | react-force-graph-2d |
| Toasts    | react-hot-toast |

---

## 6. Architecture

```
┌─────────────────────────────────────────────┐
│              React + Vite Frontend           │
│  Dashboard │ Explorer │ Graph │ Search       │
└──────────────────────┬──────────────────────┘
                       │ REST/JSON (Axios)
                       ▼
┌─────────────────────────────────────────────┐
│         Spring Boot REST API (:8080)         │
│  ┌──────────┐  ┌──────────┐  ┌───────────┐ │
│  │Controller│→ │ Service  │→ │Repository │ │
│  └──────────┘  └──────────┘  └───────────┘ │
│                              │ Cypher Queries│
└──────────────────────────────┼──────────────┘
                               │ Bolt Protocol
                               ▼
┌─────────────────────────────────────────────┐
│              CognoDB Cloud                   │
│         bolt+s://db-xxx.cognodb.cloud        │
└─────────────────────────────────────────────┘
```

### Layer Responsibilities

| Layer | Responsibility |
|-------|---------------|
| **Controller** | HTTP only — parse params, return status codes |
| **Service** | Business logic — enrich profiles, filter results, validate existence |
| **Repository** | All Cypher queries — parameterised, zero string concatenation |
| **DTO** | Decouple API surface from graph model internals |
| **GlobalExceptionHandler** | Never expose stack traces — friendly messages + server-side logs |

---

## 7. Graph Data Model

### Nodes

| Label | Properties |
|-------|-----------|
| `Developer` | `id`, `name`, `title`, `experienceYears`, `location`, `email`, `bio`, `githubHandle`, `avatarUrl` |
| `Skill` | `id`, `name`, `category` (frontend/backend/devops/data/mobile), `level` (beginner/intermediate/expert) |
| `Project` | `id`, `name`, `description`, `domain`, `status`, `year` |
| `Technology` | `id`, `name`, `category` (framework/platform/database/cloud/tool), `version` |
| `Company` | `id`, `name`, `industry`, `location`, `size`, `founded` |

### Relationships

| Relationship | From → To | Properties |
|-------------|----------|-----------|
| `HAS_SKILL` | Developer → Skill | `proficiency` (1–10), `yearsUsed`, `endorsements` |
| `WORKED_ON` | Developer → Project | `role` (lead/contributor/reviewer), `startDate`, `endDate`, `contribution` |
| `USES` | Project → Technology | `purpose` (primary/secondary), `since` |
| `WORKED_AT` | Developer → Company | `startYear`, `endYear` (null=current), `employmentType` |
| `REQUIRES_SKILL` | Project → Skill | `importance` (critical/nice-to-have), `minLevel` |
| `COLLABORATED_WITH` | Developer ↔ Developer | `projectCount`, `since` |

---

## 8. Graph Diagram

```mermaid
graph LR
    DEV[👤 Developer] -->|HAS_SKILL\nproficiency, yearsUsed| SK[🎯 Skill]
    DEV -->|WORKED_ON\nrole, contribution| PROJ[📁 Project]
    DEV -->|WORKED_AT\nstartYear, endYear| COMP[🏢 Company]
    DEV -->|COLLABORATED_WITH\nprojectCount| DEV
    PROJ -->|USES\npurpose| TECH[⚙️ Technology]
    PROJ -->|REQUIRES_SKILL\nimportance| SK
```

---

## 9. API Documentation

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/health` | Database connectivity check |
| GET | `/api/dashboard` | All dashboard stats |
| GET | `/api/developers` | List all (supports `?query=`, `?skill=`, `?technology=`) |
| GET | `/api/developers/{id}` | Developer by ID |
| GET | `/api/developers/{id}/profile` | Full graph profile (skills + projects + companies + gaps) |
| GET | `/api/developers/{id}/similar?limit=8` | Ranked similar developers |
| GET | `/api/developers/{id}/collaborators` | 1–2 hop collaborators |
| GET | `/api/developers/{id}/graph` | Nodes + edges for visualisation |
| GET | `/api/skills` | All skills with developer counts |
| GET | `/api/projects` | All projects |
| GET | `/api/projects/{id}` | Project detail with tech and skills |
| GET | `/api/technologies` | All technologies |
| GET | `/api/graph/search?query=` | Cross-entity UNION search |
| GET | `/api/graph/awkward-query?name=` | Relationally-awkward query demo |
| POST | `/api/seed` | Populate database from seed.cypher |

---

## 10. Important Cypher Queries

### Developer Profile (1-hop, single round-trip)
```cypher
MATCH (d:Developer {id: $id})
OPTIONAL MATCH (d)-[hs:HAS_SKILL]->(s:Skill)
OPTIONAL MATCH (d)-[wo:WORKED_ON]->(p:Project)
OPTIONAL MATCH (d)-[wa:WORKED_AT]->(c:Company)
RETURN d,
       collect(DISTINCT {skill: s, rel: hs}) AS skillData,
       collect(DISTINCT {project: p, rel: wo}) AS projectData,
       collect(DISTINCT {company: c, rel: wa}) AS companyData
```
*Single Bolt round-trip returns the complete profile. In SQL this is 3 separate JOIN queries.*

### Skill Gap Analysis (2-hop, negative pattern)
```cypher
MATCH (d:Developer {id: $id})-[:WORKED_ON]->(p:Project)-[:REQUIRES_SKILL]->(s:Skill)
WHERE NOT (d)-[:HAS_SKILL]->(s)
RETURN DISTINCT s.id, s.name, s.category, p.name AS discoveredVia
```
*`WHERE NOT` is a negative pattern — finds skills connected to the developer's projects but NOT connected to the developer directly.*

### Similar Developer Recommendation (3-hop, ranked)
```cypher
MATCH (target:Developer {id: $id})-[:HAS_SKILL]->(s:Skill)<-[:HAS_SKILL]-(candidate:Developer)
WHERE target <> candidate
WITH target, candidate, COUNT(DISTINCT s) AS sharedSkills, COLLECT(DISTINCT s.name) AS sharedSkillNames
OPTIONAL MATCH (target)-[:WORKED_ON]->(:Project)-[:USES]->(tech:Technology)
               <-[:USES]-(:Project)<-[:WORKED_ON]-(candidate)
WITH candidate, sharedSkills, sharedSkillNames,
     COUNT(DISTINCT tech) AS sharedTech, COLLECT(DISTINCT tech.name) AS sharedTechNames
RETURN candidate, sharedSkills, sharedTech, sharedSkillNames, sharedTechNames,
       (sharedSkills * 2 + sharedTech) AS score
ORDER BY score DESC LIMIT $limit
```

### 2nd-degree Collaborators
```cypher
MATCH (d:Developer {id: $id})-[:COLLABORATED_WITH*1..2]-(collaborator:Developer)
WHERE d <> collaborator
RETURN DISTINCT collaborator ORDER BY collaborator.name
```
*Variable-length paths `[*1..2]` traverse 1 or 2 hops. Equivalent of SQL self-JOIN with UNION.*

---

## 11. Multi-Hop Traversal Explanation

### 2-Hop: Skill Gap via Projects
```
Developer -[:WORKED_ON]-> Project -[:REQUIRES_SKILL]-> Skill
         AND NOT (Developer)-[:HAS_SKILL]->(Skill)
```
The developer is an intermediate: we pass through their projects to discover required skills they don't have. Project is a pure bridge node.

### 3-Hop: Technology Reach via Collaboration
```
Developer -[:COLLABORATED_WITH]-> Developer -[:WORKED_ON]-> Project -[:USES]-> Technology
```
"What technologies are being used by developers Aman has collaborated with?" — 3 hops, zero JOINs.

### Variable-depth: Collaboration Network
```
Developer -[:COLLABORATED_WITH*1..2]-> Developer
```
*1..2 means: find collaborators of my collaborators as well.* The depth is parameterised — `*1..3` would extend to 3rd-degree connections.

---

## 12. Relationally-Awkward Query Explanation

### The Query
> *"Find developers who share skills with Aman AND have worked on projects using technologies also used by Aman."*

### Why it's Awkward in SQL
This requires two simultaneous multi-table JOIN chains that must be INTERSECTED:

1. **Skill overlap chain**: `developers → developer_skills → skills ← developer_skills ← developers` (4 JOINs)
2. **Tech overlap chain**: `developers → developer_projects → projects → project_technologies → technologies ← project_technologies ← projects ← developer_projects ← developers` (8 JOINs)

Both must be combined with `HAVING COUNT(DISTINCT s.id) > 0 AND COUNT(DISTINCT t.id) > 0`.

### Why it's Natural in Cypher
```cypher
MATCH (target:Developer {name: $name})-[:HAS_SKILL]->(s:Skill)<-[:HAS_SKILL]-(candidate:Developer)
WHERE candidate <> target
WITH target, candidate, COUNT(DISTINCT s) AS sharedSkills, COLLECT(DISTINCT s.name) AS skillOverlap
MATCH (target)-[:WORKED_ON]->(:Project)-[:USES]->(tech:Technology)
      <-[:USES]-(:Project)<-[:WORKED_ON]-(candidate)
WITH target, candidate, sharedSkills, skillOverlap,
     COUNT(DISTINCT tech) AS sharedTech, COLLECT(DISTINCT tech.name) AS techOverlap
WHERE sharedSkills > 0 AND sharedTech > 0
RETURN candidate, sharedSkills, sharedTech, skillOverlap, techOverlap
ORDER BY sharedSkills DESC, sharedTech DESC
```
The query reads as a traversal description. The `WITH` clause acts as an intermediate aggregation checkpoint — preventing Cartesian explosion between the two pattern matches.

---

## 13. Local Setup

### Prerequisites
- Java 21 (JDK)
- Maven 3.9+
- Node.js 20+ and npm
- CognoDB account (free tier available at [cognodb.com](https://cognodb.com))

### Clone and Configure
```bash
git clone https://github.com/yourname/devgraph.git
cd devgraph

# Backend
cp backend/.env.example backend/.env
# Edit backend/.env with your CognoDB credentials

# Frontend (no secrets needed for local dev — uses Vite proxy)
cd frontend && cp .env.example .env
```

---

## 14. CognoDB Setup

1. Sign up at [cognodb.com](https://cognodb.com) (free, no credit card required)
2. Create a new `c0` instance (0.5 vCPU, 512 MB, 1 GB storage)
3. Copy the **Bolt URI** (format: `bolt+s://db-xxxx.databases.cognodb.cloud`)
4. Copy the **password** (shown only once — store it securely)
5. Update your `.env` file with these credentials

> **Note**: CognoDB is fully compatible with the official Neo4j Java Driver — no custom code required.

---

## 15. Environment Variables

### Backend (`backend/.env`)
```env
COGNODB_URI=bolt+s://db-your-instance-id.databases.cognodb.cloud
COGNODB_USERNAME=cognodb
COGNODB_PASSWORD=your-password
COGNODB_POOL_SIZE=10
COGNODB_TIMEOUT_MS=5000
CORS_ALLOWED_ORIGINS=http://localhost:5173
PORT=8080
```

### Frontend (`frontend/.env`)
```env
VITE_API_BASE_URL=http://localhost:8080
```

---

## 16. Seed Data Instructions

The seed script creates:
- 15 developers (realistic names, titles, locations)
- 20 skills (backend, frontend, devops, data, mobile)
- 15 projects (fintech, healthtech, ecommerce, devtools)
- 15 technologies (Spring Boot, React, Kafka, Kubernetes, etc.)
- 8 companies
- ~150 relationships

### Option A — Via API (easiest)
```bash
curl -X POST http://localhost:8080/api/seed
```
Or click **"Seed Database"** on the dashboard.

### Option B — Via Cypher Shell
```bash
cat backend/src/main/resources/seed/seed.cypher | cypher-shell -u cognodb -p <password> --uri bolt+s://...
```

All MERGE statements — safe to re-run without duplicates.

---

## 17. Running Backend

```bash
cd backend

# Option 1: Set env vars inline
COGNODB_URI=bolt+s://... COGNODB_USERNAME=cognodb COGNODB_PASSWORD=... mvn spring-boot:run

# Option 2: Use a .env file with dotenv-maven-plugin (configured in pom.xml)
mvn spring-boot:run

# Verify
curl http://localhost:8080/api/health
```

Expected response:
```json
{ "status": "UP", "database": "CONNECTED", "service": "DevGraph API" }
```

---

## 18. Running Frontend

```bash
cd frontend
npm install
npm run dev
# → http://localhost:5173
```

The Vite dev server proxies all `/api/*` requests to `http://localhost:8080`.

---

## 19. Testing

```bash
cd backend
mvn test
```

Tests cover:
- `DeveloperServiceTest` — business logic, zero-score filtering, profile enrichment
- `DeveloperControllerTest` — HTTP status codes, no stack trace exposure, 404 handling

---

## 20. Screenshots

> *Add screenshots after local setup:*
> - Dashboard with stats cards
> - Developer profile with skill proficiency bars
> - Graph canvas with coloured nodes
> - Awkward query results panel

---

## 21. Hosted Demo

> **Frontend**: https://devgraph.vercel.app (deploy instructions below)
>
> **Backend**: https://devgraph-api.onrender.com
>
> **Screen Recording**: [Loom link — add after recording]

### Deploy Frontend to Vercel
```bash
cd frontend
npx vercel --prod
# Set VITE_API_BASE_URL=https://devgraph-api.onrender.com in Vercel env settings
```

### Deploy Backend to Render
1. Connect GitHub repo to Render
2. Set runtime: **Java 21**
3. Build command: `cd backend && mvn package -DskipTests`
4. Start command: `java -jar backend/target/devgraph-1.0.0.jar`
5. Add all environment variables in the Render dashboard

---

## 22. Known Limitations

- CognoDB free `c0` tier cold-starts after inactivity (~30s first request)
- Full-text search uses `CONTAINS` (linear scan) — production would use full-text indexes
- Graph visualisation performance degrades beyond ~200 nodes (switch to WebGL renderer at scale)
- `COLLABORATED_WITH` edges are hand-modelled in seed data; production would derive them from shared project participation

---

## 23. Future Improvements

| Improvement | Impact |
|-------------|--------|
| CognoDB full-text index for search | O(log n) search vs. O(n) CONTAINS |
| Pagination on developer/project lists | Scalability for large datasets |
| Graph community detection (Louvain) | Cluster developers by skill communities |
| Authentication (JWT) | Protect seed endpoint and write operations |
| WebGL renderer (Sigma.js) | Handle 1000+ node graphs |
| Real-time updates (WebSocket) | Push graph changes to connected UI clients |
| Export to CSV/GraphML | Interoperability with analysis tools |

---

## Interview Defence Notes

| Question | Answer |
|----------|--------|
| **Why CognoDB?** | Assignment specification + Bolt/Cypher compatible — zero driver changes vs Neo4j |
| **Why graph vs MySQL?** | Relationships are the product. 8 JOINs → 3 Cypher hops |
| **Why raw driver vs Spring Data Neo4j?** | SDN hides Cypher — this assignment needs visible, intentional queries |
| **Why Controller → Service → Repository?** | Single responsibility. Controllers only touch HTTP. Services only touch business rules. Repositories only own Cypher. |
| **How is injection prevented?** | Every query uses `Map.of("param", value)` parameters — never string concatenation |
| **How does error handling work?** | `@RestControllerAdvice` catches all exceptions. Neo4j driver exceptions → 503. No stack traces in responses. |
| **How would this scale?** | CognoDB managed scaling + read replicas, pagination, full-text indexes, caching (Redis) |
