# tiendo

Multi-tenant ordering system for restaurants. Each restaurant gets a public menu and an admin panel.

![Login screen](docs/tiendo_login.png)

## Stack
- Backend: Java 21, Spring Boot 4.1, PostgreSQL, Flyway
- Frontend: React, Vite, TypeScript

## Design
Brand guidelines, colors, typography and logo rules live in [`docs/brand.md`](docs/brand.md). Source design files are in `brand/`.

## Run

```
cp .env.example .env        # set POSTGRES_* and a real JWT_SECRET
docker compose up -d
cd backend && ./mvnw spring-boot:run
cd frontend && npm install && npm run dev
```

Requirements in `.env`:

- `JWT_SECRET` must be at least 32 bytes for HS256, e.g. `openssl rand -base64 48`.
  The placeholder in `.env.example` will start the app but is public — replace it.
- `JWT_EXPIRATION` is in milliseconds and must be numeric.

## Where to go

| URL | What |
|---|---|
| `http://localhost:5173/login` | Admin login |
| `http://localhost:5173/{slug}` | Public store page |

## Creating a user

There is **no signup**. Users live in the `users` table with a BCrypt hash, so the only
way to get in is to insert one. Generate a hash and link it to a tenant:

```
HASH=$(htpasswd -bnBC 10 "" 'your-password' | tr -d ':\n')
docker compose exec -T postgres psql -U "$POSTGRES_USER" -d "$POSTGRES_DB" -v hash="$HASH" <<'SQL'
INSERT INTO users (tenant_id, username, password_hash, role)
SELECT id, 'owner', :'hash', 'OWNER' FROM tenants WHERE slug = 'your-tenant';
SQL
```

Roles are `OWNER` and `STAFF`. The plain-text password never reaches the database.

## Tests

```
cd backend && ./mvnw test          # requires Postgres running
cd frontend && npm run build       # tsc -b + vite build
```
