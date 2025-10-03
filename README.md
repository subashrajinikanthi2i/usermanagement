## User Management Service (Spring Boot)

### Prerequisites
- Java 21
- Maven 3.9+
- Docker (for PostgreSQL via docker-compose)

### Run PostgreSQL
```bash
docker compose up -d
```

### Run the app
```bash
mvn spring-boot:run
```

### Auth
- Register: `POST /api/auth/register`
- Login: `POST /api/auth/login`

### Users (JWT required)
- Create: `POST /api/users`
- Get by id: `GET /api/users/{id}`
- List: `GET /api/users?page=0&size=10&sort=id,asc`
- Update: `PUT /api/users/{id}`
- Delete: `DELETE /api/users/{id}`

### cURL Examples
```bash
# Register
curl -s -X POST http://localhost:8080/api/auth/register \
  -H 'Content-Type: application/json' \
  -d '{"username":"alice","email":"alice@example.com","password":"password123"}'

# Login
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"usernameOrEmail":"alice","password":"password123"}' | jq -r .data.token)

# Create user
curl -s -X POST http://localhost:8080/api/users \
  -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' \
  -d '{"username":"bob","email":"bob@example.com","password":"secret456"}'

# Get by id (replace {UUID})
curl -s -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/users/{UUID}

# List
curl -s -H "Authorization: Bearer $TOKEN" 'http://localhost:8080/api/users?page=0&size=10&sort=id,desc'

# Update (replace {UUID})
curl -s -X PUT http://localhost:8080/api/users/{UUID} \
  -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' \
  -d '{"email":"alice+new@example.com"}'

# Delete (replace {UUID})
curl -s -X DELETE http://localhost:8080/api/users/{UUID} \
  -H "Authorization: Bearer $TOKEN"
```


