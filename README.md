# 🥗 Cooksy Backend — MVP

## 📘 Overview
This is the **backend** part of the Cooksy project, providing REST APIs for user authentication and recipe management.  
The backend is built with **Spring Boot 3**, **Spring Security**, and **PostgreSQL**, and it serves the Angular frontend.

## ⚙️ Technologies Used
- Spring Boot 3  
- Spring Security (JWT-based authentication)  
- JPA / Hibernate  
- PostgreSQL  
- Lombok  
- Maven

## 🚀 Features (MVP)
✅ User registration with first name, last name,,username, email, and password  
✅ User login (JWT token generation)  
✅ Automatic login after registration  
✅ JWT authentication for protected routes  
✅ Add new recipes  
✅ View recipe list  
✅ Generate daily menu
✅ Backend is fully connected to the frontend  

## 💡 Setup & Run Instructions

### 1️⃣ Configure Database

Edit `application.properties` with your PostgreSQL credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nutrition
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

jwt.secret=your_secret_key
jwt.expiration=86400000
```
### 2️⃣ Build and Run Backend
cd backend
mvn spring-boot:run

Backend will run by default at http://localhost:8080.
---

## 🔒 Authentication Flow

Users register with firstname, lastname, username,email, and password.
Passwords are securely encoded.
Upon registration, the backend can automatically log in the user and return a JWT token.
All protected requests require the token in the Authorization: Bearer <token> header.

## 🧠 Future Enhancements
- Update and delete recipes
- Role-based user management (User/Admin)
- AI-based recipe recommendations
- User-specific weekly meal plans
- Recipe image uploads
- Advanced admin panel

## 👩‍💻 Author
Melek Tiftik<br>
Software Developer | Java & Angular<br>
📧 melekozyavuz@gmail.com

## 📝 License

This backend is for personal learning and portfolio purposes.<br>
All rights reserved © 2025.
