# HPE_RestService

A simple **Spring Boot RESTful Web Service** project built as part of the Hewlett Packard Enterprise job simulation. The project demonstrates how to create a REST API, upload data via POST requests, and validate functionality with unit tests.

---

## 📌 Project Overview

This project showcases:

1. Building a **basic RESTful web service** using Spring Boot.
2. Implementing **HTTP GET** and **HTTP POST** endpoints.
3. Handling **JSON data upload** and maintaining employee records.
4. Writing **unit tests** using JUnit and Mockito to ensure code quality.

---

## 🗂️ Project Structure

```
EmployeeRestService/
│
├── src/main/java/com/example/demo/...
│   ├── RestServiceApplication.java      # Main Spring Boot application
│   ├── controller/EmployeeController.java # REST controller for endpoints
│   ├── model/Employee.java              # Employee entity
│   ├── model/Employees.java             # Wrapper for employee list
│   └── service/EmployeeManager.java     # Business logic / service layer
│
└── src/test/java/com/example/demo/
    ├── controller/EmployeeControllerTest.java # Unit tests for controller
    └── service/EmployeeManagerTest.java      # Unit tests for service
```

---

## 🚀 Getting Started

### Prerequisites

* Java 25 
* Maven 3.6+
* IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Run Application

```bash
mvn spring-boot:run
```

The application will start on: **[http://localhost:8080](http://localhost:8080)**

---

## 📡 API Endpoints

### 1️⃣ Get All Employees

* **Endpoint:** `GET /employees`
* **Description:** Fetch all employees.
* **Response Example:**

```json
[
  {
    "employeeId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "title": "Manager"
  },
  {
    "employeeId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "title": "Developer"
  },
  {
    "employeeId": 3,
    "firstName": "Alice",
    "lastName": "Brown",
    "email": "alice.brown@example.com",
    "title": "Tester"
  }
]

```

### 2️⃣ Add New Employee

* **Endpoint:** `POST /employees`
* **Description:** Add a new employee by uploading JSON data.
* **Request Example:**

```json
{
    "employeeId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "title": "Manager"
  }
```

* **Response:**

```json
{
  "message": "Employee added successfully"
}
```

---

## 🧪 Testing

### Run Unit Tests

```bash
mvn test
```

* `EmployeeControllerTest.java` → Tests API endpoints.
* `EmployeeManagerTest.java` → Tests service layer business logic.

---

## 📖 Tasks Completed

* **Task 1:** Set up a basic RESTful service in Spring Boot.
* **Task 2:** Implemented GET endpoint to fetch employee data.
* **Task 3:** Added POST endpoint to upload employee data in JSON format.
* **Task 4:** Developed and executed unit tests using JUnit/Mockito.

---

## 📌 Notes

* This project is structured for learning and demonstration purposes.
* Can be extended with database integration (e.g., Spring Data JPA, MySQL).

---

## 👨‍💻 Author

Praveen Kumar A
