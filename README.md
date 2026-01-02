# 🚀 Spring Boot PostgreSQL Docker API

A REST API built with Spring Boot that manages Software Engineer data.  
This project demonstrates CRUD operations and uses PostgreSQL running in Docker.

---

## 📋 Features

- Create, read, and delete software engineers
- RESTful API using Spring Boot
- PostgreSQL database running in Docker
- Clean separation using Controller, Service, and Repository layers
- Simple and easy local setup

---

## 🚀 Getting Started

### 📌 Prerequisites

- Java 17 or higher
- Maven
- Docker
- Docker Compose

---

### 📦 Installation

Clone the repository:

git clone https://github.com/your-username/spring-boot-postgres-docker-api.git  
cd spring-boot-postgres-docker-api

Start PostgreSQL using Docker:

docker compose up -d

Run the Spring Boot application:

mvn clean install  
mvn spring-boot:run

The API will be available at:

http://localhost:8080

---

## 🛠️ API Endpoints

- GET /api/v1/engineers — Get all engineers
- POST /api/v1/engineers — Create a new engineer
- DELETE /api/v1/engineers/{id} — Delete engineer by ID

Example POST request body:

{
"name": "Yusuf Kaya",
"email": "yusuf.kaya@example.com",
"stack": "Java, Spring Boot"
}

---

## 🐘 Database Setup

PostgreSQL runs inside a Docker container defined in docker-compose.yml.

Spring Boot connects to the database using application.properties.

No local PostgreSQL installation is required.

---

## 🧪 Testing

Run tests using Maven:

mvn test

---

## 📄 License

This project is licensed under the MIT License.

---

## 👏 Acknowledgments

Built with ❤️ using Java and Spring Boot  
Uses Docker for containerized database setup  
Created as a learning and portfolio project
