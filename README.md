# 🎓 Online Course Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&duration=3000&pause=900&color=6366F1&center=true&vCenter=true&width=750&lines=ONLINE+COURSE+MANAGEMENT;Build.+Organize.+Manage+Courses.;A+Java+Spring+Boot+REST+API" alt="Animated Online Course Management heading" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Spring%20Boot-orange?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/API-REST-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Operations-CRUD-6366F1?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Development-yellow?style=for-the-badge" />
</p>

## 📌 Project Overview

**Online Course Management REST API** is a backend application developed using Java and Spring Boot to manage course records through RESTful endpoints.

The application provides operations to create, retrieve, update, and delete courses. It follows a controller-service structure to handle incoming HTTP requests and delegate business operations to the service layer.

## ✨ Implemented Features

- ➕ Create a new course.
- 📚 Retrieve all available course records.
- 🔍 Retrieve a course using its ID.
- ✏️ Update an existing course using its ID.
- 🗑️ Delete a course using its ID.
- 🔗 RESTful API endpoints using Spring Web.
- 🧩 Controller and service layer separation.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Maven | Project build and dependency management |

## 🏗️ Application Structure

```mermaid
flowchart TD
    A["API Client / Postman"] -->|HTTP Request| B["CourseController"]
    B -->|Delegates operations| C["CourseService"]
    C -->|Returns course data| B
    B -->|HTTP Response| A

    style A fill:#E0E7FF,stroke:#6366F1,color:#1E1B4B
    style B fill:#C7D2FE,stroke:#4F46E5,color:#1E1B4B
    style C fill:#DDD6FE,stroke:#7C3AED,color:#2E1065
```

## 🌐 API Documentation

**Base URL**

```text
http://localhost:8431/courses
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/courses` | Add a new course |
| GET | `/courses` | Retrieve all courses |
| GET | `/courses/getCourseById/{id}` | Retrieve a course by ID |
| PUT | `/courses/updateCourseById/{id}` | Update a course by ID |
| DELETE | `/courses/deleteCourseById/{id}` | Delete a course by ID |

### 📩 Sample API Requests

**1. Create Course**

```http
POST /courses
Content-Type: application/json
```

Provide a JSON request body matching the fields defined in `CourseEntity`.

**2. Get All Courses**

```http
GET /courses
```

**3. Get Course by ID**

```http
GET /courses/getCourseById/1
```

**4. Update Course**

```http
PUT /courses/updateCourseById/1
Content-Type: application/json
```

Provide the updated course details in the request body.

**5. Delete Course**

```http
DELETE /courses/deleteCourseById/1
```

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit
- Maven
- IntelliJ IDEA or another Java IDE
- Postman for API testing

### Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/online-course-management.git
```

### Navigate to the Project

```bash
cd online-course-management
```

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The API is configured in the controller comments for:

```text
http://localhost:8431
```

Make sure your local application configuration and required dependencies are set up before running the project.

## 🧪 API Testing

You can test the available endpoints using **Postman**.

Test the following operations:

- Create a course.
- Retrieve all courses.
- Retrieve a course by ID.
- Update course details.
- Delete a course by ID.

## 🚀 Future Enhancements

- Course enrollment management.
- Student and instructor management.
- Course category and search functionality.
- Input validation and centralized exception handling.
- Authentication and role-based authorization.
- API documentation using Swagger / OpenAPI.

*These are planned enhancements, not claims about currently implemented functionality.*

## 👨‍💻 Developer

**Seshadri Naidu**  
Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <b>Building backend applications, one REST API at a time. 🚀</b>
</p>
