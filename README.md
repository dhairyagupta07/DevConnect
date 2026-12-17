# DevConnect Lab 01 - Group A

## Setup

1. Java 17 and PostgreSQL 18 (or compatible) are required.
2. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`.
3. Create a PostgreSQL role/database, grant schema access, and set `spring.datasource.password` locally. `application.properties` is ignored and must not be committed.
4. Run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`) and open `http://localhost:8080`.

## Database configuration

The example uses `jdbc:postgresql://localhost:5432/springboot_db`, username `springboot_db`, and `ddl-auto=update`. Use a local-only password and replace `CHANGE_ME`. PostgreSQL 15+ may require `CREATE` on the `public` schema:

```sql
GRANT ALL ON SCHEMA public TO springboot_db;
GRANT CREATE ON DATABASE springboot_db TO springboot_db;
```

## Endpoints

| Module | Method | Route | Purpose |
|---|---|---|---|
| Developer | POST | `/api/v1/developers` | Create |
| Developer | GET | `/api/v1/developers` | List |
| Developer | GET | `/api/v1/developers/{id}` | Retrieve |
| Developer | PUT | `/api/v1/developers/{id}` | Full update |
| Developer | PATCH | `/api/v1/developers/{id}` | Partial update |
| Developer | GET | `/api/v1/developers/search?skill={skill}` | Search by skill |
| Project | POST | `/api/v1/projects` | Create |
| Project | GET | `/api/v1/projects` | List |
| Project | GET | `/api/v1/projects/{id}` | Retrieve |
| Project | PUT | `/api/v1/projects/{id}` | Full update |
| Project | PATCH | `/api/v1/projects/{id}` | Partial update |
| Project | GET | `/api/v1/projects/search?skill={skill}` | Search by tech stack |
| Project | GET | `/api/v1/projects/developers/{id}` | Projects owned or joined by developer |

## Request/response fields

- Developer create/full update fields: `name`, `email`, `phoneNumber`, `bio`, optional `githubUrl`, optional `linkedInUrl`, `yearsOfExperience`; create also accepts optional `skillIds`.
- Developer response: `id`, `name`, `email`, `bio`, `yearsOfExperience`, `githubUrl`, `linkedinUrl`, `skills`, `activeProjectCount`, `createdAt`, `updatedAt`.
- Project create/full update: `title`, `description`, `ownerId`, optional `githubUrl`, optional `techStackIds`.
- Project response: `id`, `title`, `description`, `ownerId`, `ownerName`, `githubUrl`, `techStack`, `createdAt`.
- PUT replaces contract fields. PATCH omitted fields remain unchanged. Explicit null is rejected for entity-required fields (`name`, `email`, `phoneNumber`, `bio`, `yearsOfExperience` for Developer; `title`, `description`, `ownerId` for Project). Explicit null is allowed for nullable URL/tech-stack fields and clears those values.

## Checks performed

- Maven test suite/build.
- Developer create, list, retrieve, PUT, PATCH, nullable-null clearing, required-null 400.
- Project create, retrieve, skill search, projects-by-developer, PUT, and PATCH.
- PostgreSQL persistence and application restart/schema verification.

## Submission checks

Use `DevConnect-Lab01.postman_collection.json` or `API_REQUEST_CHECKLIST.md`. Verify matching/nonmatching skills, unknown IDs, duplicate/conflict cases, and restart persistence.

## Security note

Do not commit `application.properties` or database passwords. A credential may exist in repository history from earlier starter configuration; history cleanup/revocation should be handled separately and remains incomplete in this working tree.
