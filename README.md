# ShareWay — Smart Carpool Matching for Daily Commuters

ShareWay helps people who travel similar routes at similar times find each
other and share rides. Post a commute (as a driver or rider), and the app
matches you with compatible routes using a distance + time-window algorithm.

## Stack

- **Backend:** Spring Boot 3 (Java 17), Spring Data JPA, H2 database (file-based, zero setup)
- **Frontend:** React (Vite), React Router

## Project structure

```
ShareWay/
├── backend/     Spring Boot REST API (port 8080)
└── frontend/    React app (port 5173)
```

## Prerequisites

- Java 17+ and Maven (or use the included `mvnw` if you add one — see note below)
- Node.js 18+ and npm

## 1. Run the backend

```bash
cd backend
mvn spring-boot:run
```

The first run will download dependencies from Maven Central (requires
internet access) and may take a minute. Once started, the API is live at
`http://localhost:8080/api`.

The database is H2, stored as a local file at `backend/data/sharewaydb` —
no MySQL/Postgres installation needed. Data persists between restarts.
You can browse it at `http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:file:./data/sharewaydb`, user `sa`, blank password).

> **Want MySQL instead?** See the commented instructions at the bottom of
> `backend/src/main/resources/application.properties`.

## 2. Run the frontend

In a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173` in your browser.

## How to use it

1. **Create an account** (or log in) on the landing page.
2. **Post a commute** — choose Driver or Rider, enter your start/end
   location names with latitude/longitude, and your departure time window.
3. Go to **Find matches** on your posted commute to see compatible routes
   (opposite role, nearby start/end points, overlapping time window).
4. **Send a ride request** to a match — the other person sees it under
   **Requests** and can accept or decline.

Don't have real coordinates handy? Search "[place name] latitude
longitude" — the numbers just need to be roughly right for matching to work.
Try posting two commutes (e.g. log out and register a second test account)
with nearby coordinates and overlapping times to see a match appear.

## The core algorithm (worth knowing for interviews)

`MatchingService.java` matches a commute against opposite-role commutes
using two checks:

- **Proximity:** the Haversine formula calculates great-circle distance
  between start points and end points; both must be within 5 km (configurable).
- **Time overlap:** two departure windows `[aStart, aEnd]` and
  `[bStart, bEnd]` overlap if `aStart <= bEnd AND bStart <= aEnd`.

This is what gives the project an actual technical talking point beyond
basic CRUD.

## Scope notes

This is intentionally a focused MVP, not a production system:

- Passwords are stored in plain text for simplicity — in production, use
  BCrypt (Spring Security's `PasswordEncoder`) before saving.
- No JWT/session auth — the logged-in user's id/name is kept in the
  frontend's local storage. Fine for a demo; add Spring Security + JWT if
  you want to extend this further.
- Locations are entered as raw lat/lng rather than via a map picker — a
  natural "v2" feature would be a Leaflet/Google Maps location picker.
- No live GPS tracking or payments — this is a matching/posting app, not
  a full ride-hailing platform.

## Suggested extensions (good for showing initiative)

- Swap the lat/lng number inputs for a map click-to-pin component (Leaflet)
- Add Spring Security + JWT for real authentication
- Add a "settle automatically" cron job to expire old pending requests
- Add WebSocket-based live notifications when a new match request arrives
