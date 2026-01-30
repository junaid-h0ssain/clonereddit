# CloneReddit API Documentation

## Base URL
All endpoints are prefixed with `/api/v1`

## Authentication
This API uses **HTTP Basic Authentication**. Include credentials in the `Authorization` header for protected endpoints.

```
Authorization: Basic base64(email:password)
```

---

## User Endpoints

### Register User
Create a new user account.

**Endpoint:** `POST /api/v1/users/register`  
**Auth Required:** No

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "secret123",
  "profession": "Developer"
}
```

**Validation Rules:**
| Field | Rules |
|-------|-------|
| name | Required, 2-50 characters |
| email | Required, valid email format |
| password | Required, 6-100 characters |
| profession | Optional, max 100 characters |

**Success Response (201 Created):**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "profession": "Developer",
    "role": "USER"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- **Duplicate Email (409 Conflict):** If the email is already registered, returns error with message "Email already registered: {email}"
- **Validation Errors (400 Bad Request):** Returns field-level validation errors

---

### Get Current User Profile
Get the authenticated user's profile.

**Endpoint:** `GET /api/v1/users/me`  
**Auth Required:** Yes

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "profession": "Developer",
    "role": "USER"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- **Not Authenticated (401 Unauthorized):** If no valid credentials provided

---

### Get User by ID
Get a user's public profile.

**Endpoint:** `GET /api/v1/users/{id}`  
**Auth Required:** No

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | User ID |

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "profession": "Developer",
    "role": "USER"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- **User Not Found (404 Not Found):** If user ID doesn't exist, returns "User not found with id: {id}"

---

### Get User's Posts
Get all posts by a specific user with pagination.

**Endpoint:** `GET /api/v1/users/{id}/posts`  
**Auth Required:** No

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | User ID |

**Query Parameters:**
| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | int | 0 | Page number (0-indexed) |
| size | int | 20 | Number of items per page |
| sort | string | - | Sort field and direction (e.g., `createdAt,desc`) |

**Example:** `GET /api/v1/users/1/posts?page=0&size=10&sort=createdAt,desc`

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "content": [
      {
        "id": 1,
        "title": "My First Post",
        "contents": "Hello world!",
        "userId": 1,
        "userName": "John Doe",
        "createdAt": "2026-01-31T10:00:00"
      }
    ],
    "pageable": { ... },
    "totalElements": 1,
    "totalPages": 1,
    "last": true,
    "first": true,
    "empty": false
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- Returns empty content array if user has no posts
- Works even if user ID doesn't exist (returns empty results)

---

## Post Endpoints

### Create Post
Create a new post.

**Endpoint:** `POST /api/v1/posts`  
**Auth Required:** Yes

**Request Body:**
```json
{
  "title": "My First Post",
  "contents": "This is the content of my post."
}
```

**Validation Rules:**
| Field | Rules |
|-------|-------|
| title | Required, 3-200 characters |
| contents | Required, 1-10000 characters |

**Success Response (201 Created):**
```json
{
  "success": true,
  "message": "Post created successfully",
  "data": {
    "id": 1,
    "title": "My First Post",
    "contents": "This is the content of my post.",
    "userId": 1,
    "userName": "John Doe",
    "createdAt": "2026-01-31T10:00:00"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- **Not Authenticated (401 Unauthorized):** Must be logged in to create posts
- **Validation Errors (400 Bad Request):** Returns field-level validation errors

---

### Get All Posts
Get all posts with pagination (newest first by default).

**Endpoint:** `GET /api/v1/posts`  
**Auth Required:** No

**Query Parameters:**
| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | int | 0 | Page number (0-indexed) |
| size | int | 20 | Number of items per page |

**Example:** `GET /api/v1/posts?page=0&size=10`

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "content": [
      {
        "id": 2,
        "title": "Newer Post",
        "contents": "...",
        "userId": 1,
        "userName": "John Doe",
        "createdAt": "2026-01-31T11:00:00"
      },
      {
        "id": 1,
        "title": "Older Post",
        "contents": "...",
        "userId": 1,
        "userName": "John Doe",
        "createdAt": "2026-01-31T10:00:00"
      }
    ],
    "totalElements": 2,
    "totalPages": 1
  },
  "timestamp": "2026-01-31T12:00:00"
}
```

**Edge Cases:**
- Returns empty content array if no posts exist

---

### Get Post by ID
Get a single post by its ID.

**Endpoint:** `GET /api/v1/posts/{id}`  
**Auth Required:** No

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | Post ID |

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "id": 1,
    "title": "My First Post",
    "contents": "This is the content of my post.",
    "userId": 1,
    "userName": "John Doe",
    "createdAt": "2026-01-31T10:00:00"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

**Edge Cases:**
- **Post Not Found (404 Not Found):** If post ID doesn't exist, returns "Post not found with id: {id}"

---

### Update Post
Update an existing post. Only the post owner can update their post.

**Endpoint:** `PUT /api/v1/posts/{id}`  
**Auth Required:** Yes

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | Post ID |

**Request Body:**
```json
{
  "title": "Updated Title",
  "contents": "Updated content"
}
```

Both fields are optional - only provided fields will be updated.

**Validation Rules:**
| Field | Rules |
|-------|-------|
| title | Optional, 3-200 characters if provided |
| contents | Optional, 1-10000 characters if provided |

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Post updated successfully",
  "data": {
    "id": 1,
    "title": "Updated Title",
    "contents": "Updated content",
    "userId": 1,
    "userName": "John Doe",
    "createdAt": "2026-01-31T10:00:00"
  },
  "timestamp": "2026-01-31T11:00:00"
}
```

