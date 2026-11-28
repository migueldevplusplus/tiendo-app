# AGENTS.md

Multi-tenant restaurant ordering system. `backend/` is a Spring Boot API, `frontend/` is a React SPA. They are independent projects — there is no root build, test runner, or workspace config.

## Commands

Run backend commands from `backend/`:

- `./mvnw spring-boot:run` — API on `:8080`
- `./mvnw test` — full suite; requires Postgres and the root `.env` because `TiendoApiApplicationTests` boots a real Spring context
- `./mvnw -Dtest=TenantServiceTest test` — single test class; pure unit tests (`TenantTest`, `TenantServiceTest`, `JwtServiceTest`) run without a database

Run frontend commands from `frontend/`:

- `npm install && npm run dev` — Vite on `:5173`
- `npm run build` — runs `tsc -b` (the only typecheck) then `vite build`
- `npm run lint` — oxlint, config in `frontend/.oxlintrc.json`

There is no backend lint/formatter config, no frontend test runner, and no CI workflow. Don't invent commands.

## Setup and environment

- `cp .env.example .env` at the repo root. Set `POSTGRES_*` and a real `JWT_SECRET` (HS256 requires ≥32 bytes, e.g. `openssl rand -base64 48`). `JWT_EXPIRATION` is milliseconds and must stay numeric; the example uses `43200000` (12h).
- `docker compose up -d` starts only Postgres 17 on `5432`. Credentials are fixed in the `postgres-data` volume on first start; changing `.env` later requires `docker compose down -v`.
- The backend reads the root `.env` via `spring.config.import=optional:file:../.env[.properties]`. Start Maven from `backend/` so `../.env` resolves; missing `JWT_SECRET` fails startup.
- Frontend API base URL is `VITE_API_URL` in the committed `frontend/.env.development` (default `http://localhost:8080`). There is no Vite proxy, so the browser calls the API directly and CORS matters. The allowlist is `CORS_ALLOWED_ORIGINS` (default `http://localhost:5173,http://localhost:5174`).

## Backend

- Root package is `com.miguelmora.tiendo_api` (underscore, not a dot). Features live in `auth/`, `tenant/`, and `common/{security,error}`; request/response records go in a feature's `dtos/`.
- Endpoints so far: `GET /api/v1/public/tenants/{slug}`, `POST /api/v1/auth/login`.
- Flyway owns the schema: add `V<N>__*.sql` under `backend/src/main/resources/db/migration`. `spring.jpa.hibernate.ddl-auto=validate` means an entity change without a matching migration fails at startup. Never edit migrations that have already been applied.
- Soft delete is a `disabled_at` timestamp. Repositories must filter with `...DisabledAtIsNull`; mutate state through domain methods (`enable()`, `disable()`, `updateProfile()`), not setters.
- Entities use UUID v7 ids (`@UuidGenerator(style = VERSION_7)`), Lombok `@Getter`, and a protected no-arg constructor. DTOs are Java records; mapping factories such as `PublicTenantResponse.from(...)` keep mapping out of controllers.
- Multi-tenancy: users carry `tenant_id`; JWTs include `tenantId` and `role` claims (`OWNER`, `STAFF`). Security is stateless. Only `/api/v1/public/**` and `/api/v1/auth/**` are public; everything else needs `Authorization: Bearer <jwt>`.
- There is no signup endpoint and no seed. Users only exist if inserted manually into `users` with a BCrypt hash; see the README. Dropping the Postgres volume deletes every account.
- Errors are RFC 9457 `ProblemDetail` objects produced by `GlobalExceptionHandler`. Add new mappings there instead of returning ad-hoc error bodies.

## Frontend

- React 19 + react-router v8: import `Routes`, `Route`, and `BrowserRouter` from `"react-router"`, not `react-router-dom`. Routes are `/login` (login) and `/:slug` (public store); keep static paths before dynamic ones so they are not shadowed.
- Tailwind v4 is wired through `@tailwindcss/vite`; the CSS entry is `@import "tailwindcss"` in `src/index.css`. There is no `tailwind.config.js`; theme customization goes in the `@theme` block of that file.
- Inter is self-hosted via `@fontsource-variable/inter` (imported in `src/index.css`). `@theme` sets `--font-sans`, so every Tailwind utility inherits it without per-element classes.
- All user-facing copy is in Spanish (`lang="es"` in `index.html`). Code identifiers, comments and commits stay in English.
- Brand rules live in `docs/brand.md`: palette (`primary` `#0052FF`, `navy` `#0B132B`) as `@theme` tokens, white backgrounds, generous radii. Use `bg-primary` / `text-navy`, never raw hex. Design sources are in `brand/`; served assets in `frontend/public/`. Follow the guide for any new UI.
- `@tanstack/react-query` is installed but not wired (no `QueryClientProvider`). Existing data fetching uses `fetch` + `useEffect` under `src/api/` and `src/pages/`.
- Auth HTTP calls live in `src/api/auth.ts`; token persistence and session restoration live in `src/auth/session.ts` (`getStoredSession()` decodes the JWT and checks `exp`). Keep `src/api/*` HTTP-only.
- TypeScript enforces `verbatimModuleSyntax` (use `import type` for type-only imports) and rejects unused locals/parameters. `npm run lint` only warns, but `tsc -b` fails the build, so remove unused declarations before building.
- `src/api/tenant.ts` maps HTTP 404 to `STORE_NOT_FOUND`; keep that error-code pattern when adding pages.

## Workflow

- Commits follow Conventional Commits, scoped by feature or area: `feat(tenant): ...`, `feat(auth): ...`, `chore(setup): ...`, `docs: ...`.
- Use `.github/pull_request_template.md` for PR descriptions, including the verification section.
