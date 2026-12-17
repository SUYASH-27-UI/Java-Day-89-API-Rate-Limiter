# Java-Day-89-API-Rate-Limiter
# Java Day 89 – API Rate Limiter Simulator

## Description
A Java application that simulates an API rate limiter using the sliding window algorithm. Each user can make a limited number of requests within a configured time window.

## File
- `Main.java`

## Concepts Used
- Sliding Window Algorithm
- HashMap
- ArrayDeque
- Queue Operations
- Synchronization
- Object-Oriented Programming

## Features
- Configurable request limit.
- Configurable time window.
- Separate request tracking for each user.
- Rejects requests after the limit is reached.
- Removes expired requests automatically.
- Synchronized request processing.

## How to Compile
```bash
javac Main.java
```

## How to Run
```bash
java Main
```

## Example Configuration
- Maximum requests: 3
- Time window: 10 seconds

## Learning Outcome
Learned how rate limiting controls API traffic using a sliding window and per-user request tracking.

## Note
This is an in-memory simulator. Requests for each user should be supplied in chronological timestamp order. It does not connect to a real API server.
