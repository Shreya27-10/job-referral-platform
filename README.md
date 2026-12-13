# Job Referral Platform

A backend application built with Java and Spring Boot that connects job seekers with employees who can refer them to job opportunities. Users can browse job openings, request referrals, and track application status, while employees can post job listings and manage referral requests.

## Tech Stack

- **Java 21**: core programming language
- **Spring Boot**: backend application development
- **Spring Data JPA**: database operations and entity management
- **MySQL**: relational database
- **Spring Security**: authentication and authorization
- **JWT (JSON Web Token)**: secure user authentication
- **Maven**: dependency and build management

## Features

The application follows a seven-step referral workflow:

1. **User Registration:** create an account and choose a role: Job Seeker or Employee.
2. **Post a Job:** employees publish openings with company, job title, location, experience required and description.
3. **Browse Jobs:** job seekers explore available opportunities, with filters by company and title.
4. **Apply for a Referral:** job seekers submit referral requests with a resume link and message.
5. **Review Applications:** employees view requests received for their posted jobs.
6. **Accept or Reject Requests:** employees decide based on the candidate's profile.
7. **Track Application Status:** job seekers check whether their applications are pending, accepted or rejected.

## How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/Shreya27-10/job-referral-platform.git
cd job-referral-platform
```

### 2. Create the database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE job_referral_db;
```

### 3. Configure environment variables

Set these before starting the application:

- `DB_PASSWORD`: password for your MySQL database
- `JWT_SECRET`: a secret key of at least 32 characters, used to sign JWT tokens

Also make sure `application.properties` has the correct MySQL username and connection details.

### 4. Run the application

```bash
./mvnw spring-boot:run
```

The app starts at `http://localhost:8080`.

## API Endpoints

Base URL: `http://localhost:8080`

Protected endpoints need this header, using the token returned by login:

```
Authorization: Bearer <your-token>
```

| Method | Endpoint | Who can use it | Token needed | Description |
|---|---|---|---|---|
| POST | `/api/users/register` | Anyone | No | Create an account (SEEKER or EMPLOYEE) |
| POST | `/api/users/login` | Anyone | No | Log in and receive a JWT token |
| GET | `/api/jobs` | Anyone | No | List all jobs. Optional filters: `?company=` and `?title=` |
| POST | `/api/jobs` | EMPLOYEE | Yes | Post a new job |
| PUT | `/api/jobs/{id}` | EMPLOYEE (job owner) | Yes | Edit your own job |
| DELETE | `/api/jobs/{id}` | EMPLOYEE (job owner) | Yes | Delete your own job |
| POST | `/api/applications?jobId={id}` | SEEKER | Yes | Apply for a job with a resume link and message |
| GET | `/api/applications/job/{jobId}` | EMPLOYEE (job owner) | Yes | View applications for your job |
| PUT | `/api/applications/{applicationId}/status?status=ACCEPTED` | EMPLOYEE (job owner) | Yes | Accept or reject an application (`ACCEPTED` or `REJECTED`) |
| GET | `/api/applications/my` | SEEKER | Yes | View your own applications and their status |

### Common responses

| Status | Meaning |
|---|---|
| 200 | Success |
| 400 | Invalid input (for example, missing field) |
| 401 | Wrong email or password |
| 403 | No valid token, or not allowed for your role |
| 404 | User, job or application not found |
| 409 | Email already registered, or already applied to this job |


## Security

- **Password hashing:** passwords are hashed with BCrypt before being stored.
- **JWT authentication:** users receive a token after login, used to authenticate later requests.
- **Role-based authorization:** access depends on the user's role (SEEKER or EMPLOYEE).
- **Secrets stay out of Git:** `application.properties` contains only placeholders, and the real values come from environment variables.

## Future Enhancements

- React frontend
- Resume file upload
- Email notifications