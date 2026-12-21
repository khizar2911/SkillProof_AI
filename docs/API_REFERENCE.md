# API reference
Base URL: `/api`. Authenticated endpoints require `Authorization: Bearer <JWT>`.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/register` | Create account |
| POST | `/auth/login` | Authenticate |
| GET | `/auth/me` | Current user |
| GET | `/dashboard` | User overview |
| GET | `/skills` | List user skills |
| POST | `/skills` | Add skill |
| GET | `/challenges` | List seeded challenges |
| POST | `/challenges/{id}/submit` | Save code submission |
| POST | `/ai/resume/analyze` | Baseline resume keyword analysis |
| POST | `/ai/interview/feedback` | Baseline interview feedback |
| GET | `/roadmap` | Four-week roadmap |

## Important integration boundary
The current resume and interview endpoints provide deterministic baseline feedback. The `GEMINI_API_KEY` setting is reserved for the next adapter implementation; do not claim model-generated feedback until the Gemini service is wired and tested. The coding endpoint stores code only. Never execute untrusted source code inside the Spring Boot process.
