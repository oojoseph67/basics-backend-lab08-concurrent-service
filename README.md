# Laboratory Work 8 — Concurrent Data Processing Service

Ktor service that builds a user dashboard from three simulated external calls using Kotlin coroutines.

## Contents
- `com.example.concurrent.Models` — `UserProfile`, `Order`, `Recommendation`, `UserDashboard`
- `com.example.concurrent.ExternalServices` — simulated profile (500 ms), orders (800 ms), recommendations (600 ms)
- `com.example.concurrent.DashboardService` — `async`/`await` concurrent aggregation
- `com.example.concurrent.BenchmarkKt` — sequential vs concurrent performance measurement
- `com.example.concurrent.DashboardRoutes` — `GET /api/dashboard/{userId}`
- `com.example.ApplicationKt` — Ktor server on port 8080

## Run benchmark
```bash
./gradlew -q benchmark --console=plain
```
Expected: sequential ≈ 1960 ms vs concurrent ≈ 815 ms (bounded by the slowest call, 800 ms).

## Run server
```bash
./gradlew run
curl http://localhost:8080/api/dashboard/1
```
