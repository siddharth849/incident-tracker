# 🚀 Incident Tracker – Full Stack Application

A full-stack Incident Management System built using:

- Backend: Spring Boot (Java)
- Frontend: AngularJS (1.8)
- Database: H2 (In-memory)
- Build Tool: Maven

The application allows engineers to:
- Create incidents
- View incidents in a paginated table
- Search incidents (debounced)
- Sort incidents by columns
- View incident details
- Update incident status/severity/owner
- Filter incidents (server-side supported)

---

# 📂 Project Structure

incident-tracker/
│
├── backend/     → Spring Boot Application  
├── frontend/    → AngularJS Application  
├── README.md  

---

# ⚙️ Prerequisites

Make sure you have installed:

- Java 17+
- Maven 3+
- Node.js

Check versions:

java -version  
mvn -version  
node -v  

---

# 🖥️ How to Run the Application

## 1️⃣ Run Backend (Spring Boot)

Navigate to backend folder:

cd backend  

Start the application:

mvn spring-boot:run  

Backend runs at:

http://localhost:8080  

Optional H2 Console:

http://localhost:8080/h2-console  

---

## 2️⃣ Run Frontend (AngularJS)

Open a new terminal.

Navigate to frontend folder:

cd frontend  

Start a simple HTTP server:

npx http-server -p 5500  

If http-server is not installed:

npm install -g http-server  

Open in browser:

http://127.0.0.1:5500  

⚠ Backend must be running before frontend.

---

# 📡 API Overview

Base URL:

http://localhost:8080/api/incidents  

---

## Create Incident

POST /api/incidents  

Request Body:

{
  "title": "Payment Service Down",
  "service": "Payment-Service",
  "severity": "SEV1",
  "status": "OPEN",
  "owner": "John Doe",
  "summary": "Service not responding"
}

---

## Get Incidents (Paginated + Filtered + Sorted)

GET /api/incidents  

Query Parameters:

- page → Page number (default 0)
- size → Page size (default 10)
- search → Search by title
- status → Filter by status
- severity → Filter by severity
- serviceName → Filter by service
- sortBy → Field to sort
- direction → asc / desc

Example:

GET /api/incidents?page=0&size=10&status=OPEN&sortBy=createdAt&direction=desc  

---

## Get Incident By ID

GET /api/incidents/{id}  

Returns full incident details.

---

## Update Incident

PATCH /api/incidents/{id}  

Partial update example:

{
  "status": "MITIGATED",
  "owner": "OnCall Engineer"
}

---

# 🏗️ Features Implemented

✔ Server-side pagination  
✔ Column sorting  
✔ Debounced search  
✔ RESTful PATCH updates  
✔ Detail page editing  
✔ Create incident workflow  
✔ Loading states  
✔ Clean modular structure  

---

# 🏗️ Design Decisions & Tradeoffs

## Constructor-Based Dependency Injection

Used constructor injection instead of field injection.

Why:
- Safer
- Immutable dependencies
- Easier to test
- Avoids null injection issues

Tradeoff:
- Slightly more verbose code

---

## Server-Side Pagination

Pagination, filtering, and sorting handled using:
- PageRequest
- JpaSpecificationExecutor

Why:
- Efficient for large datasets
- Scalable
- Reduces frontend complexity

Tradeoff:
- Slightly more complex backend logic

---

## Specification-Based Filtering

Used JPA Specification to dynamically build queries.

Why:
- Flexible filtering
- Easily extendable

Tradeoff:
- More verbose than simple repository methods

---

## AngularJS Routing (SPA)

Used AngularJS 1.x with ngRoute.

Why:
- Lightweight
- Simple setup
- Meets assignment scope

Tradeoff:
- Not as modern as React/Angular 2+
- Limited scalability

---

## PATCH for Partial Updates

Used PATCH instead of PUT.

Why:
- REST-compliant partial updates
- Efficient updates

Tradeoff:
- Requires conditional update logic

---

## H2 In-Memory Database

Used
