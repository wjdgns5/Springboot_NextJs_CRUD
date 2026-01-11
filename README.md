# Spring Boot + Next.js CRUD (게시판)

Spring Boot(Backend)와 Next.js(Frontend)를 결합한 **게시판 CRUD** 예제 프로젝트입니다.  
프론트엔드는 Next.js(App Router)로 UI를 구성하고, 백엔드는 Spring Boot로 REST API를 제공합니다.

---

## 주요 기능

- 게시글 목록 조회
- 게시글 상세 조회
- 게시글 작성
- 게시글 수정
- 게시글 삭제

---

## 기술 스택

### Backend
- Java 17
- Spring Boot (Gradle)
- Spring Web (REST API)
- Spring Data JPA
- H2 Database (In-Memory)
- Swagger UI (springdoc-openapi)

### Frontend
- Next.js (App Router)
- React
- TypeScript
- Axios

---

## 폴더 구조

| 경로 | 설명 |
|------|------|
| `README.md` | 프로젝트 개요/실행 방법/API 문서 |
| `spring_back/neo/` | Spring Boot 백엔드 (Gradle) |
| `next_front/` | Next.js 프론트엔드 |

---

## DB (H2 In-Memory)

서버 실행 시 H2 In-Memory DB를 사용합니다.  
서버를 재시작하면 데이터는 초기화됩니다.

- H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: 없음

---

## API 명세

Base URL: `http://localhost:8080`

| Method | Endpoint | 설명 |
|------:|----------|------|
| POST | `/board/created` | 게시글 작성 |
| GET | `/board/search/{id}` | 게시글 상세 조회 |
| GET | `/board/search-All` | 게시글 전체 조회 |
| PATCH | `/board/patch/{id}` | 게시글 수정 |
| DELETE | `/board/delete/{id}` | 게시글 삭제 |