# Smart Queue API

## About the Project

Smart Queue API is a RESTful application developed with Spring Boot for managing customer queues in a service center.

The application allows customers to join the queue, view waiting customers, call the next customer, check their queue position, and remove customers from the queue.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Web
- PostgreSQL
- Gradle
- Lombok
- Jakarta Bean Validation

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/queue` | Add a new customer to the queue |
| GET | `/api/queue` | Get all waiting customers |
| GET | `/api/queue/{id}` | Get customer by ID |
| POST | `/api/queue/next` | Call the next customer |
| DELETE | `/api/queue/{id}` | Remove a customer from the queue |
| GET | `/api/queue/{id}` | Get customer's position in the queue |

## Database

PostgreSQL is used as the database.

Spring Data JPA is used for database operations, and Hibernate automatically creates or updates the database table based on the entity.

### Customer Status

- `WAITING` – Customer is waiting in the queue.
- `SERVING` – Customer is currently being served.
- `COMPLETED` – Customer service is completed.

## How to Run

1. Make sure PostgreSQL is running.
2. Configure database connection settings in `application.yml`.
3. Run the application using IntelliJ IDEA or Gradle.

## Concurrency Handling for `/next`

The `/next` endpoint uses **Pessimistic Locking** to prevent multiple concurrent requests from selecting the same waiting customer.

The repository method uses `@Lock(LockModeType.PESSIMISTIC_WRITE)` to lock the selected customer record.

The service method uses `@Transactional` so that the database lock remains active during the transaction.

This ensures that concurrent requests are handled safely when selecting the next customer.﻿
