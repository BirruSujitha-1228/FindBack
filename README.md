# FindBack – Intelligent Lost and Found Management System

## About the Project

FindBack is a web-based Lost and Found Management System that helps users report lost items and find items reported by others.

The main goal of this project is to make the process of reporting, searching, and claiming lost items simple and organized.

## Technologies Used

**Backend:**
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication

**Frontend:**
- React.js
- JavaScript
- Axios
- HTML
- CSS

**Database:**
- MySQL

**Tools:**
- Eclipse IDE
- Postman
- Maven
- Git & GitHub

## Key Features

- User Registration and Login
- JWT-based Authentication
- Secure API access using Spring Security
- Report Lost Items
- Report Found Items
- View All Reported Items
- Search Items by Name
- Filter Items by Status
- Claim Management
- Approve or Reject Claims
- Item Matching Endpoint

## Project Architecture

The backend follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and responses.
- **Service Layer:** Contains business logic.
- **Repository Layer:** Communicates with the database.
- **Entity Layer:** Defines database entities.

## Authentication

FindBack uses Spring Security and JWT for authentication.

- Users can register and log in.
- Passwords are secured using BCrypt.
- JWT tokens are used to authenticate API requests.
- Protected endpoints require a valid token.

## Database

MySQL is used to store user details, item information, and claim records.

## Future Enhancements

- AI-based item matching.
- Image upload for lost and found items.
- Improved search functionality.

