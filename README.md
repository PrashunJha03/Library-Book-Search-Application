# Library-Book-Search-Application

Problem Statement 2 – Library Book Search Application
Scenario:
Develop a web application for a library where registered users can log in, search for books and view book details.
Requirements
1. Login Page
• Create a login page using HTML.
• Accept username and password.
• Validate login credentials against the User table using JDBC.
2. Session Management
• Create an HTTP session after successful login.
• Store the username in the session.
• Allow only authenticated users to access the book search and book details pages.
• Prevent direct access to protected pages without a valid session.
• Implement logout using session invalidation.
3. Book Search
Provide a search page where users can search for books using:
• Book ID
• Book Title
• Author Name
Use JDBC PreparedStatement to retrieve matching records from the database.
4. Display Book Details
Display the following information:
• Book ID
• Book Title
• Author Name
• Publisher
• Category
• Price
• Available Copies
5. Logout
• Provide a logout link or button.
• Invalidate the existing session.
• Redirect the user to the login page.
Database Tables
Table 1: User
Column
Data Type
user_id
INT
username
VARCHAR(50)
password
VARCHAR(50)
Table 2: Book
Column
Data Type
book_id
INT
book_title
VARCHAR(100)
author_name
VARCHAR(100)
publisher
VARCHAR(100)
category
VARCHAR(50)
price
DOUBLE
available_copies
INT
Project Tree Structure – Library Book Search Application
Project Name: LibraryBookSearch
Technology: HTML, JSP, Servlet, JDBC, MySQL, Session Management
LibraryBookSearch
│
├── src/main/java
│     │
│     └── com/cdac
│     │
│     ├── DBConnection.java
│     │
│     ├── LoginServlet.java
│     │
│     ├── BookSearchServlet.java
│     │
│     └── LogoutServlet.java
│
├── src/main/webapp
│     │
│     ├── index.html
│     │
│     ├── search.jsp
│     │
│     ├── bookDetails.jsp
│     │
│     └── WEB-INF
│     │
│     └── web.xml
│
└── pom.xml


2. pom.xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
https://maven.apache.org/xsd/maven-4.0.0.xsd">
<modelVersion>4.0.0</modelVersion>
<groupId>com.cdac</groupId>
<artifactId>LabExam_Part1</artifactId>
<version>1.0</version>
<packaging>war</packaging>
<properties>
<maven.compiler.source>17</maven.compiler.source>
<maven.compiler.target>17</maven.compiler.target>
<project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
<dependencies>
<!-- Servlet API -->
<dependency>
<groupId>javax.servlet</groupId>
<artifactId>javax.servlet-api</artifactId>
<version>4.0.1</version>
<scope>provided</scope>
</dependency>
<!-- JSP API -->
<dependency>
<groupId>javax.servlet.jsp</groupId>
<artifactId>javax.servlet.jsp-api</artifactId>
<version>2.3.3</version>
<scope>provided</scope>
</dependency>
<!-- MySQL JDBC Driver -->
<dependency>
<groupId>com.mysql</groupId>
<artifactId>mysql-connector-j</artifactId>
<version>8.4.0</version>
</dependency>
</dependencies>
<build>
<finalName>LabExam_Part1</finalName>
<plugins>
<plugin>
<groupId>org.apache.maven.plugins</groupId>
<artifactId>maven-compiler-plugin</artifactId>
<version>3.13.0</version>
</plugin>
<plugin>
<groupId>org.apache.maven.plugins</groupId>
<artifactId>maven-war-plugin</artifactId>
<version>3.4.0</version>
</plugin>
</plugins>
</build>
</project>


3. web.xml
Location:
src/main/webapp/WEB-INF/web.xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="http://xmlns.jcp.org/xml/ns/javaee"
xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/javaee
http://xmlns.jcp.org/xml/ns/javaee/web-app_4_0.xsd"
version="4.0">
<display-name>LabExam_Part1</display-name>
<!-- Welcome Page -->
<welcome-file-list>
<welcome-file>index.html</welcome-file>
</welcome-file-list>
<!-- Login Servlet -->
<servlet>
<servlet-name>LoginServlet</servlet-name>
<servlet-class>com.cdac.LoginServlet</servlet-class>
</servlet>
<servlet-mapping>
<servlet-name>LoginServlet</servlet-name>
<url-pattern>/login</url-pattern>
</servlet-mapping>
<!-- Search Servlet -->
<servlet>
<servlet-name>SearchServlet</servlet-name>
<servlet-class>com.cdac.SearchServlet</servlet-class>
</servlet>
<servlet-mapping>
<servlet-name>SearchServlet</servlet-name>
<url-pattern>/search</url-pattern>
</servlet-mapping>
<!-- Logout Servlet -->
<servlet>
<servlet-name>LogoutServlet</servlet-name>
<servlet-class>com.cdac.LogoutServlet</servlet-class>
</servlet>
<servlet-mapping>
<servlet-name>LogoutServlet</servlet-name>
<url-pattern>/logout</url-pattern>
</servlet-mapping>
<!-- Session Timeout: 5 Minutes -->
<session-config>
<session-timeout>5</session-timeout>
</session-config>
</web-app>
JDBC connection
Class.forName("com.mysql.cj.jdbc.Driver");
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/productdb", "root","root");
