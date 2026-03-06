# snippet-share

[中文文档](./README.zh-CN.md)

A lightweight service for sharing text and code snippets with unique links, expiration control, and view statistics.

## Features
- Create text/code snippets
- Generate unique short links
- Optional expiration (`10m`, `1h`, `1d`, `7d`, `never`)
- View count increment on access
- Basic input validation and global API error handling
- Minimal web pages for create/view

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Web + Validation + Data JPA + Thymeleaf
- PostgreSQL (runtime), H2 (tests)

## Quick Start
1. Start database:
```bash
docker compose up -d
```

2. Run app:
```bash
mvn spring-boot:run
```

3. Open:
- Home page: `http://localhost:8080/`
- View page: `http://localhost:8080/s/{shortCode}`

## API
### Create snippet
`POST /api/snippets`

Request:
```json
{
  "title": "Redis缓存击穿总结",
  "content": "缓存击穿是指热点 key 失效瞬间大量请求打到数据库...",
  "language": "text",
  "expireIn": "1d"
}
```

Response (`201`):
```json
{
  "id": 1,
  "shortCode": "aZ91xK",
  "shareUrl": "/s/aZ91xK",
  "expiresAt": "2026-03-07T10:00:00",
  "createdAt": "2026-03-06T10:00:00"
}
```

### Get snippet
`GET /api/snippets/{shortCode}`

Response (`200`):
```json
{
  "title": "Redis缓存击穿总结",
  "content": "缓存击穿是指热点 key 失效瞬间大量请求打到数据库...",
  "language": "text",
  "viewCount": 12,
  "createdAt": "2026-03-06T10:00:00",
  "expiresAt": "2026-03-07T10:00:00",
  "expired": false
}
```

Expired snippet returns `410 Gone`:
```json
{
  "code": "SNIPPET_EXPIRED",
  "message": "Snippet has expired."
}
```

## Project Structure
- `controller`: API + page endpoints
- `service`: business logic (create/query/expire/check/count)
- `repository`: JPA data access
- `model`: JPA entity
- `dto`: request/response objects
- `exception`: custom exceptions + global handler
- `util`: short-code generator

## Roadmap
- [x] Create snippets
- [x] View snippets by short code
- [x] Expiration support
- [x] View count statistics
- [ ] Syntax highlighting
- [ ] Redis caching for hot snippets
- [ ] Scheduled cleanup of expired snippets
