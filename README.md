# SkillProof AI
AI-powered career intelligence and skill verification platform.

## Included in this delivery
- React + TypeScript dashboard with responsive navigation, coding practice, resume analysis workspace, interview practice, skill roadmap and portfolio.
- Spring Boot REST API with JWT authentication, BCrypt password hashing, PostgreSQL persistence, validation and API error handling.
- Docker Compose for PostgreSQL and the application services.
- Optional Gemini and Judge0 integration points, configured through environment variables.
- Academic project report in `docs/SkillProof_AI_Project_Report.pdf`.

## Requirements
- Java 21
- Maven 3.9+
- Node.js 20+
- Docker Desktop (recommended)
- Optional: Gemini API key and Judge0 RapidAPI credentials

## Run locally
1. Copy `.env.example` to `.env` and set a strong `JWT_SECRET` (at least 32 characters).
2. Start PostgreSQL: `docker compose up -d postgres`
3. Start backend: `cd backend && mvn spring-boot:run`
4. Start frontend in another terminal: `cd frontend && npm install && npm run dev`
5. Open http://localhost:5173

The frontend calls the backend at `http://localhost:8080/api`. For a different backend URL, create `frontend/.env` with `VITE_API_URL=https://your-api-domain/api`.

## Demo mode
The frontend includes a demo workspace so the interface can be explored before configuring a backend. Register/login uses the backend when it is available. Demo mode is not a production authentication system.

## API overview
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/me`
- `GET /api/dashboard`
- `GET /api/skills`
- `POST /api/skills`
- `GET /api/challenges`
- `POST /api/challenges/{id}/submit`
- `POST /api/ai/resume/analyze`
- `POST /api/ai/interview/feedback`
- `GET /api/roadmap`

## Security and production checklist
- Set a unique 32+ character JWT secret and strong database credentials.
- Use HTTPS and configure CORS for only your deployed frontend domain.
- Configure Gemini/Judge0 keys as server-side environment variables; never put secrets in frontend code.
- Add rate limits, audit logs, backups and monitoring before public production use.
- AI feedback is advisory and should be reviewed; it is not a hiring decision.

## Deployment outline
- Database: managed PostgreSQL (Render, Neon, Supabase or equivalent).
- Backend: Render Web Service using Java 21; build command `mvn clean package`, start command `java -jar target/skillproof-api-1.0.0.jar`.
- Frontend: Vercel; framework Vite, root `frontend`, build `npm run build`, output `dist`; set `VITE_API_URL`.
- Set backend environment variables from `.env.example` in the hosting provider dashboard.
- Set `APP_CORS_ORIGINS` to the exact Vercel URL.

## Notes
This is a complete academic MVP foundation, not a claim of a fully audited commercial product. The coding submission endpoint currently stores and evaluates demo test cases; connect a secured Judge0 worker before accepting untrusted code in production.
