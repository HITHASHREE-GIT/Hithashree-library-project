# Hithashree-library-project
1. Introduction

The Library Management System (LMS) is a simple menu-driven command line application developed using Core Java, MySQL, and JDBC. It is designed to manage basic library operations such as adding books, registering students, issuing books, returning books, and viewing records through a console interface. The system demonstrates database connectivity and CRUD operations using JDBC.




2. Objectives

* To understand JDBC connectivity with MySQL
* To implement CRUD operations using Core Java
* To design a menu-driven CLI application
* To manage relational database tables
* To apply DAO architecture
* To gain practical experience in database-driven applications





3. Technologies Used

Programming Language: Core Java

Database: MySQL

Connectivity: JDBC

IDE: Eclipse / IntelliJ IDEA / VS Code

Platform: Windows / Linux





4. System Architecture

The system follows a layered architecture:

Java CLI Application → DAO Layer → JDBC → MySQL Database




5. Functional Requirements

Book Management

Add new books

View all books


Student Management

Register students

View students


Transaction Management

Issue books

Return books


System

Menu-driven interface

Database storage

Secure data handling





6. Non-Functional Requirements

* User-friendly interface
* Fast response time
* Data consistency
* Reliability
* Scalability
* Maintainability





7. Database Design

Database Name: library_db

Table: books

Field	Type	Description

book_id	INT (PK)	Book ID
title	VARCHAR(100)	Book Title
author	VARCHAR(100)	Author Name
available	BOOLEAN	Availability Status


Table: students

Field	Type	Description

student_id	INT (PK)	Student ID
name	VARCHAR(100)	Student Name
course	VARCHAR(50)	Course Name


Table: transactions

Field	Type	Description

tx_id	INT (PK)	Transaction ID
book_id	INT (FK)	Book ID
student_id	INT (FK)	Student ID
issue_date	DATE	Issue Date
return_date	DATE	Return Date
status	VARCHAR(20)	Status





8. Project Structure

LibraryCLIProject/

src/

db/DBConnection.java

model/Book.java

model/Student.java

dao/BookDAO.java

dao/StudentDAO.java

dao/TransactionDAO.java

ui/MainApp.java


lib/mysql-connector-j.jar





9. Module Description

DBConnection Module

Handles database connectivity using JDBC and manages connection establishment.

BookDAO Module

Manages all book-related database operations.

StudentDAO Module

Handles student registration and retrieval.

TransactionDAO Module

Handles issue and return transactions of books.

UI Module

Manages user interaction and menu-driven operations.




10. Working Flow

* User runs the application
* Menu is displayed
* User selects operation
* Input is processed
* DAO layer handles logic
* JDBC connects to MySQL
* Database performs operations
* Output is displayed to user






11. Sample Use Case

Librarian selects Add Book

Enters book title and author

Book is stored in database

Confirmation message is shown





12. Advantages

* Simple and easy to use
* Beginner friendly
* Real-time database storage
* Modular design
* Scalable architecture
* Structured coding





13. Limitations

* Console-based only
* No authentication system
* No role-based access
* No fine management
* No GUI





14. Future Enhancements

* JavaFX GUI
* Web-based LMS
* Login authentication
* Role-based access
* Fine calculation system
* Barcode/QR integration
* REST API
* Mobile application
* Cloud database





15. Conclusion

The Library Management System (LMS) successfully demonstrates how Core Java can be integrated with MySQL using JDBC to build a real-world database-driven application. The project provides hands-on experience in CRUD operations, database connectivity, and menu-driven system design, making it suitable for academic projects and beginners in Java development.




16. References

* Java Documentation
* MySQL Documentation
* JDBC API Documentation
