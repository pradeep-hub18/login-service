# Login Service Application

This is a simple Java login application built using Spring Boot. The application provides authentication features, allowing users to register and log in.

## Project Structure

```
login-service
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── login
│   │   │               ├── LoginServiceApplication.java
│   │   │               ├── controller
│   │   │               │   └── AuthController.java
│   │   │               ├── model
│   │   │               │   └── User.java
│   │   │               ├── repository
│   │   │               │   └── UserRepository.java
│   │   │               └── service
│   │   │                   └── UserService.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── login
│                       └── LoginServiceApplicationTests.java
├── Dockerfile
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd login-service
   ```

2. **Build the application**:
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the application**:
   Open your browser and navigate to `http://localhost:8080`.

## Docker Instructions

To build and run the application using Docker, follow these steps:

1. **Build the Docker image**:
   ```bash
   docker build -t login-service .
   ```

2. **Run the Docker container**:
   ```bash
   docker run -p 8080:8080 login-service
   ```

## Usage

- **Register a new user**: Send a POST request to `/api/auth/register` with the user details.
- **Login**: Send a POST request to `/api/auth/login` with the username and password.

## License

This project is licensed under the MIT License.