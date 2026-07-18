# 📚 LibraryHub – Secure Library Management REST API

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![JWT](https://img.shields.io/badge/JWT-Secured-red)

LibraryHub is a secure RESTful Library Management System built using **Spring Boot**. It provides a complete backend solution for managing books, users, and borrowing operations while following modern backend development practices such as **JWT Authentication**, **Refresh Tokens**, **Role-Based Access Control (RBAC)**, and **BCrypt Password Hashing**.

The project follows a layered architecture consisting of **Controllers**, **Services**, **Repositories**, **DTOs**, and **Entities**, promoting clean code, maintainability, and clear separation of concerns.

---

# 📑 Table of Contents

- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Architecture](#-project-architecture)
- [Installation & Setup](#️-installation--setup)
- [Authentication Flow](#-authentication-flow)
- [API Endpoints](#-api-endpoints)
- [Database Schema](#️-database-schema)
- [Postman Collection](#-postman-collection)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

# 🚀 Features

## 🔐 Authentication & Security

- User Registration
- User Login
- JWT Access Token Authentication
- JWT Refresh Token Support
- Secure Logout
- BCrypt Password Hashing
- Stateless Authentication
- Role-Based Access Control (RBAC)

---

## 👥 User Management

- View all registered users (Admin)
- Update user roles
- Delete users
- Role-based access restrictions

---

## 📚 Book Management

- Add new books
- Update book details
- Delete books
- View all books
- View book by ID
- Search books by title, author, or category

---

## 📖 Borrow & Return Management

- Borrow books
- Return books
- Prevent duplicate borrowing
- Prevent borrowing unavailable books
- Automatic inventory updates
- View personal borrowing history
- View complete borrowing history (Admin & Librarian)

---

## 🛡️ Code Quality

- Layered Architecture
- RESTful API Design
- DTO-based API Responses
- Global Exception Handling
- Custom Exception Classes
- Request Validation
- Environment Variable Configuration

---

# 🛠️ Technology Stack

| Category | Technology |
|----------|------------|
| Language | Java 21 |
| Framework | Spring Boot 3 |
| Security | Spring Security + JWT |
| Authentication | Access & Refresh Tokens |
| Database | MySQL |
| ORM | Spring Data JPA (Hibernate) |
| Build Tool | Maven |
| Password Hashing | BCrypt |
| API Testing | Postman |
| Version Control | Git & GitHub |

---

# 🏗️ Project Architecture

The application follows a layered architecture to maintain separation of concerns and improve maintainability.

```text
                Client
                   │
                   ▼
          Controller Layer
                   │
                   ▼
     JWT Authentication Filter
                   │
                   ▼
            Service Layer
                   │
                   ▼
          Repository Layer
                   │
                   ▼
             MySQL Database
```

## 📂 Project Structure

```text
src/main/java/com/archit/libraryhub
│
├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── repository
├── security
├── service
└── LibraryhubApplication.java
```

---

# ⚙️ Installation & Setup

## Prerequisites

- Java 21
- Maven
- MySQL 8+
- Git
- Postman (Recommended)

---

## Clone the Repository

```bash
  git clone https://github.com/archit05-dev/libraryhub.git
  cd libraryhub
```

---

## Database Setup

```sql
CREATE DATABASE libraryhub;
```

---

## Environment Variables

Configure the following environment variables before running the application.

| Variable | Description |
|----------|-------------|
| DB_URL | MySQL database URL |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | Secret key for JWT signing |
| JWT_ACCESS_EXPIRATION | Access token expiration (milliseconds) |
| JWT_REFRESH_EXPIRATION | Refresh token expiration (milliseconds) |

Example:

```properties
DB_URL=jdbc:mysql://localhost:3306/libraryhub
DB_USERNAME=your_username
DB_PASSWORD=your_password

JWT_SECRET=your-secret-key-at-least-32-characters
JWT_ACCESS_EXPIRATION=86400000
JWT_REFRESH_EXPIRATION=604800000
```

---

## Run the Application

Using Maven:

```bash
  mvn spring-boot:run
```

Or run the `LibraryhubApplication` class from your IDE.

Application URL:

```
http://localhost:8080
```

---

# 🔐 Authentication Flow

```text
Register
    │
    ▼
Login
    │
    ▼
Access Token + Refresh Token
    │
    ▼
Access Protected APIs
    │
    ▼
Access Token Expires
    │
    ▼
Use Refresh Token
    │
    ▼
Receive New Access Token
    │
    ▼
Logout
    │
    ▼
Refresh Token Removed
```

---

# 📚 API Endpoints

## Authentication

| Method | Endpoint | Access |
|---------|----------|--------|
| POST | `/users/register` | Public |
| POST | `/users/login` | Public |
| POST | `/users/refresh` | Public |
| POST | `/users/logout` | Public |

## User Management

| Method | Endpoint | Access |
|---------|----------|--------|
| GET | `/users` | ADMIN |
| PUT | `/users/{id}/role` | ADMIN |
| DELETE | `/users/{id}` | ADMIN |

## Book Management

| Method | Endpoint | Access |
|---------|----------|--------|
| GET | `/books` | Public |
| GET | `/books/{id}` | Public |
| GET | `/books/search` | Public |
| POST | `/books` | LIBRARIAN |
| PUT | `/books/{id}` | LIBRARIAN |
| DELETE | `/books/{id}` | LIBRARIAN |

## Borrow Management

| Method | Endpoint | Access |
|---------|----------|--------|
| POST | `/borrow` | MEMBER |
| POST | `/borrow/return` | MEMBER |
| GET | `/borrow/history` | MEMBER |
| GET | `/borrow/all` | ADMIN, LIBRARIAN |

---

# 🗄️ Database Schema

The project consists of four primary entities:

- User
- Book
- BorrowRecord
- RefreshToken

Relationship overview:

```text
User (1) ─────────────── (1) RefreshToken

User (1)
   │
   │
   ▼
BorrowRecord (*)
   │
   ▼
Book (1)
```

---

# 📮 Postman Collection

A complete Postman collection containing all API endpoints is included with this repository.

Import the collection into Postman and configure the JWT access token after logging in.

---

# 🚀 Future Improvements

- Pagination
- Sorting
- Advanced Search Filters
- Docker Support
- Unit & Integration Tests
- Email Notifications
- Book Reservation System
- Fine / Penalty Management

---

# 👨‍💻 Author

**Archit Singhal**

Second Year B.Tech Computer Science Student

Java Backend Developer | Spring Boot | Competitive Programmer

---

# 📄 License

This project was developed as part of a backend development challenge and is intended for educational and demonstration purposes.