**Edge Cases:**
- **Post Not Found (404 Not Found):** If post ID doesn't exist
- **Unauthorized (403 Forbidden):** If trying to update another user's post, returns "You can only edit your own posts"
- **Not Authenticated (401 Unauthorized):** If not logged in
- **Empty Update:** If both fields are null/blank, no changes are made

---

### Delete Post
Delete a post. Only the post owner can delete their post.

**Endpoint:** `DELETE /api/v1/posts/{id}`  
**Auth Required:** Yes

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | Post ID |

**Success Response (200 OK):**
```json
{
  "success": true,
  "message": "Post deleted successfully",
  "data": null,
  "timestamp": "2026-01-31T11:00:00"
}
```

**Edge Cases:**
- **Post Not Found (404 Not Found):** If post ID doesn't exist
- **Unauthorized (403 Forbidden):** If trying to delete another user's post, returns "You can only delete your own posts"
- **Not Authenticated (401 Unauthorized):** If not logged in

---

## Error Response Format

All errors follow a consistent format:

```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "timestamp": "2026-01-31T10:00:00"
}
```

**Validation Error Response (400 Bad Request):**
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "email": "Please provide a valid email address",
    "password": "Password must be between 6 and 100 characters"
  },
  "timestamp": "2026-01-31T10:00:00"
}
```

---

## HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 400 | Bad Request - Validation errors |
| 401 | Unauthorized - Authentication required |
| 403 | Forbidden - Not authorized for this action |
| 404 | Not Found - Resource doesn't exist |
| 409 | Conflict - Duplicate resource (e.g., email) |
| 500 | Internal Server Error - Unexpected error |

---

## Development Tools

### H2 Database Console
Access the in-memory database at: `http://localhost:8080/h2-console`

**Connection Settings:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

---

## Common Edge Cases Summary

1. **Authentication Issues**
   - Missing credentials → 401 Unauthorized
   - Invalid credentials → 401 Unauthorized

2. **Authorization Issues**
   - Editing/deleting another user's post → 403 Forbidden

3. **Resource Not Found**
   - Invalid user ID → 404 Not Found
   - Invalid post ID → 404 Not Found

4. **Validation Failures**
   - Empty required fields → 400 Bad Request with field errors
   - Field length violations → 400 Bad Request with field errors
   - Invalid email format → 400 Bad Request with field errors

5. **Duplicate Data**
   - Registering with existing email → 409 Conflict

6. **Pagination Edge Cases**
   - Page beyond available data → Returns empty content array
   - Negative page number → Spring handles gracefully
   - Very large page size → Returns all available items
