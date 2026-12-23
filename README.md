📚 Library Book Search Application
Problem Statement 2
Project Overview

The Library Book Search Application is a Java-based web application developed to manage and search library books. Registered users can securely log in, search for books using Book ID, Book Title, or Author Name, and view detailed information about the available books.

The application uses JDBC to connect with a MySQL database and HTTP Session Management to ensure that only authenticated users can access protected pages.

🚀 Technologies Used
Frontend: HTML, JSP
Backend: Java, Servlet
Database: MySQL
Database Connectivity: JDBC
Server: Apache Tomcat 9
Build Tool: Maven
IDE: Eclipse / IntelliJ IDEA
✨ Features
1. User Login
Login page developed using HTML.
Accepts username and password.
Validates user credentials against the MySQL User table using JDBC.
Displays an appropriate message for invalid credentials.
2. Session Management
Creates an HTTP session after successful login.
Stores the username in the session.
Restricts unauthorized users from accessing protected pages.
Prevents direct access to book search and book details pages without authentication.
Implements logout using session invalidation.
3. Book Search

Users can search for books using:

Book ID
Book Title
Author Name

Uses JDBC PreparedStatement to retrieve matching book records from the database.

4. Book Details

Displays the following information:

Book ID
Book Title
Author Name
Publisher
Category
Price
Available Copies
5. Logout
Provides a logout link or button.
Invalidates the existing HTTP session.
Redirects the user to the login page.
📂 Project Structure

Project Name: LibraryBookSearch

text
LibraryBookSearch
│
├── src/main/java
│   │
│   └── com/cdac
│       │
│       ├── DBConnection.java
│       │
│       ├── LoginServlet.java
│       │
│       ├── BookSearchServlet.java
│       │
│       └── LogoutServlet.java
│
├── src/main/webapp
│   │
│   ├── index.html
│   │
│   ├── search.jsp
│   │
│   ├── bookDetails.jsp
│   │
│   └── WEB-INF
│       │
│       └── web.xml
│
└── pom.xml

🗄️ Database Configuration

Database Name: productdb

Table 1: User

Stores registered user login credentials.

Column Name	Data Type
user_id	INT
username	VARCHAR(50)
password	VARCHAR(50)
Table 2: Book

Stores library book information.

Column Name	Data Type
book_id	INT
book_title	VARCHAR(100)
author_name	VARCHAR(100)
publisher	VARCHAR(100)
category	VARCHAR(50)
price	DOUBLE
available_copies	INT
⚙️ Database Connection

The application uses JDBC to establish a connection with the MySQL database.

java
Class.forName("com.mysql.cj.jdbc.Driver");

con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/productdb",
    "root",
    "root"
);


Note: Update the database username, password, and database name according to your local MySQL configuration.

📦 Maven Dependencies

The project uses Maven for dependency management.

Important dependencies included in pom.xml:

javax.servlet-api – Servlet API
javax.servlet.jsp-api – JSP API
mysql-connector-j – MySQL JDBC Driver
maven-compiler-plugin – Java compilation
maven-war-plugin – WAR packaging

Java Version: 17

Packaging: WAR

🛠️ Installation and Execution
Clone the repository:
bash
git clone <your-repository-url>

Open the project in Eclipse or IntelliJ IDEA.
Configure the MySQL database and create the required User and Book tables.
Update the JDBC connection details in DBConnection.java.
Build the project using Maven:
bash
mvn clean package

Deploy the generated WAR file to Apache Tomcat 9.
Start the Tomcat server.
Open the application in your browser:
text
http://localhost:8080/LabExam_Part1/

🔐 Session Configuration

The application configures a session timeout of 5 minutes in web.xml.

xml
<session-config>
    <session-timeout>5</session-timeout>
</session-config>


Users must log in again after their session expires.

🎯 Learning Objectives

This project demonstrates practical implementation of:

Java Servlets and JSP.
JDBC database connectivity.
MySQL database operations.
HTML form handling.
HTTP session management.
User authentication and authorization.
PreparedStatement for database queries.
Maven-based Java web application development.
Deployment using Apache Tomcat.

Developed as part of a Java Web Application Development Lab Exercise.
