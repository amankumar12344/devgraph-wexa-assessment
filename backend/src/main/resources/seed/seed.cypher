// ============================================================
// DevGraph Seed Data — CognoDB / Neo4j Compatible Cypher
// ============================================================
// Run this script once to populate your CognoDB instance.
// All MERGE statements are idempotent — safe to re-run.
// ============================================================

// ── CONSTRAINTS & INDEXES ────────────────────────────────────
CREATE CONSTRAINT developer_id IF NOT EXISTS FOR (d:Developer) REQUIRE d.id IS UNIQUE;
CREATE CONSTRAINT skill_id     IF NOT EXISTS FOR (s:Skill)     REQUIRE s.id IS UNIQUE;
CREATE CONSTRAINT project_id   IF NOT EXISTS FOR (p:Project)   REQUIRE p.id IS UNIQUE;
CREATE CONSTRAINT technology_id IF NOT EXISTS FOR (t:Technology) REQUIRE t.id IS UNIQUE;
CREATE CONSTRAINT company_id   IF NOT EXISTS FOR (c:Company)   REQUIRE c.id IS UNIQUE;

CREATE INDEX developer_name    IF NOT EXISTS FOR (d:Developer)  ON (d.name);
CREATE INDEX skill_name        IF NOT EXISTS FOR (s:Skill)      ON (s.name);
CREATE INDEX skill_category    IF NOT EXISTS FOR (s:Skill)      ON (s.category);
CREATE INDEX technology_category IF NOT EXISTS FOR (t:Technology) ON (t.category);

// ── COMPANIES (8) ─────────────────────────────────────────────
MERGE (c1:Company {id: 'co-001'}) SET c1 += {name: 'FinEdge Technologies', industry: 'Fintech', location: 'Bangalore', size: 'startup', founded: 2019};
MERGE (c2:Company {id: 'co-002'}) SET c2 += {name: 'HealthStack Systems', industry: 'Healthtech', location: 'Hyderabad', size: 'mid', founded: 2016};
MERGE (c3:Company {id: 'co-003'}) SET c3 += {name: 'CloudBase Labs', industry: 'Developer Tools', location: 'San Francisco', size: 'startup', founded: 2020};
MERGE (c4:Company {id: 'co-004'}) SET c4 += {name: 'TechCorp Global', industry: 'Enterprise Software', location: 'Mumbai', size: 'enterprise', founded: 2005};
MERGE (c5:Company {id: 'co-005'}) SET c5 += {name: 'DataStream AI', industry: 'Machine Learning', location: 'London', size: 'mid', founded: 2018};
MERGE (c6:Company {id: 'co-006'}) SET c6 += {name: 'CartIQ Commerce', industry: 'E-Commerce', location: 'Delhi', size: 'startup', founded: 2021};
MERGE (c7:Company {id: 'co-007'}) SET c7 += {name: 'ShieldNet Security', industry: 'Cybersecurity', location: 'Pune', size: 'mid', founded: 2015};
MERGE (c8:Company {id: 'co-008'}) SET c8 += {name: 'MobiWave Solutions', industry: 'Mobile Applications', location: 'Chennai', size: 'startup', founded: 2020};

// ── TECHNOLOGIES (15) ─────────────────────────────────────────
MERGE (t1:Technology  {id: 'tech-001'}) SET t1  += {name: 'Spring Boot', category: 'framework', version: '3.2'};
MERGE (t2:Technology  {id: 'tech-002'}) SET t2  += {name: 'React', category: 'framework', version: '18.3'};
MERGE (t3:Technology  {id: 'tech-003'}) SET t3  += {name: 'Apache Kafka', category: 'platform', version: '3.7'};
MERGE (t4:Technology  {id: 'tech-004'}) SET t4  += {name: 'Kubernetes', category: 'platform', version: '1.30'};
MERGE (t5:Technology  {id: 'tech-005'}) SET t5  += {name: 'PostgreSQL', category: 'database', version: '16'};
MERGE (t6:Technology  {id: 'tech-006'}) SET t6  += {name: 'Redis', category: 'database', version: '7.2'};
MERGE (t7:Technology  {id: 'tech-007'}) SET t7  += {name: 'AWS ECS', category: 'cloud', version: 'latest'};
MERGE (t8:Technology  {id: 'tech-008'}) SET t8  += {name: 'Docker', category: 'tool', version: '25'};
MERGE (t9:Technology  {id: 'tech-009'}) SET t9  += {name: 'Next.js', category: 'framework', version: '14'};
MERGE (t10:Technology {id: 'tech-010'}) SET t10 += {name: 'FastAPI', category: 'framework', version: '0.111'};
MERGE (t11:Technology {id: 'tech-011'}) SET t11 += {name: 'TensorFlow', category: 'framework', version: '2.16'};
MERGE (t12:Technology {id: 'tech-012'}) SET t12 += {name: 'MongoDB', category: 'database', version: '7.0'};
MERGE (t13:Technology {id: 'tech-013'}) SET t13 += {name: 'Terraform', category: 'tool', version: '1.8'};
MERGE (t14:Technology {id: 'tech-014'}) SET t14 += {name: 'GraphQL', category: 'protocol', version: 'latest'};
MERGE (t15:Technology {id: 'tech-015'}) SET t15 += {name: 'Flutter', category: 'framework', version: '3.22'};

