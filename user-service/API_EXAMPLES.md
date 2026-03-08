# User Service API Examples

## Authentication APIs

### 1. Register New User

```http
POST http://localhost:8081/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

**Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "userId": 1,
  "email": "john@example.com",
  "role": "USER"
}
```

### 2. Login

```http
POST http://localhost:8081/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}
```

**Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "userId": 1,
  "email": "john@example.com",
  "role": "USER"
}
```

## User APIs (Requires Authentication)

### 3. Get User Profile

```http
GET http://localhost:8081/users/profile
Authorization: Bearer <your-jwt-token>
```

**Response:**

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "USER",
  "createdAt": "2026-03-06T12:00:00"
}
```

### 4. Update User Profile

```http
PUT http://localhost:8081/users/profile
Authorization: Bearer <your-jwt-token>
Content-Type: application/json

{
  "name": "John Updated",
  "password": "newpassword123"
}
```

**Response:**

```json
{
  "id": 1,
  "name": "John Updated",
  "email": "john@example.com",
  "role": "USER",
  "createdAt": "2026-03-06T12:00:00"
}
```

## Admin APIs (Requires ADMIN Role)

### 5. Get All Users

```http
GET http://localhost:8081/admin/users
Authorization: Bearer <admin-jwt-token>
```

**Response:**

```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER",
    "createdAt": "2026-03-06T12:00:00"
  },
  {
    "id": 2,
    "name": "Admin User",
    "email": "admin@example.com",
    "role": "ADMIN",
    "createdAt": "2026-03-06T11:00:00"
  }
]
```

### 6. Delete User

```http
DELETE http://localhost:8081/admin/users/1
Authorization: Bearer <admin-jwt-token>
```

**Response:**

```
User deleted successfully
```

### 7. Promote User to Admin

```http
PUT http://localhost:8081/admin/users/1/promote
Authorization: Bearer <admin-jwt-token>
```

**Response:**

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "ADMIN",
  "createdAt": "2026-03-06T12:00:00"
}
```

## Error Responses

### Validation Error (400)

```json
{
  "status": 400,
  "errors": {
    "email": "Email should be valid",
    "password": "Password must be at least 6 characters"
  },
  "timestamp": "2026-03-06T12:00:00"
}
```

### Unauthorized (401)

```json
{
  "status": 401,
  "message": "Invalid email or password",
  "timestamp": "2026-03-06T12:00:00"
}
```

### Not Found (404)

```json
{
  "status": 404,
  "message": "User not found",
  "timestamp": "2026-03-06T12:00:00"
}
```

### Duplicate Email (400)

```json
{
  "status": 400,
  "message": "Email already exists",
  "timestamp": "2026-03-06T12:00:00"
}
```

## Testing Flow

1. **Register a new user** → Get JWT token
2. **Login with credentials** → Get JWT token
3. **Access user profile** → Use JWT token in Authorization header
4. **Update profile** → Use JWT token
5. **Admin operations** → Use ADMIN JWT token

## Notes

- All protected endpoints require `Authorization: Bearer <token>` header
- JWT tokens expire after 24 hours
- Passwords are encrypted using BCrypt
- Email must be unique
- Default role for new users is USER
- Only ADMIN can promote users or delete them
