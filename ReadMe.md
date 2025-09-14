# Auth Service

### Reference Documentation

This service handles user authentication functionalities for the application. It provides endpoints for:
1. User Registration
2. User Login
3. JWT Token Validation

### Key Features

1. Uses Spring Security with JWT (JSON Web Token) for stateless authentication.
2. Stores user credentials securely using BCrypt password encoding.
3. Validates incoming requests using a custom JWT filter.
4. Protects all endpoints by default, allowing only authenticated access except for registration and login.

### Curls

1. curl --location 'http://localhost:8080/auth/register' \
--header 'Content-Type: application/json' \
--data-raw '{
  "userName": "<username>",
  "password": "<password>"
}
'

2. curl --location 'http://localhost:8080/auth/login' \
--header 'Content-Type: application/json' \
--data-raw '{
  "userName": "<username>",
  "password": "<password>"
}
'
3. curl --location 'http://localhost:8080/auth/validUser' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <JWT Token>' \
--data '{
  "userName": "<username>",
  "password": "<password>"
}
'
