# CoderHack
This is a RESTful API service built with Spring Boot and MongoDB to manage a coding contest leaderboard. The application handles user registration, score updates, and leaderboard retrieval for a single contest.

## Features

- **User Management**: CRUD operations for user registration and deregistration.
- **Score Updates**: Users' scores can be updated, which automatically awards badges.
- **Leaderboard**: Users are retrieved sorted by their score in descending order.
- **Badges**: Badges are assigned based on a user's score.
- **Validation & Error Handling**: Basic validation for scores and appropriate HTTP status codes for errors.

## Technologies

- **Spring Boot**: For building the REST API.
- **MongoDB**: As the persistent data store.
- **Maven**: For dependency management.

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven
- MongoDB instance (local or remote)

### Setup

1.  **Clone the repository**: `git clone <repository-url>`
2.  **Configure MongoDB**: Open `src/main/resources/application.properties` and configure your MongoDB connection URI.
    ```properties
    spring.data.mongodb.uri=mongodb://localhost:27017/coderhack_db
    ```
3.  **Run the application**:
    -   From your IDE: Run the `CoderHackApplication` class.
    -   From the command line: `./gradlew bootrun`

### API Endpoints

The API is accessible at `http://localhost:8080`.

| Method | Endpoint | Description | Request Body | Response |
| :--- | :--- | :--- | :--- | :--- |
| **GET** | `/users` | Retrieves the sorted leaderboard of all users. | N/A | `200 OK` with a list of users. |
| **GET** | `/users/{userId}` | Retrieves a specific user's details. | N/A | `200 OK` with user details or `404 Not Found`. |
| **POST**| `/users` | Registers a new user. | `{ "userId": "user123", "username": "JohnDoe" }` | `201 Created` with new user details or `400 Bad Request`. |
| **PUT** | `/users/{userId}` | Updates a user's score. | `{ "score": 75 }` | `200 OK` with updated user details or `400 Bad Request`/`404 Not Found`. |
| **DELETE** | `/users/{userId}` | Deregisters a user. | N/A | `204 No Content` or `404 Not Found`. |

## Postman Collection

A public Postman collection for testing the API can be found here:
[Postman Collection Link](https://web.postman.co/workspace/My-Workspace~c7c327f8-2d34-46d9-8bcb-43d777369fb8/collection/34100197-e6e2506e-e98c-465e-8914-66386bc21e34?action=share&source=copy-link&creator=34100197)
