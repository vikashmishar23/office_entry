# Office Entry Management System

## 📌 Project Overview

**Office Entry Management System** is a Spring Boot application designed to manage employee and visitor entry records efficiently.
The system captures and stores essential data such as employee attendance, visitor details, and check-in/check-out times. 
It is developed with real-world use cases in mind, such as tracking employee presence and logging visitor entries in the office premises with time and photo records.

This application was created to automate and streamline the manual process of daily attendance marking and visitor record keeping. 
It helps organizations maintain accurate logs for auditing, monitoring, and security purposes.

---

## 🧠 Why We Built It

In many offices, tracking attendance and visitor information is still done manually or via standalone systems that lack integration and automation. This project was developed to:

- **Digitally record employee check-in/check-out details**
- **Maintain a history of visitor entries and exits**
- **Use employee photos as identity confirmation**
- **Store data centrally in a database for later reporting**
- **Provide a backend API that can be integrated with frontend or mobile applications**



## 🛠️ Functionality / Features

### 👨‍💼 Employee

- Register employee with:
  - Employee ID
  - Name
  - Phone number
  - Photo path
- Employees can check-in and check-out through API calls
- Attendance gets recorded with timestamps

### 👥 Visitor

- Register visitors with:
  - Name
  - Phone number
  - Purpose of visit
  - Address
  - Photo path
- Track visitor:
  - Check-in time
  - Check-out time

### ⏱️ Attendance

- Log employee attendance with check-in and check-out times
- Attendance can be queried based on employee ID or attendance ID

---

## 📦 Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Java 21 |
| Framework | Spring Boot |
| ORM | Hibernate / JPA |
| Database | MySQL |
| IDE | Spring Tool Suite (STS) |
| Build Tool | Maven |
| API Testing | Postman |

---

## 📁 API Endpoints (Summary)

### Employee

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/employee/register` | POST | Register a new employee |
| `/api/employee/{employeeId}` | GET | Get employee details |

### Attendance

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/attendance/checkin` | POST | Mark attendance check-in |
| `/api/attendance/checkout` | POST | Mark attendance check-out |

### Visitor

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/visitor/register` | POST | Register a new visitor |
| `/api/visitor/checkout` | POST | Visitor check-out |


## 🗃️ Database Schema

The application uses a MySQL database named **organizationentry** and contains three major tables:



## 🚀 How to Run Locally

1. Clone the repository:
   ```bash
   git clone https://github.com/vikashmishar23/office_entry.git