// ── SKILLS (20) ───────────────────────────────────────────────
MERGE (s1:Skill  {id: 'sk-001'}) SET s1  += {name: 'Java',          category: 'backend',  level: 'expert'};
MERGE (s2:Skill  {id: 'sk-002'}) SET s2  += {name: 'Python',        category: 'backend',  level: 'intermediate'};
MERGE (s3:Skill  {id: 'sk-003'}) SET s3  += {name: 'React',         category: 'frontend', level: 'expert'};
MERGE (s4:Skill  {id: 'sk-004'}) SET s4  += {name: 'TypeScript',    category: 'frontend', level: 'intermediate'};
MERGE (s5:Skill  {id: 'sk-005'}) SET s5  += {name: 'Kubernetes',    category: 'devops',   level: 'intermediate'};
MERGE (s6:Skill  {id: 'sk-006'}) SET s6  += {name: 'PostgreSQL',    category: 'data',     level: 'expert'};
MERGE (s7:Skill  {id: 'sk-007'}) SET s7  += {name: 'Apache Kafka',  category: 'backend',  level: 'intermediate'};
MERGE (s8:Skill  {id: 'sk-008'}) SET s8  += {name: 'Docker',        category: 'devops',   level: 'expert'};
MERGE (s9:Skill  {id: 'sk-009'}) SET s9  += {name: 'Machine Learning', category: 'data',  level: 'intermediate'};
MERGE (s10:Skill {id: 'sk-010'}) SET s10 += {name: 'Spring Boot',   category: 'backend',  level: 'expert'};
MERGE (s11:Skill {id: 'sk-011'}) SET s11 += {name: 'AWS',           category: 'devops',   level: 'intermediate'};
MERGE (s12:Skill {id: 'sk-012'}) SET s12 += {name: 'Node.js',       category: 'backend',  level: 'intermediate'};
MERGE (s13:Skill {id: 'sk-013'}) SET s13 += {name: 'GraphQL',       category: 'backend',  level: 'intermediate'};
MERGE (s14:Skill {id: 'sk-014'}) SET s14 += {name: 'Flutter',       category: 'mobile',   level: 'intermediate'};
MERGE (s15:Skill {id: 'sk-015'}) SET s15 += {name: 'Redis',         category: 'data',     level: 'intermediate'};
MERGE (s16:Skill {id: 'sk-016'}) SET s16 += {name: 'Terraform',     category: 'devops',   level: 'beginner'};
MERGE (s17:Skill {id: 'sk-017'}) SET s17 += {name: 'Go',            category: 'backend',  level: 'beginner'};
MERGE (s18:Skill {id: 'sk-018'}) SET s18 += {name: 'Vue.js',        category: 'frontend', level: 'intermediate'};
MERGE (s19:Skill {id: 'sk-019'}) SET s19 += {name: 'System Design', category: 'backend',  level: 'expert'};
MERGE (s20:Skill {id: 'sk-020'}) SET s20 += {name: 'MongoDB',       category: 'data',     level: 'intermediate'};

