# Library Management System

A web-based Library Management System developed as an academic project.

The application provides a digital platform for students to browse books, manage their borrowing activities, and for librarians to manage the book collection and borrowing requests.

## Features

### Student
- User registration and login
- Browse available books
- Search and explore book categories
- Save books to a personal collection
- Submit book borrowing requests
- View borrowed books

### Librarian
- Librarian login
- Add, edit and delete books
- Manage book inventory
- View borrowing requests
- Approve or reject borrowing requests
- Manage issued books

## Technologies Used

- **Backend:** Java
- **Frontend:** JSP, HTML, CSS, JavaScript
- **Database:** SQLite
- **Database Connectivity:** JDBC
- **Server:** Apache Tomcat 11

## Project Structure

```text
LMS/
├── assets/
├── librarian/
├── student/
├── src/
│   ├── dao/
│   ├── filters/
│   ├── models/
│   ├── servlets/
│   └── utils/
├── WEB-INF/
├── login.jsp
├── register.jsp
└── README.md
```

## Installation and Setup

1. Install Java JDK 17 or later.
2. Install Apache Tomcat 11.
3. Clone this repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/Library-Management-System.git
   ```

4. Configure the SQLite database connection.
5. Place the project inside Tomcat's `webapps` directory.
6. Ensure the SQLite JDBC driver is available in `WEB-INF/lib`.
7. Start the Tomcat server.
8. Open the application in your browser:

   ```text
   http://localhost:8080/LMS/
   ```

## Database

The application uses SQLite to store:

- User information
- Book records
- Book categories
- Borrowing records
- Saved books

## Project Information

**Project Type:** Academic / College Project

**Status:** Developed as part of academic coursework.