# 🤝 Volunteer ↔ Senior Citizen Help Platform
### Spring Boot Backend — College Project

---

## 🚀 Setup

### 1. Create the database
```sql
CREATE DATABASE volunteer_db;
```
Then run `schema.sql` for the tables + sample data.

### 2. Update `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/volunteer_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Run
```bash
mvn spring-boot:run
```
Server starts at **http://localhost:8080**

---

## 📁 Project Structure

```
src/main/java/com/college/volunteerapp/
├── VolunteerAppApplication.java
├── config/
│   ├── GlobalExceptionHandler.java   ← Clean error responses
│   └── WebConfig.java                ← CORS (all public)
├── controller/
│   ├── AuthController.java           ← /api/auth
│   └── HelpRequestController.java    ← /api/requests
├── service/
│   ├── AuthService.java
│   └── HelpRequestService.java
├── repository/
│   ├── UserRepository.java
│   └── HelpRequestRepository.java
├── model/
│   ├── User.java
│   ├── UserRole.java          (VOLUNTEER | SENIOR_CITIZEN)
│   ├── HelpRequest.java
│   └── RequestStatus.java     (OPEN | ACCEPTED)
└── dto/
    ├── SignupRequest.java
    ├── LoginRequest.java
    ├── UserResponse.java
    ├── HelpRequestDTO.java
    ├── HelpRequestResponse.java
    └── ApiResponse.java       ← All responses wrapped in this
```

---

## 🔑 Auth Endpoints

### ▶ Signup
```
POST /api/auth/signup
```
**Body:**
```json
{
  "name": "Arjun Sharma",
  "email": "arjun@example.com",
  "password": "pass123",
  "phone": "9876543210",
  "address": "Civil Lines, Raipur",
  "role": "VOLUNTEER"
}
```
Role must be `VOLUNTEER` or `SENIOR_CITIZEN`.

**Response:**
```json
{
  "success": true,
  "message": "Account created successfully",
  "data": {
    "id": 1,
    "name": "Arjun Sharma",
    "email": "arjun@example.com",
    "phone": "9876543210",
    "address": "Civil Lines, Raipur",
    "role": "VOLUNTEER"
  }
}
```

---

### ▶ Login
```
POST /api/auth/login
```
**Body:**
```json
{
  "email": "arjun@example.com",
  "password": "pass123"
}
```
**Response:** Same `UserResponse` shape as signup.  
> 💡 **Save the `id` from this response** — you'll pass it as `seniorCitizenId` or `volunteerId` in all subsequent requests.

---

## 📋 Help Request Endpoints

### ▶ Senior Citizen: Post a new request
```
POST /api/requests
```
**Body:**
```json
{
  "title": "Need help with grocery shopping",
  "description": "I need someone to pick up vegetables from the market on Saturday morning.",
  "category": "Grocery Shopping",
  "seniorCitizenId": 1
}
```

---

### ▶ Volunteer Main Page: All OPEN requests
```
GET /api/requests/open
```
Returns all requests not yet accepted — shown to every volunteer on the home page.

---

### ▶ Volunteer: Accept a request
```
PUT /api/requests/{requestId}/accept?volunteerId=3
```
- Sets status to `ACCEPTED`
- Assigns the volunteer
- **Automatically disappears from `/open`** (no duplicate acceptance possible)
- Response includes volunteer's contact details (phone, address) — shown to senior citizen

---

### ▶ Senior Citizen: View all their requests
```
GET /api/requests/senior/{seniorCitizenId}
```
Returns all their requests (OPEN + ACCEPTED).  
Accepted requests include the volunteer's name and phone number.

---

### ▶ Volunteer: View their accepted requests
```
GET /api/requests/volunteer/{volunteerId}/accepted
```

---

### ▶ Get a single request by ID
```
GET /api/requests/{requestId}
```

---

### ▶ Senior Citizen: Delete/cancel an OPEN request
```
DELETE /api/requests/{requestId}?seniorCitizenId=1
```
Only works if the request is still OPEN and belongs to that senior citizen.

---

## 🔄 Request Lifecycle

```
Senior Citizen POSTs request
         │
         ▼
    Status: OPEN  ──── visible on GET /api/requests/open (volunteer home page)
         │
         │  Volunteer accepts (PUT /accept)
         ▼
   Status: ACCEPTED ── removed from /open (no duplicate acceptance)
         │
         ├─► Volunteer sees it on  GET /api/requests/volunteer/{id}/accepted
         └─► Senior Citizen sees it on GET /api/requests/senior/{id}
                (includes volunteer name + phone)
```

---

## 📦 All Responses Follow This Shape

```json
{
  "success": true | false,
  "message": "Human-readable message",
  "data": { ... } | [ ... ] | null
}
```

---

## 🔐 Adding Spring Security Later

When you add security, here's what to change:

1. **Add dependency** in `pom.xml`:
   ```xml
   <dependency>
     <groupId>org.springframework.boot</groupId>
     <artifactId>spring-boot-starter-security</artifactId>
   </dependency>
   ```

2. **Hash passwords** in `AuthService.signup()`:
   ```java
   user.setPassword(passwordEncoder.encode(request.getPassword()));
   ```
   And in `login()`:
   ```java
   passwordEncoder.matches(request.getPassword(), user.getPassword())
   ```

3. **Add JWT** or session-based auth and move CORS config into `SecurityFilterChain`.

---

## ✅ Categories (suggestions for frontend dropdown)

- Grocery Shopping
- Medical Appointment
- Home Repair
- Cooking Assistance
- Transportation
- Technology Help
- Companionship
- Other
