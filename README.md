# Interview Scheduling System (Spring Boot Microservice)

A Spring Boot–based microservice for managing **candidates, interviewers, interviews, and feedback**.  
This system provides APIs to schedule interviews, assign interviewers, submit feedback, and perform search with pagination and dynamic filtering.

---

## 🚀 Project Overview

This Interview Scheduling System is designed using **clean architecture**, **SOLID principles**, and **enterprise-grade coding standards**.  
It follows a microservice-friendly structure and uses modern Spring Boot 3.5 components.

This project was built as part of an Interview Assignment to demonstrate backend design, REST APIs, JPA entity modeling, pagination, and filtering.

---

## 🧩 Key Features

- 📌 Manage Candidates & Interviewers  
- 📅 Schedule Interviews  
- 📝 Submit Interview Feedback  
- 🔍 Dynamic Search APIs  
  - Filter by interviewer name  
  - Filter by candidate name  
  - Pagination support using Spring `Pageable`  
- 🧾 Error handling with custom exceptions  
- 🔄 Database schema managed using Liquibase (changelogs)  
- 🗃️ PostgreSQL as the primary database  

---

## 🏗️ System Design (From Requirements)

The system includes the following entities:

- **Candidate**
- **Interviewer**
- **Interview**
- **Feedback**

Relationships include:
- One Interview → Many Interviewers  
- One Interview → One Candidate  
- One Interview → One Feedback  

Technologies such as enums and bidirectional relations are used where appropriate.

---

## 🛠️ Tech Stack & Frameworks Used

| Layer | Technology |
|------|------------|
| Language | **Java 21** |
| Framework | **Spring Boot 3.5** |
| ORM | **Hibernate / JPA** |
| Schema Migration | **Liquibase** |
| Database (Actual Used)** | **PostgreSQL** |
| Testing | JUnit (optional) |
| Build Tool | Maven |
| Pagination & Filtering | Spring Data JPA `Pageable`, `Specification` |

> **Note:** Although the requirement document suggested H2, in this implementation **PostgreSQL is used as the primary database**.

---

## 🗄️ Database

### ✔️ Database used: **PostgreSQL**

**Reason:**  
Postgres is production-grade, supports UUID primary keys, JSON fields, transactions, and enterprise level performance.

### Liquibase

Liquibase is used for:  
- creating tables  
- handling relationships  
- maintaining schema history  

Changelog files are located under:  
`src/main/resources/db/changelog/`

---

## 📡 REST API Endpoints

### **1. Schedule an Interview**
POST /api/interviews


### **2. Submit Feedback**
POST /api/interviews/{interviewId}/feedback


### **3. Search Interviews (Pagination + Dynamic Filtering)**
GET /api/interviews/search?page=0&size=10&interviewerName=sandy



Filters supported:
- interviewerName  
- candidateName  
- date (optional)  

Pagination supported using Spring `Pageable`.

---

## 📦 Project Structure (High-Level)

src/main/java
└── com.example.interviewscheduling
├── controller
├── service
├── service/impl
├── entity
├── repository
├── dto
├── exception
└── config

Contributions
This project was fully implemented by Santhosh Kumar as part of an interview assignment.
