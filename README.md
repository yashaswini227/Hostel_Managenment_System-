# 🏨 YASHASWINI Hostel Management System

## 📌 Project Overview

The **YASHASWINI Hostel Management System** is a full-stack web application developed using Java Spring Boot and MySQL. It helps manage hostel student records, room details, admission dates and fee payments.

The application provides an easy-to-use dashboard to add, view, update and delete student records. It also helps track pending fees and generate reports based on room numbers and admission dates.

## 🖥️ Project Screenshot

![YASHASWINI Hostel Management System Dashboard](screenshots/hostel-dashboard.png)

## ✨ Features

- **Add Student:** Add new hostel student details.
- **View Students:** Display all registered student records.
- **Update Student:** Edit existing student information.
- **Delete Student:** Remove student records.
- **Room Report:** Search students based on room number.
- **Admission Date Report:** Filter students between selected admission dates.
- **Pending Fees Report:** Display students who have unpaid fees.
- **Fee Calculation:** Automatically calculate pending fees.
- **Payment Status:** Display Paid or Pending status.
- **Dashboard Summary:** Display total students, students with pending fees and total pending fees.
- **Input Validation:** Prevent invalid student details and incorrect fee values.
- **Responsive Design:** User-friendly interface using Bootstrap.

## 🛠️ Technologies Used

### Frontend
- HTML5 – Webpage structure.
- CSS3 – Styling and page design.
- Bootstrap 5 – Responsive user interface.
- JavaScript – Frontend functionality.
- Fetch API – Communication with backend REST APIs.

### Backend
- Java 17 – Main programming language.
- Spring Boot 3.4.2 – Backend application development.
- Spring Data JPA – Database operations.
- Hibernate – Object Relational Mapping (ORM).
- REST API – Communication between frontend and backend.
- Maven – Dependency management and project build.

### Database
- MySQL 8 – Stores hostel student information.

## 🏗️ Project Architecture

The project follows a four-layer architecture:

1. **Controller Layer:** Handles incoming HTTP requests and sends responses.
2. **Service Layer:** Contains business logic and fee calculations.
3. **Repository Layer:** Performs database operations using Spring Data JPA.
4. **Database Layer:** MySQL stores student records.

### Application Flow

Frontend → Controller → Service → Repository → MySQL Database

## 📋 Student Details

The system maintains the following student information:

- Student ID
- Student Name
- Room Number
- Admission Date
- Total Fees
- Fees Paid
- Pending Fees
- Payment Status

### Fee Calculation

Pending Fees = Total Fees - Fees Paid

Example:

- Total Fees: ₹60,000
- Fees Paid: ₹40,000
- Pending Fees: ₹20,000

## 🔗 REST API Endpoints

Base URL: `/api/v1/hostel-students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/hostel-students` | Add student |
| GET | `/api/v1/hostel-students` | View all students |
| GET | `/api/v1/hostel-students/{id}` | Get student by ID |
| PUT | `/api/v1/hostel-students/{id}` | Update student |
| DELETE | `/api/v1/hostel-students/{id}` | Delete student |
| GET | `/api/v1/hostel-students/reports/pending-fees` | Pending fees report |
| GET | `/api/v1/hostel-students/reports/room?roomNo=A-101` | Room report |
| GET | `/api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31` | Admission date report |

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK 17 or above
- Maven 3.9 or above
- MySQL 8 or above
- IntelliJ IDEA, Eclipse or VS Code

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Create MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE hostel_management;
```

### Step 3: Configure Database

Configure your MySQL username and password in the application properties or set the environment variables:

```bash
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

### Step 4: Run the Application

Open the project terminal and execute:

```bash
mvn spring-boot:run
```

### Step 5: Open the Application

Open your browser and visit:

http://localhost
