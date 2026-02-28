# Employee CRUD Application

A Spring Boot REST API application for managing employee records using JDBC and MySQL.

## Technologies Used

- Java 17
- Spring Boot 4.0.3
- Spring JDBC
- MySQL 8.0
- Docker Compose
- Maven

## Project Structure

```
src/main/java/com/vineet/crud/
├── controller/     # REST API endpoints
├── service/        # Business logic layer
├── dao/            # Data access layer (JDBC)
└── model/          # Entity classes
```

## Prerequisites

- Java 17 or higher
- Maven
- Docker Desktop (for MySQL container)

## Running the Application

1. Clone the repository
2. Run the application from IntelliJ IDEA (Docker Compose will automatically start MySQL container)
3. The application will start on `http://localhost:8080`
4. MySQL will run on port `3307`

## API Endpoints

Base URL: `http://localhost:8080/api/employees`

### 1. Create Employee (POST)

**Endpoint:** `POST /api/employees`

**curl Command:**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "Engineering"
  }'
```

**Response:**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "department": "Engineering"
}
```

### 2. Get Employee by ID (GET)

**Endpoint:** `GET /api/employees/{id}`

**curl Command:**
```bash
curl -X GET http://localhost:8080/api/employees/1
```

**Response:**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "department": "Engineering"
}
```

### 3. Get All Employees (GET)

**Endpoint:** `GET /api/employees`

**curl Command:**
```bash
curl -X GET http://localhost:8080/api/employees
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "Engineering"
  },
  {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "department": "Marketing"
  }
]
```

### 4. Update Employee (PUT)

**Endpoint:** `PUT /api/employees/{id}`

**curl Command:**
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe Updated",
    "email": "john.updated@example.com",
    "department": "Senior Engineering"
  }'
```

**Response:**
```json
{
  "id": 1,
  "name": "John Doe Updated",
  "email": "john.updated@example.com",
  "department": "Senior Engineering"
}
```

### 5. Delete Employee (DELETE)

**Endpoint:** `DELETE /api/employees/{id}`

**curl Command:**
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

**Response:** `204 No Content`

## Testing the API

### Complete Test Sequence

```bash
# 1. Create first employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name": "Alice Johnson", "email": "alice@example.com", "department": "HR"}'

# 2. Create second employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name": "Bob Williams", "email": "bob@example.com", "department": "Finance"}'

# 3. Get all employees
curl -X GET http://localhost:8080/api/employees

# 4. Get employee by ID
curl -X GET http://localhost:8080/api/employees/1

# 5. Update employee
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "Alice Johnson Updated", "email": "alice.updated@example.com", "department": "Senior HR"}'

# 6. Delete employee
curl -X DELETE http://localhost:8080/api/employees/2

# 7. Verify deletion
curl -X GET http://localhost:8080/api/employees
```

## Database Configuration

**Database:** employeedb  
**Port:** 3307  
**Username:** root  
**Password:** root

The database schema is automatically created when the Docker container starts.

## Docker Compose

The application uses Docker Compose to manage the MySQL container. The configuration is in `compose.yaml`:

- MySQL 8.0 image
- Automatic database initialization with `schema.sql`
- Persistent volume for data storage
- Port mapping: 3307:3306

## Troubleshooting

### Port Already in Use
If port 3307 is already in use, modify the port in:
- `compose.yaml` (ports section)
- `application.properties` (datasource URL)

### Container Not Starting
Ensure Docker Desktop is running before starting the application.

## License

This project is open source and available under the MIT License.
