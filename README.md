 <div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=210&section=header&text=Hospital%20Management%20System&fontSize=34&fontColor=ffffff&fontAlignY=38&desc=Java%20%7C%20JSP%20%7C%20Servlets%20%7C%20JDBC%20%7C%20Oracle&descAlignY=60&descSize=15" width="100%" />

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![Servlets](https://img.shields.io/badge/Java_Servlets-5382A1?style=for-the-badge&logo=java&logoColor=white)](https://jakarta.ee/specifications/servlet/)
[![JDBC](https://img.shields.io/badge/JDBC-Database_Connectivity-blue?style=for-the-badge)](https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc/)
[![Oracle](https://img.shields.io/badge/Oracle-Database-F80000?style=for-the-badge&logo=oracle&logoColor=white)](https://www.oracle.com/database/)

### A Java-based web application built to explore hospital management workflows through JSP, Servlets and Oracle database connectivity.

[Explore Repository](https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC) · [Report an Issue](https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC/issues)

</div>

---

## ✨ Overview

**Hospital Management System** is a Java-based web application developed using JavaServer Pages (JSP), Java Servlets and JDBC, with Oracle Database integration.

The project demonstrates the fundamentals of Java web application development, server-side request processing, database connectivity and dynamic web content generation.

It is developed as a practical project to strengthen concepts in Java Enterprise Web Development and Database Management Systems.

## ⚡ Technology Stack

| Technology | Purpose |
|:---|:---|
| Java | Core application logic |
| JSP | Dynamic web pages |
| Java Servlets | Request handling and server-side processing |
| JDBC | Database connectivity |
| Oracle Database | Relational database management |
| Apache Tomcat 9 | Application server |
| HTML | Web page structure |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control and collaboration |

## 🏗️ Application Architecture

The application follows a Java web application architecture in which the browser communicates with Java Servlets, and the application interacts with Oracle Database through JDBC.

```text
             USER / BROWSER
                   |
                   v
             JSP / HTML
          (Presentation Layer)
                   |
                   v
             JAVA SERVLETS
          (Request Processing)
                   |
                   v
                DAO
          (Data Access Layer)
                   |
                   v
                 JDBC
                   |
                   v
            ORACLE DATABASE
```

## 📂 Project Structure

```text
Hospital-Management-System-JSP-JDBC/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── dao.java
│       │   ├── DBConnection.java
│       │   ├── DisplayServlet.java
│       │   └── RegisterServlet.java
│       │
│       └── webapp/
│           ├── META-INF/
│           │   └── MANIFEST.MF
│           │
│           ├── WEB-INF/
│           │   ├── lib/
│           │   │   └── ojdbc17.jar
│           │   └── web.xml
│           │
│           ├── display.jsp
│           └── index.html
│
├── .gitignore
├── .classpath
├── .project
└── README.md
```

## 🔧 Getting Started

Follow these steps to run the project locally.

### 1. Prerequisites

Make sure you have installed:

- Java Development Kit (JDK)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- Oracle Database
- Oracle JDBC Driver (`ojdbc17.jar`)

### 2. Clone the Repository

```bash
git clone https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC.git
```

Navigate into the project directory:

```bash
cd Hospital-Management-System-JSP-JDBC
```

### 3. Import into Eclipse

1. Open Eclipse IDE.
2. Select **File → Import**.
3. Choose **Existing Projects into Workspace**.
4. Browse to the cloned repository.
5. Select the project and click **Finish**.

### 4. Configure Oracle Database

Ensure your Oracle Database instance is running.

The JDBC connection uses the Oracle Thin Driver.

Example connection URL:

```java
jdbc:oracle:thin:@localhost:1521:XE
```

Update the database configuration in `DBConnection.java` with your local Oracle database credentials.

**Important:** Keep personal database credentials out of public commits. Use local configuration or environment-based credentials where possible.

### 5. Configure Apache Tomcat

1. Open the Servers view in Eclipse.
2. Add an Apache Tomcat 9 server.
3. Associate the project with the server.
4. Start the server.

### 6. Run the Application

Right-click the project and select:

**Run As → Run on Server**

Open the application using the local Tomcat URL provided by Eclipse.

## 🧩 Core Components

| Component | Responsibility |
|:---|:---|
| `DBConnection.java` | Establishes Oracle database connectivity |
| `dao.java` | Handles database operations |
| `RegisterServlet.java` | Processes registration requests |
| `DisplayServlet.java` | Handles display-related requests |
| `index.html` | Application entry page |
| `display.jsp` | Dynamic result presentation |
| `web.xml` | Web application configuration |

## 🎯 Learning Objectives

Through this project, the following concepts are explored:

- Java web application development.
- JSP and Servlet integration.
- HTTP request and response handling.
- JDBC database connectivity.
- Oracle SQL and relational database concepts.
- DAO-based database access.
- Apache Tomcat deployment.
- Git and GitHub version control.

## 🚀 Future Improvements

Potential enhancements for future development:

- [ ] Complete patient management module.
- [ ] Doctor and staff management.
- [ ] Appointment scheduling.
- [ ] Patient record management.
- [ ] Authentication and role-based access.
- [ ] Improved dashboard and UI.
- [ ] Form validation and exception handling.
- [ ] Enhanced database security.
- [ ] Search, filtering and reporting.
- [ ] Improved application documentation.

## 👨‍💻 Author

<div align="center">

### Arnesh Bera

**Computer Science & Engineering Undergraduate | Java & Backend Development Enthusiast**

[![GitHub](https://img.shields.io/badge/GitHub-bitwise--arnesh-181717?style=for-the-badge&logo=github)](https://github.com/bitwise-arnesh)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/arnesh-bera/)

</div>

## 📄 License

This project is intended for educational and learning purposes. No formal open-source license has been specified yet.

---

<div align="center">

**Built with Java, curiosity and a passion for learning.**

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=100&section=footer" width="100%" />

</div>
