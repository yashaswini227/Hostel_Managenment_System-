# YASHASWINI Hostel Management System
Spring Boot full-stack mini project (Java 17, Spring Boot, MySQL, Spring Data JPA, HTML5, CSS3, Bootstrap 5, JavaScript).

## Features mapped to the assignment and rubric
- Four-layer design: REST controller/presentation, service interface + implementation/business logic, Spring Data JPA repository/persistence, MySQL/database.
- HostelStudents entity/table with StudentID, StudentName, RoomNumber, AdmissionDate, FeesPaid, PendingFees. `TotalFees` is also stored because the assignment requires `PendingFees = TotalFees - FeesPaid` and the assessment rubric explicitly checks fee calculations.
- CRUD: add (201), list (200), get by ID (200), update (200), delete (204).
- Reports: pending-fees, room number, admission date range.
- Required repository methods: `findByPendingFeesGreaterThan`, `findByRoomNumber`, `findByAdmissionDateBetween`.
- Validation: required student name, room format, admission date not in future, non-negative fee fields, paid fees cannot exceed total fees; pending fees calculated on server.
- Bootstrap responsive UI, live fetch() CRUD, URLSearchParams report filters, status badges, alerts, and structured JSON validation errors.

## Requirements
- JDK 17+
- Maven 3.9+
- MySQL 8+ (running locally)

## Setup and run (Windows)
1. Install JDK 17 and Maven; install/start MySQL.
2. In MySQL Workbench, run:
   ```sql
   CREATE DATABASE hostel_management;
   ```
3. If your MySQL username/password differ from `root` / `root`, set environment variables in the terminal:
   ```bat
   set DB_USERNAME=your_mysql_user
   set DB_PASSWORD=your_mysql_password
   ```
   The default connection is `jdbc:mysql://localhost:3306/hostel_management`. `createDatabaseIfNotExist=true` is also enabled.
4. Open this project folder in IntelliJ IDEA or VS Code, or use terminal:
   ```bat
   mvn spring-boot:run
   ```
5. Open `http://localhost:8081`.

> The first Maven run downloads dependencies and needs an internet connection. Hibernate creates/updates the table automatically (`ddl-auto=update`).

## REST API
Base path: `/api/v1/hostel-students`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/hostel-students` | Create student (201) |
| GET | `/api/v1/hostel-students` | List students (200) |
| GET | `/api/v1/hostel-students/{id}` | Get student (200) |
| PUT | `/api/v1/hostel-students/{id}` | Update student (200) |
| DELETE | `/api/v1/hostel-students/{id}` | Delete student (204) |
| GET | `/api/v1/hostel-students/reports/pending-fees` | Pending-fee report |
| GET | `/api/v1/hostel-students/reports/room?roomNo=A-101` | Room report |
| GET | `/api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31` | Date-range report |

## Example POST/PUT JSON
```json
{
  "studentName": "Ananya Rao",
  "roomNumber": "A-101",
  "admissionDate": "2026-06-10",
  "totalFees": 60000.00,
  "feesPaid": 40000.00
}
```
Response includes `studentId` and calculated `pendingFees` (`20000.00`). Do not send `studentId` or `pendingFees` for create/update.

## Rubric evidence checklist
- Demo front-end: show add, list, edit, delete; use room/date/pending report filters; show status badge and alert; browser DevTools Network confirms fetch() and live responses.
- Demo back-end: show controller/service/repository/entity packages; test all CRUD and report endpoints in browser/Postman; verify HTTP status codes and MySQL `HostelStudents` rows.
- Validation: try blank name, invalid room, future admission date, negative fee, and fees paid > total; demonstrate clear UI/JSON errors.
- GitHub: upload source only (exclude `target/`, `.idea/`, passwords); include README; use meaningful commits; add your own screenshots of the running UI, API responses, and database records to `screenshots/` before final submission. Do not commit real credentials.

## GitHub upload
Create a repository named `YASHASWINI-Hostel-Management-System`, then upload the project folder contents or run:
```bash
git init
git add .
git commit -m "Initial hostel management system"
git branch -M main
git remote add origin YOUR_REPOSITORY_URL
git push -u origin main
```
