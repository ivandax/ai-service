# AI Service

This project is a Spring Boot application that provides AI-related services via RESTful endpoints. It is designed to integrate with Firebase for authentication, allowing secure access to protected endpoints.

## Features
- **/chat/test**: Public endpoint to verify the service is running.
- **/chat/test-protected**: Example of a protected endpoint (authentication required).
- **/chat/ask**: Protected endpoint for AI-powered queries, requiring Firebase authentication. Accepts a POST request with a JSON payload `{ "message": string }`.

## Authentication
- The backend is designed to work with Firebase authentication tokens provided by the client (typically a Firebase app).
- Tokens are validated using the Firebase Admin SDK in Java.
- Custom Spring Security filters are used to enforce authentication on protected endpoints.

## Technologies Used
- Java 17+
- Spring Boot
- Spring Security
- Firebase Admin SDK

## Getting Started
1. **Clone the repository**
2. **Configure Firebase**: Place your Firebase Admin SDK JSON file in `src/main/resources/` and update `application.properties` as needed.
3. **Build and run**:
   ```sh
   ./gradlew bootRun
   ```
4. **Test endpoints**:
   - `GET /chat/test` (public)
   - `GET /chat/test-protected` (protected, requires valid Firebase token)
   - `POST /chat/ask` (protected, requires valid Firebase token, body: `{ "message": "your question" }`)

## Project Structure
- `src/main/java/com/culturetxt/ai_service/` - Main application code
- `src/main/resources/` - Configuration and static resources
- `build.gradle` - Build configuration

## License
This project is provided for educational and demonstration purposes.

## Notes

- For /chat/ask endpoint to work, we need to run models locally with ollama.
- ``ollama run phi3:mini`` Uses CPU only, slower than using GPU
- The /chat/ask endpoint expects a JSON payload: `{ "message": "your question" }` and returns the AI-generated response.
- Firebase authentication is required for /chat/ask. The client must send a valid Firebase token in the Authorization header as a Bearer token.