// ── DEVELOPERS (15) ───────────────────────────────────────────
MERGE (d1:Developer  {id: 'dev-001'}) SET d1  += {name: 'Aman Kumar',       title: 'Senior Backend Engineer',     experienceYears: 6,  location: 'Bangalore',    email: 'aman@example.com',   bio: 'Java & Spring Boot specialist. Passionate about distributed systems and graph databases.', githubHandle: 'amankumar', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=aman'};
MERGE (d2:Developer  {id: 'dev-002'}) SET d2  += {name: 'Priya Sharma',     title: 'Full Stack Developer',        experienceYears: 4,  location: 'Mumbai',       email: 'priya@example.com',  bio: 'React and Node.js developer building scalable SaaS products.', githubHandle: 'priyasharma', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=priya'};
MERGE (d3:Developer  {id: 'dev-003'}) SET d3  += {name: 'Ravi Patel',       title: 'Data Engineer',               experienceYears: 5,  location: 'Hyderabad',    email: 'ravi@example.com',   bio: 'Big data pipelines and ML infrastructure. Apache Kafka and Python expert.', githubHandle: 'ravipatel', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=ravi'};
MERGE (d4:Developer  {id: 'dev-004'}) SET d4  += {name: 'Sarah Chen',       title: 'Frontend Lead',               experienceYears: 7,  location: 'San Francisco', email: 'sarah@example.com',  bio: 'Design-system architect. Leads frontend engineering for developer tools.', githubHandle: 'sarahchen', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=sarah'};
MERGE (d5:Developer  {id: 'dev-005'}) SET d5  += {name: 'James O\'Brien',   title: 'DevOps Engineer',             experienceYears: 8,  location: 'London',       email: 'james@example.com',  bio: 'Kubernetes and Terraform practitioner. Platform engineering and SRE.', githubHandle: 'jamesobrien', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=james'};
MERGE (d6:Developer  {id: 'dev-006'}) SET d6  += {name: 'Neha Gupta',       title: 'Machine Learning Engineer',   experienceYears: 3,  location: 'Delhi',        email: 'neha@example.com',   bio: 'TensorFlow and Python ML practitioner. Focus on health-tech AI models.', githubHandle: 'nehagupta', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=neha'};
MERGE (d7:Developer  {id: 'dev-007'}) SET d7  += {name: 'Carlos Rivera',    title: 'Backend Engineer',            experienceYears: 5,  location: 'Mexico City',  email: 'carlos@example.com', bio: 'Go and Python microservices. API design and high-throughput systems.', githubHandle: 'carlosrivera', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=carlos'};
MERGE (d8:Developer  {id: 'dev-008'}) SET d8  += {name: 'Ananya Singh',     title: 'Mobile Developer',            experienceYears: 4,  location: 'Chennai',      email: 'ananya@example.com', bio: 'Flutter and React Native developer. Cross-platform mobile apps for fintech.', githubHandle: 'ananyasingh', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=ananya'};
MERGE (d9:Developer  {id: 'dev-009'}) SET d9  += {name: 'Daniel Okafor',    title: 'Security Engineer',           experienceYears: 6,  location: 'Lagos',        email: 'daniel@example.com', bio: 'Application security, penetration testing, and secure API design.', githubHandle: 'danielokafor', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=daniel'};
MERGE (d10:Developer {id: 'dev-010'}) SET d10 += {name: 'Zara Hussain',     title: 'Cloud Architect',             experienceYears: 9,  location: 'Dubai',        email: 'zara@example.com',   bio: 'AWS and Terraform expert. Multi-region infrastructure and cost optimisation.', githubHandle: 'zarahussain', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=zara'};
MERGE (d11:Developer {id: 'dev-011'}) SET d11 += {name: 'Liu Wei',          title: 'Backend Engineer',            experienceYears: 4,  location: 'Beijing',      email: 'liuwei@example.com', bio: 'Java Spring Boot and PostgreSQL. Fintech payment systems and reconciliation.', githubHandle: 'liuwei', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=liuwei'};
MERGE (d12:Developer {id: 'dev-012'}) SET d12 += {name: 'Sofia Eriksson',   title: 'Full Stack Developer',        experienceYears: 3,  location: 'Stockholm',    email: 'sofia@example.com',  bio: 'Next.js and TypeScript. E-commerce and content management systems.', githubHandle: 'sofiae', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=sofia'};
MERGE (d13:Developer {id: 'dev-013'}) SET d13 += {name: 'Arjun Nair',       title: 'Senior Full Stack Engineer',  experienceYears: 7,  location: 'Kochi',        email: 'arjun@example.com',  bio: 'GraphQL API design and React. Healthcare and insurance platforms.', githubHandle: 'arjunnair', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=arjun'};
MERGE (d14:Developer {id: 'dev-014'}) SET d14 += {name: 'Maya Johnson',     title: 'Platform Engineer',           experienceYears: 5,  location: 'Toronto',      email: 'maya@example.com',   bio: 'Kubernetes, CI/CD pipelines, and developer experience engineering.', githubHandle: 'mayajohnson', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=maya'};
MERGE (d15:Developer {id: 'dev-015'}) SET d15 += {name: 'Vikram Reddy',     title: 'Senior Backend Engineer',     experienceYears: 8,  location: 'Hyderabad',    email: 'vikram@example.com', bio: 'Event-driven systems architect. Apache Kafka, Java, and distributed design patterns.', githubHandle: 'vikramreddy', avatarUrl: 'https://api.dicebear.com/8.x/avataaars/svg?seed=vikram'};

// ── PROJECTS (15) ─────────────────────────────────────────────
MERGE (p1:Project  {id: 'proj-001'}) SET p1  += {name: 'PayFlow Gateway',        description: 'Real-time payment processing gateway handling ₹500Cr/day transactions with sub-100ms latency.',  domain: 'fintech',      status: 'active',    year: 2023};
MERGE (p2:Project  {id: 'proj-002'}) SET p2  += {name: 'MediTrack EMR',          description: 'Electronic Medical Records system serving 200 hospitals with FHIR-compliant APIs.',              domain: 'healthtech',   status: 'active',    year: 2022};
MERGE (p3:Project  {id: 'proj-003'}) SET p3  += {name: 'CartIQ Engine',          description: 'Personalised product recommendation engine processing 2M events/day for e-commerce.',           domain: 'ecommerce',    status: 'active',    year: 2023};
MERGE (p4:Project  {id: 'proj-004'}) SET p4  += {name: 'CloudOps Platform',      description: 'Internal developer platform for multi-cloud resource provisioning and monitoring.',               domain: 'devtools',     status: 'active',    year: 2022};
MERGE (p5:Project  {id: 'proj-005'}) SET p5  += {name: 'SentinelML Fraud',       description: 'ML-powered real-time fraud detection pipeline with 99.8% precision for financial transactions.', domain: 'fintech',      status: 'active',    year: 2023};
MERGE (p6:Project  {id: 'proj-006'}) SET p6  += {name: 'HealthGraph Analytics',  description: 'Patient graph analytics platform linking symptoms, diagnoses, and treatments.',                  domain: 'healthtech',   status: 'completed', year: 2022};
MERGE (p7:Project  {id: 'proj-007'}) SET p7  += {name: 'CatalogX PIM',           description: 'Product Information Management system for 5M+ SKUs with real-time sync.',                       domain: 'ecommerce',    status: 'active',    year: 2023};
MERGE (p8:Project  {id: 'proj-008'}) SET p8  += {name: 'DevPortal Nexus',        description: 'Unified developer portal aggregating APIs, docs, and sandbox environments.',                     domain: 'devtools',     status: 'active',    year: 2024};
MERGE (p9:Project  {id: 'proj-009'}) SET p9  += {name: 'StreamLedger Events',    description: 'Event sourcing framework for financial ledger consistency across microservices.',                 domain: 'fintech',      status: 'completed', year: 2021};
MERGE (p10:Project {id: 'proj-010'}) SET p10 += {name: 'ShieldAPI Gateway',      description: 'Zero-trust API gateway with OAuth2 and real-time threat detection.',                            domain: 'security',     status: 'active',    year: 2023};
MERGE (p11:Project {id: 'proj-011'}) SET p11 += {name: 'PulseWatch Monitoring',  description: 'Infrastructure monitoring platform with ML-based anomaly detection and alerting.',               domain: 'devtools',     status: 'active',    year: 2022};
MERGE (p12:Project {id: 'proj-012'}) SET p12 += {name: 'MobiPay Wallet',         description: 'Cross-platform mobile payment wallet with QR, NFC, and biometric auth.',                        domain: 'fintech',      status: 'active',    year: 2023};
MERGE (p13:Project {id: 'proj-013'}) SET p13 += {name: 'InsightGraph BI',        description: 'Business intelligence platform with graph-based drill-down analytics for enterprise.',           domain: 'analytics',    status: 'active',    year: 2024};
MERGE (p14:Project {id: 'proj-014'}) SET p14 += {name: 'TeamSync Collab',        description: 'Real-time collaboration tool for distributed engineering teams with graph-aware task linking.',    domain: 'saas',         status: 'completed', year: 2021};
MERGE (p15:Project {id: 'proj-015'}) SET p15 += {name: 'LogIQ Observability',    description: 'Distributed tracing and log aggregation platform for Kubernetes-native workloads.',              domain: 'devtools',     status: 'active',    year: 2023};

// ── HAS_SKILL RELATIONSHIPS ───────────────────────────────────
// Aman Kumar — Java backend specialist
MATCH (d:Developer {id:'dev-001'}), (s:Skill {id:'sk-001'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:6, endorsements:24}]->(s);
MATCH (d:Developer {id:'dev-001'}), (s:Skill {id:'sk-010'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:5, endorsements:18}]->(s);
MATCH (d:Developer {id:'dev-001'}), (s:Skill {id:'sk-006'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:4, endorsements:12}]->(s);
MATCH (d:Developer {id:'dev-001'}), (s:Skill {id:'sk-007'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:3, endorsements:8}]->(s);
MATCH (d:Developer {id:'dev-001'}), (s:Skill {id:'sk-019'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:5, endorsements:15}]->(s);

// Priya Sharma — Full Stack
MATCH (d:Developer {id:'dev-002'}), (s:Skill {id:'sk-003'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:14}]->(s);
MATCH (d:Developer {id:'dev-002'}), (s:Skill {id:'sk-012'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:10}]->(s);
MATCH (d:Developer {id:'dev-002'}), (s:Skill {id:'sk-004'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:9}]->(s);
MATCH (d:Developer {id:'dev-002'}), (s:Skill {id:'sk-013'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:7}]->(s);

// Ravi Patel — Data Engineer
MATCH (d:Developer {id:'dev-003'}), (s:Skill {id:'sk-002'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:5, endorsements:20}]->(s);
MATCH (d:Developer {id:'dev-003'}), (s:Skill {id:'sk-007'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:16}]->(s);
MATCH (d:Developer {id:'dev-003'}), (s:Skill {id:'sk-009'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:11}]->(s);
MATCH (d:Developer {id:'dev-003'}), (s:Skill {id:'sk-006'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:3, endorsements:9}]->(s);

// Sarah Chen — Frontend Lead
MATCH (d:Developer {id:'dev-004'}), (s:Skill {id:'sk-003'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:7, endorsements:30}]->(s);
MATCH (d:Developer {id:'dev-004'}), (s:Skill {id:'sk-004'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:5, endorsements:22}]->(s);
MATCH (d:Developer {id:'dev-004'}), (s:Skill {id:'sk-018'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:12}]->(s);
MATCH (d:Developer {id:'dev-004'}), (s:Skill {id:'sk-013'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:4, endorsements:14}]->(s);

// James O'Brien — DevOps
MATCH (d:Developer {id:'dev-005'}), (s:Skill {id:'sk-005'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:6, endorsements:28}]->(s);
MATCH (d:Developer {id:'dev-005'}), (s:Skill {id:'sk-008'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:7, endorsements:25}]->(s);
MATCH (d:Developer {id:'dev-005'}), (s:Skill {id:'sk-011'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:5, endorsements:19}]->(s);
MATCH (d:Developer {id:'dev-005'}), (s:Skill {id:'sk-016'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:16}]->(s);

// Neha Gupta — ML Engineer
MATCH (d:Developer {id:'dev-006'}), (s:Skill {id:'sk-009'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:3, endorsements:12}]->(s);
MATCH (d:Developer {id:'dev-006'}), (s:Skill {id:'sk-002'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:3, endorsements:14}]->(s);
MATCH (d:Developer {id:'dev-006'}), (s:Skill {id:'sk-006'}) MERGE (d)-[:HAS_SKILL {proficiency:5, yearsUsed:2, endorsements:6}]->(s);

// Carlos Rivera — Backend/Go
MATCH (d:Developer {id:'dev-007'}), (s:Skill {id:'sk-017'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:13}]->(s);
MATCH (d:Developer {id:'dev-007'}), (s:Skill {id:'sk-002'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:11}]->(s);
MATCH (d:Developer {id:'dev-007'}), (s:Skill {id:'sk-008'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:9}]->(s);
MATCH (d:Developer {id:'dev-007'}), (s:Skill {id:'sk-013'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:7}]->(s);

// Ananya Singh — Mobile
MATCH (d:Developer {id:'dev-008'}), (s:Skill {id:'sk-014'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:4, endorsements:15}]->(s);
MATCH (d:Developer {id:'dev-008'}), (s:Skill {id:'sk-003'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:8}]->(s);
MATCH (d:Developer {id:'dev-008'}), (s:Skill {id:'sk-004'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:7}]->(s);

// Daniel Okafor — Security
MATCH (d:Developer {id:'dev-009'}), (s:Skill {id:'sk-001'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:5, endorsements:10}]->(s);
MATCH (d:Developer {id:'dev-009'}), (s:Skill {id:'sk-012'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:3, endorsements:8}]->(s);
MATCH (d:Developer {id:'dev-009'}), (s:Skill {id:'sk-011'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:4, endorsements:12}]->(s);

// Zara Hussain — Cloud Architect
MATCH (d:Developer {id:'dev-010'}), (s:Skill {id:'sk-011'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:7, endorsements:32}]->(s);
MATCH (d:Developer {id:'dev-010'}), (s:Skill {id:'sk-016'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:5, endorsements:24}]->(s);
MATCH (d:Developer {id:'dev-010'}), (s:Skill {id:'sk-005'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:6, endorsements:20}]->(s);
MATCH (d:Developer {id:'dev-010'}), (s:Skill {id:'sk-008'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:5, endorsements:18}]->(s);

// Liu Wei — Java/Fintech
MATCH (d:Developer {id:'dev-011'}), (s:Skill {id:'sk-001'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:12}]->(s);
MATCH (d:Developer {id:'dev-011'}), (s:Skill {id:'sk-010'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:9}]->(s);
MATCH (d:Developer {id:'dev-011'}), (s:Skill {id:'sk-006'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:10}]->(s);
MATCH (d:Developer {id:'dev-011'}), (s:Skill {id:'sk-015'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:7}]->(s);

// Sofia Eriksson — Full Stack
MATCH (d:Developer {id:'dev-012'}), (s:Skill {id:'sk-004'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:3, endorsements:10}]->(s);
MATCH (d:Developer {id:'dev-012'}), (s:Skill {id:'sk-003'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:2, endorsements:8}]->(s);
MATCH (d:Developer {id:'dev-012'}), (s:Skill {id:'sk-020'}) MERGE (d)-[:HAS_SKILL {proficiency:6, yearsUsed:2, endorsements:6}]->(s);

// Arjun Nair — GraphQL Full Stack
MATCH (d:Developer {id:'dev-013'}), (s:Skill {id:'sk-013'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:5, endorsements:18}]->(s);
MATCH (d:Developer {id:'dev-013'}), (s:Skill {id:'sk-003'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:6, endorsements:20}]->(s);
MATCH (d:Developer {id:'dev-013'}), (s:Skill {id:'sk-001'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:4, endorsements:12}]->(s);
MATCH (d:Developer {id:'dev-013'}), (s:Skill {id:'sk-020'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:10}]->(s);

// Maya Johnson — Platform/DevOps
MATCH (d:Developer {id:'dev-014'}), (s:Skill {id:'sk-005'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:14}]->(s);
MATCH (d:Developer {id:'dev-014'}), (s:Skill {id:'sk-008'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:4, endorsements:13}]->(s);
MATCH (d:Developer {id:'dev-014'}), (s:Skill {id:'sk-016'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:3, endorsements:11}]->(s);
MATCH (d:Developer {id:'dev-014'}), (s:Skill {id:'sk-017'}) MERGE (d)-[:HAS_SKILL {proficiency:5, yearsUsed:1, endorsements:4}]->(s);

// Vikram Reddy — Event-driven/Kafka
MATCH (d:Developer {id:'dev-015'}), (s:Skill {id:'sk-007'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:6, endorsements:22}]->(s);
MATCH (d:Developer {id:'dev-015'}), (s:Skill {id:'sk-001'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:7, endorsements:18}]->(s);
MATCH (d:Developer {id:'dev-015'}), (s:Skill {id:'sk-010'}) MERGE (d)-[:HAS_SKILL {proficiency:8, yearsUsed:6, endorsements:16}]->(s);
MATCH (d:Developer {id:'dev-015'}), (s:Skill {id:'sk-019'}) MERGE (d)-[:HAS_SKILL {proficiency:9, yearsUsed:7, endorsements:24}]->(s);
MATCH (d:Developer {id:'dev-015'}), (s:Skill {id:'sk-015'}) MERGE (d)-[:HAS_SKILL {proficiency:7, yearsUsed:4, endorsements:12}]->(s);

// ── WORKED_ON RELATIONSHIPS ───────────────────────────────────
MATCH (d:Developer {id:'dev-001'}), (p:Project {id:'proj-001'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-01-01', endDate:'2024-06-01', contribution:'Designed core transaction processing engine and Kafka event bus'}]->(p);
MATCH (d:Developer {id:'dev-001'}), (p:Project {id:'proj-009'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2021-03-01', endDate:'2022-12-01', contribution:'Implemented event sourcing patterns and ledger reconciliation'}]->(p);
MATCH (d:Developer {id:'dev-002'}), (p:Project {id:'proj-003'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-06-01', endDate:'2024-06-01', contribution:'Built recommendation UI and REST API integration layer'}]->(p);
MATCH (d:Developer {id:'dev-002'}), (p:Project {id:'proj-008'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2024-01-01', endDate:null,         contribution:'Leading frontend architecture and component design system'}]->(p);
MATCH (d:Developer {id:'dev-003'}), (p:Project {id:'proj-005'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-03-01', endDate:null,         contribution:'Built ML feature pipeline and Kafka streaming ingestion'}]->(p);
MATCH (d:Developer {id:'dev-003'}), (p:Project {id:'proj-006'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2022-01-01', endDate:'2022-12-01', contribution:'Patient data ETL pipelines and analytical query layer'}]->(p);
MATCH (d:Developer {id:'dev-004'}), (p:Project {id:'proj-008'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2024-01-01', endDate:null,         contribution:'Frontend lead — design system and developer experience'}]->(p);
MATCH (d:Developer {id:'dev-004'}), (p:Project {id:'proj-007'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-01-01', endDate:'2023-12-01', contribution:'Product UI and search interface components'}]->(p);
MATCH (d:Developer {id:'dev-005'}), (p:Project {id:'proj-004'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2022-06-01', endDate:null,         contribution:'Kubernetes cluster architecture and Terraform IaC'}]->(p);
MATCH (d:Developer {id:'dev-005'}), (p:Project {id:'proj-011'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2022-01-01', endDate:'2023-06-01', contribution:'Infrastructure monitoring agents and alerting rules'}]->(p);
MATCH (d:Developer {id:'dev-006'}), (p:Project {id:'proj-005'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-06-01', endDate:null,         contribution:'Fraud detection ML model training and evaluation'}]->(p);
MATCH (d:Developer {id:'dev-006'}), (p:Project {id:'proj-002'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2022-06-01', endDate:'2023-06-01', contribution:'Clinical NLP models for diagnosis coding'}]->(p);
MATCH (d:Developer {id:'dev-007'}), (p:Project {id:'proj-010'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-01-01', endDate:null,         contribution:'Zero-trust API gateway in Go with OAuth2 integration'}]->(p);
MATCH (d:Developer {id:'dev-007'}), (p:Project {id:'proj-013'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2024-01-01', endDate:null,         contribution:'GraphQL API and data aggregation microservices'}]->(p);
MATCH (d:Developer {id:'dev-008'}), (p:Project {id:'proj-012'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-06-01', endDate:null,         contribution:'Flutter cross-platform wallet app with biometric auth'}]->(p);
MATCH (d:Developer {id:'dev-009'}), (p:Project {id:'proj-010'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-01-01', endDate:null,         contribution:'Threat detection rules and OAuth2 security policy engine'}]->(p);
MATCH (d:Developer {id:'dev-009'}), (p:Project {id:'proj-001'}) MERGE (d)-[:WORKED_ON {role:'reviewer',    startDate:'2023-01-01', endDate:'2024-06-01', contribution:'Security audit of payment APIs and PCI-DSS compliance'}]->(p);
MATCH (d:Developer {id:'dev-010'}), (p:Project {id:'proj-004'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2022-06-01', endDate:null,         contribution:'Multi-cloud resource provisioning and cost governance'}]->(p);
MATCH (d:Developer {id:'dev-010'}), (p:Project {id:'proj-015'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-06-01', endDate:null,         contribution:'Kubernetes-native observability stack design'}]->(p);
MATCH (d:Developer {id:'dev-011'}), (p:Project {id:'proj-001'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-06-01', endDate:null,         contribution:'Payment reconciliation service and idempotency layer'}]->(p);
MATCH (d:Developer {id:'dev-011'}), (p:Project {id:'proj-009'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2021-06-01', endDate:'2022-12-01', contribution:'Event replay and audit trail implementation'}]->(p);
MATCH (d:Developer {id:'dev-012'}), (p:Project {id:'proj-007'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2023-06-01', endDate:null,         contribution:'Product catalog Next.js frontend with SSR and CDN'}]->(p);
MATCH (d:Developer {id:'dev-012'}), (p:Project {id:'proj-014'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2021-01-01', endDate:'2022-06-01', contribution:'Real-time collaboration UI with WebSocket integration'}]->(p);
MATCH (d:Developer {id:'dev-013'}), (p:Project {id:'proj-002'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2022-01-01', endDate:null,         contribution:'GraphQL health records API with FHIR R4 compliance'}]->(p);
MATCH (d:Developer {id:'dev-013'}), (p:Project {id:'proj-013'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2024-01-01', endDate:null,         contribution:'InsightGraph analytics API and visualisation backend'}]->(p);
MATCH (d:Developer {id:'dev-014'}), (p:Project {id:'proj-004'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2022-06-01', endDate:null,         contribution:'CI/CD pipeline automation and developer portal'}]->(p);
MATCH (d:Developer {id:'dev-014'}), (p:Project {id:'proj-015'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-06-01', endDate:null,         contribution:'Log aggregation pipeline and alerting integrations'}]->(p);
MATCH (d:Developer {id:'dev-015'}), (p:Project {id:'proj-009'}) MERGE (d)-[:WORKED_ON {role:'lead',        startDate:'2021-01-01', endDate:'2022-12-01', contribution:'Event sourcing architecture and Kafka topic design'}]->(p);
MATCH (d:Developer {id:'dev-015'}), (p:Project {id:'proj-001'}) MERGE (d)-[:WORKED_ON {role:'contributor', startDate:'2023-01-01', endDate:'2024-06-01', contribution:'Async payment notification system with Kafka consumer groups'}]->(p);

// ── PROJECT → TECHNOLOGY (USES) ───────────────────────────────
MATCH (p:Project {id:'proj-001'}), (t:Technology {id:'tech-001'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-01-01'}]->(t);
MATCH (p:Project {id:'proj-001'}), (t:Technology {id:'tech-003'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-01-01'}]->(t);
MATCH (p:Project {id:'proj-001'}), (t:Technology {id:'tech-005'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-01-01'}]->(t);
MATCH (p:Project {id:'proj-001'}), (t:Technology {id:'tech-006'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-03-01'}]->(t);
MATCH (p:Project {id:'proj-001'}), (t:Technology {id:'tech-008'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-01-01'}]->(t);

MATCH (p:Project {id:'proj-002'}), (t:Technology {id:'tech-001'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-01-01'}]->(t);
MATCH (p:Project {id:'proj-002'}), (t:Technology {id:'tech-005'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-01-01'}]->(t);
MATCH (p:Project {id:'proj-002'}), (t:Technology {id:'tech-014'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-06-01'}]->(t);

MATCH (p:Project {id:'proj-003'}), (t:Technology {id:'tech-002'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-003'}), (t:Technology {id:'tech-003'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-003'}), (t:Technology {id:'tech-012'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);

MATCH (p:Project {id:'proj-004'}), (t:Technology {id:'tech-004'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-06-01'}]->(t);
MATCH (p:Project {id:'proj-004'}), (t:Technology {id:'tech-013'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-06-01'}]->(t);
MATCH (p:Project {id:'proj-004'}), (t:Technology {id:'tech-007'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-01-01'}]->(t);

MATCH (p:Project {id:'proj-005'}), (t:Technology {id:'tech-011'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-03-01'}]->(t);
MATCH (p:Project {id:'proj-005'}), (t:Technology {id:'tech-003'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-03-01'}]->(t);
MATCH (p:Project {id:'proj-005'}), (t:Technology {id:'tech-005'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-03-01'}]->(t);

MATCH (p:Project {id:'proj-007'}), (t:Technology {id:'tech-009'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-007'}), (t:Technology {id:'tech-012'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);

MATCH (p:Project {id:'proj-008'}), (t:Technology {id:'tech-002'}) MERGE (p)-[:USES {purpose:'primary', since:'2024-01-01'}]->(t);
MATCH (p:Project {id:'proj-008'}), (t:Technology {id:'tech-014'}) MERGE (p)-[:USES {purpose:'primary', since:'2024-01-01'}]->(t);
MATCH (p:Project {id:'proj-008'}), (t:Technology {id:'tech-009'}) MERGE (p)-[:USES {purpose:'secondary', since:'2024-01-01'}]->(t);

MATCH (p:Project {id:'proj-009'}), (t:Technology {id:'tech-001'}) MERGE (p)-[:USES {purpose:'primary', since:'2021-01-01'}]->(t);
MATCH (p:Project {id:'proj-009'}), (t:Technology {id:'tech-003'}) MERGE (p)-[:USES {purpose:'primary', since:'2021-01-01'}]->(t);
MATCH (p:Project {id:'proj-009'}), (t:Technology {id:'tech-005'}) MERGE (p)-[:USES {purpose:'primary', since:'2021-01-01'}]->(t);

MATCH (p:Project {id:'proj-010'}), (t:Technology {id:'tech-008'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-01-01'}]->(t);
MATCH (p:Project {id:'proj-010'}), (t:Technology {id:'tech-004'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-01-01'}]->(t);

MATCH (p:Project {id:'proj-011'}), (t:Technology {id:'tech-004'}) MERGE (p)-[:USES {purpose:'primary', since:'2022-01-01'}]->(t);
MATCH (p:Project {id:'proj-011'}), (t:Technology {id:'tech-008'}) MERGE (p)-[:USES {purpose:'secondary', since:'2022-01-01'}]->(t);

MATCH (p:Project {id:'proj-012'}), (t:Technology {id:'tech-015'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-012'}), (t:Technology {id:'tech-006'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-06-01'}]->(t);

MATCH (p:Project {id:'proj-013'}), (t:Technology {id:'tech-014'}) MERGE (p)-[:USES {purpose:'primary', since:'2024-01-01'}]->(t);
MATCH (p:Project {id:'proj-013'}), (t:Technology {id:'tech-002'}) MERGE (p)-[:USES {purpose:'primary', since:'2024-01-01'}]->(t);
MATCH (p:Project {id:'proj-013'}), (t:Technology {id:'tech-012'}) MERGE (p)-[:USES {purpose:'secondary', since:'2024-01-01'}]->(t);

MATCH (p:Project {id:'proj-015'}), (t:Technology {id:'tech-004'}) MERGE (p)-[:USES {purpose:'primary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-015'}), (t:Technology {id:'tech-008'}) MERGE (p)-[:USES {purpose:'secondary', since:'2023-06-01'}]->(t);
MATCH (p:Project {id:'proj-015'}), (t:Technology {id:'tech-007'}) MERGE (p)-[:USES {purpose:'secondary', since:'2024-01-01'}]->(t);

// ── PROJECT → REQUIRES_SKILL ──────────────────────────────────
MATCH (p:Project {id:'proj-001'}), (s:Skill {id:'sk-001'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'expert'}]->(s);
MATCH (p:Project {id:'proj-001'}), (s:Skill {id:'sk-010'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-001'}), (s:Skill {id:'sk-007'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-001'}), (s:Skill {id:'sk-019'}) MERGE (p)-[:REQUIRES_SKILL {importance:'nice-to-have', minLevel:'intermediate'}]->(s);

MATCH (p:Project {id:'proj-002'}), (s:Skill {id:'sk-001'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-002'}), (s:Skill {id:'sk-013'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-002'}), (s:Skill {id:'sk-009'}) MERGE (p)-[:REQUIRES_SKILL {importance:'nice-to-have', minLevel:'beginner'}]->(s);

MATCH (p:Project {id:'proj-003'}), (s:Skill {id:'sk-003'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-003'}), (s:Skill {id:'sk-009'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-003'}), (s:Skill {id:'sk-007'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);

MATCH (p:Project {id:'proj-004'}), (s:Skill {id:'sk-005'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-004'}), (s:Skill {id:'sk-016'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-004'}), (s:Skill {id:'sk-008'}) MERGE (p)-[:REQUIRES_SKILL {importance:'nice-to-have', minLevel:'intermediate'}]->(s);

MATCH (p:Project {id:'proj-005'}), (s:Skill {id:'sk-009'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-005'}), (s:Skill {id:'sk-002'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-005'}), (s:Skill {id:'sk-007'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'beginner'}]->(s);

MATCH (p:Project {id:'proj-013'}), (s:Skill {id:'sk-013'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'expert'}]->(s);
MATCH (p:Project {id:'proj-013'}), (s:Skill {id:'sk-003'}) MERGE (p)-[:REQUIRES_SKILL {importance:'critical', minLevel:'intermediate'}]->(s);
MATCH (p:Project {id:'proj-013'}), (s:Skill {id:'sk-019'}) MERGE (p)-[:REQUIRES_SKILL {importance:'nice-to-have', minLevel:'intermediate'}]->(s);

// ── DEVELOPER → WORKED_AT ─────────────────────────────────────
MATCH (d:Developer {id:'dev-001'}), (c:Company {id:'co-001'}) MERGE (d)-[:WORKED_AT {startYear:2022, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-001'}), (c:Company {id:'co-004'}) MERGE (d)-[:WORKED_AT {startYear:2018, endYear:2022, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-002'}), (c:Company {id:'co-006'}) MERGE (d)-[:WORKED_AT {startYear:2023, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-002'}), (c:Company {id:'co-003'}) MERGE (d)-[:WORKED_AT {startYear:2021, endYear:2023, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-003'}), (c:Company {id:'co-005'}) MERGE (d)-[:WORKED_AT {startYear:2021, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-004'}), (c:Company {id:'co-003'}) MERGE (d)-[:WORKED_AT {startYear:2020, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-005'}), (c:Company {id:'co-004'}) MERGE (d)-[:WORKED_AT {startYear:2019, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-006'}), (c:Company {id:'co-002'}) MERGE (d)-[:WORKED_AT {startYear:2023, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-007'}), (c:Company {id:'co-007'}) MERGE (d)-[:WORKED_AT {startYear:2021, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-008'}), (c:Company {id:'co-008'}) MERGE (d)-[:WORKED_AT {startYear:2022, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-009'}), (c:Company {id:'co-007'}) MERGE (d)-[:WORKED_AT {startYear:2020, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-010'}), (c:Company {id:'co-004'}) MERGE (d)-[:WORKED_AT {startYear:2018, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-011'}), (c:Company {id:'co-001'}) MERGE (d)-[:WORKED_AT {startYear:2023, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-012'}), (c:Company {id:'co-006'}) MERGE (d)-[:WORKED_AT {startYear:2023, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-013'}), (c:Company {id:'co-002'}) MERGE (d)-[:WORKED_AT {startYear:2022, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-014'}), (c:Company {id:'co-003'}) MERGE (d)-[:WORKED_AT {startYear:2021, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-015'}), (c:Company {id:'co-001'}) MERGE (d)-[:WORKED_AT {startYear:2021, endYear:null, employmentType:'full-time'}]->(c);
MATCH (d:Developer {id:'dev-015'}), (c:Company {id:'co-004'}) MERGE (d)-[:WORKED_AT {startYear:2016, endYear:2021, employmentType:'full-time'}]->(c);

// ── COLLABORATED_WITH ─────────────────────────────────────────
// Bidirectional — stored as directed but queried undirected with (a)--(b)
MATCH (a:Developer {id:'dev-001'}), (b:Developer {id:'dev-011'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:2, since:'2023-01-01'}]->(b);
MATCH (a:Developer {id:'dev-001'}), (b:Developer {id:'dev-015'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:2, since:'2021-03-01'}]->(b);
MATCH (a:Developer {id:'dev-001'}), (b:Developer {id:'dev-009'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2023-01-01'}]->(b);
MATCH (a:Developer {id:'dev-002'}), (b:Developer {id:'dev-004'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2024-01-01'}]->(b);
MATCH (a:Developer {id:'dev-002'}), (b:Developer {id:'dev-012'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2021-01-01'}]->(b);
MATCH (a:Developer {id:'dev-003'}), (b:Developer {id:'dev-006'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2023-03-01'}]->(b);
MATCH (a:Developer {id:'dev-005'}), (b:Developer {id:'dev-010'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2022-06-01'}]->(b);
MATCH (a:Developer {id:'dev-005'}), (b:Developer {id:'dev-014'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2022-06-01'}]->(b);
MATCH (a:Developer {id:'dev-007'}), (b:Developer {id:'dev-009'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2023-01-01'}]->(b);
MATCH (a:Developer {id:'dev-010'}), (b:Developer {id:'dev-014'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:2, since:'2023-06-01'}]->(b);
MATCH (a:Developer {id:'dev-013'}), (b:Developer {id:'dev-006'}) MERGE (a)-[:COLLABORATED_WITH {projectCount:1, since:'2022-06-01'}]->(b);

// ── VERIFICATION QUERIES (optional, comment out after use) ────
// MATCH (d:Developer) RETURN COUNT(d) AS developers;        // should be 15
// MATCH (s:Skill) RETURN COUNT(s) AS skills;                // should be 20
// MATCH (p:Project) RETURN COUNT(p) AS projects;            // should be 15
// MATCH (t:Technology) RETURN COUNT(t) AS technologies;     // should be 15
// MATCH (c:Company) RETURN COUNT(c) AS companies;           // should be 8
// MATCH ()-[r]->() RETURN COUNT(r) AS relationships;        // should be ~150
