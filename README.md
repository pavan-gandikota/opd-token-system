#OPD Token Management System

A **Spring Boot–based backend application** designed to manage OPD (Outpatient Department) token booking efficiently.
The system supports doctor-wise slot allocation, token booking, emergency handling, and real-time availability tracking.

This project demonstrates **backend development skills**, **REST API design**, and **database handling using Spring Boot & JPA**.

---

## Features
*  Doctor management
*  Time-slot based appointment system
*  Token booking (Normal & Emergency)
*  Real-time slot availability
*  Token cancellation
*  Priority-based emergency handling
* ️ H2 in-memory database
*  RESTful API architecture

---

## Tech Stack

* **Java 25**
* **Spring Boot 3.1.5**
* **Spring Data JPA**
* **Hibernate ORM**
* **H2 Database**
* **Maven**
* **Embedded Tomcat**

---

## Project Structure

```
src/main/java
 └── com.opd.token
     ├── controller
     ├── service
     ├── repository
     ├── entity
     └── OpdTokenApplication.java
```

---

## How to Run the Project

### Step 1: Clone Repository

```bash
git clone https://github.com/pavan-gandikota/opd-token-system.git
```

### Step 2: Open in IDE

Open in **IntelliJ IDEA** or **VS Code**

### Step 3: Run Application

Run:

```
OpdTokenApplication.java
```

### Step 4: Access Application

* **Backend API:**
  [http://localhost:8080](http://localhost:8080)

* **H2 Database Console:**
  [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

  ```
  JDBC URL: jdbc:h2:mem:opddb
  Username: sa
  Password: (leave empty)
  ```

---

## API Endpoints

### Doctors

| Method | Endpoint     | Description     |
| ------ | ------------ | --------------- |
| GET    | /api/doctors | Get all doctors |

### Slots

| Method | Endpoint             | Description     |
| ------ | -------------------- | --------------- |
| GET    | /api/slots           | All slots       |
| GET    | /api/slots/available | Available slots |

### Tokens

| Method | Endpoint                | Description     |
| ------ | ----------------------- | --------------- |
| POST   | /api/tokens/book        | Book token      |
| POST   | /api/tokens/emergency   | Emergency token |
| PUT    | /api/tokens/{id}/cancel | Cancel token    |
| GET    | /api/tokens             | View all tokens |

---

##  Sample Test Case

### Book Token

**Request**

```json
POST /api/tokens/book
{
  "patientName": "Rahul",
  "patientType": "ONLINE",
  "slotId": 1
}
```

**Response**

```json
{
  "message": "Token booked successfully"
}
```

---

## Database Tables

* `doctor`
* `time_slot`
* `token`

---

## Future Enhancements

* JWT Authentication
* Role-based access (Admin / Doctor)
* MySQL integration
* Swagger API documentation
* React frontend
* Docker deployment
* Token analytics dashboard

---

## Author

**Pavan Gandikota**
MCA Student | Backend Developer
Java • Spring Boot • REST APIs

---

## If you like this project

Give it a star on GitHub and feel free to fork it!

---
