 <div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=220&section=header&text=Hospital%20Management%20System&fontSize=34&fontColor=ffffff&fontAlignY=36&desc=Java%20%7C%20JSP%20%7C%20Servlets%20%7C%20JDBC%20%7C%20Oracle&descAlignY=58&descSize=15&animation=fadeIn" width="100%" />

<br/>

<a href="https://readme-typing-svg.demolab.com">
<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=19&pause=1000&color=58A6FF&center=true&vCenter=true&width=750&height=65&lines=Welcome+to+Hospital+Management+System;Java+Web+Development+with+JSP+%26+Servlets;Database+Connectivity+using+JDBC;Powered+by+Oracle+Database;Building+Practical+Java+Applications" alt="Typing SVG" />
</a>

<br/>

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![Servlets](https://img.shields.io/badge/Servlets-5382A1?style=for-the-badge&logo=java&logoColor=white)](https://tomcat.apache.org/)
[![JDBC](https://img.shields.io/badge/JDBC-Database_Connectivity-blue?style=for-the-badge)](https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc/)
[![Oracle](https://img.shields.io/badge/Oracle-Database-F80000?style=for-the-badge&logo=oracle&logoColor=white)](https://www.oracle.com/database/)

<br/>

**A Java-based web application demonstrating hospital management workflows using JSP, Java Servlets, JDBC and Oracle Database.**

<br/>

[Explore Repository](https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC) · [Report an Issue](https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC/issues)

</div>

---

## 📌 About The Project

**Hospital Management System** is a Java-based web application developed using JavaServer Pages (JSP), Java Servlets and JDBC with Oracle Database integration.

The project focuses on implementing the fundamentals of Java web development, server-side request processing, database connectivity and dynamic web content generation.

It serves as a practical implementation of concepts learned through Java Enterprise Web Development and Database Management Systems.

## ✨ Key Highlights

- <img src="https://img.shields.io/badge/01-Java_Development-ED8B00?style=flat-square" /> Java-based backend implementation.
- <img src="https://img.shields.io/badge/02-Dynamic_Web_Pages-007396?style=flat-square" /> JSP-powered web interface.
- <img src="https://img.shields.io/badge/03-Request_Handling-5382A1?style=flat-square" /> Servlet-based request processing.
- <img src="https://img.shields.io/badge/04-Database_Connectivity-F80000?style=flat-square" /> Oracle database integration using JDBC.
- <img src="https://img.shields.io/badge/05-Data_Access-2C5364?style=flat-square" /> DAO-based database operations.

## 🛠️ Tech Stack

<div align="center">

| Technology | Purpose |
|:---:|:---|
| ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) | Core application logic |
| ![JSP](https://img.shields.io/badge/JSP-007396?style=flat-square) | Dynamic web pages |
| ![Servlets](https://img.shields.io/badge/Servlets-5382A1?style=flat-square) | Server-side request handling |
| ![JDBC](https://img.shields.io/badge/JDBC-blue?style=flat-square) | Database connectivity |
| ![Oracle](https://img.shields.io/badge/Oracle-F80000?style=flat-square&logo=oracle&logoColor=white) | Relational database |
| ![Tomcat](https://img.shields.io/badge/Tomcat-F8DC75?style=flat-square&logo=apachetomcat&logoColor=black) | Application server |
| ![HTML](https://img.shields.io/badge/HTML-E34F26?style=flat-square&logo=html5&logoColor=white) | Web page structure |
| ![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=flat-square&logo=eclipseide&logoColor=white) | Development environment |
| ![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white) | Version control |

</div>

## 🏗️ Application Architecture

The application demonstrates a traditional Java web application architecture.

```text
                 USER / BROWSER
                       |
                       v
                  JSP / HTML
                Presentation Layer
                       |
                       v
                  JAVA SERVLETS
                Request Processing
                       |
                       v
                      DAO
                 Data Access Layer
                       |
                       v
                     JDBC
                       |
                       v
                ORACLE DATABASE
```

### How It Works

1. The user interacts with the web interface.
2. Requests are processed by Java Servlets.
3. Servlets communicate with the DAO layer.
4. DAO performs database operations through JDBC.
5. Oracle Database handles the underlying data.
6. Results are returned to the web interface.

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

## ⚙️ Getting Started

Follow these instructions to set up the project locally.

### 1. Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- Oracle Database
- Oracle JDBC Driver (`ojdbc17.jar`)

### 2. Clone the Repository

```bash
git clone https://github.com/bitwise-arnesh/Hospital-Management-System-JSP-JDBC.git
```

Navigate to the project directory:

```bash
cd Hospital-Management-System-JSP-JDBC
```

### 3. Import into Eclipse

1. Open Eclipse IDE.
2. Navigate to **File → Import**.
3. Select **Existing Projects into Workspace**.
4. Browse to the cloned repository.
5. Select the project and click **Finish**.

### 4. Configure Oracle Database

Ensure that your Oracle Database instance is running.

The project uses the Oracle JDBC Thin Driver.

Example connection URL:

```java
jdbc:oracle:thin:@localhost:1521:XE
```

Update the database connection configuration in `DBConnection.java` with your local database credentials.

> **Note:** Use your own local database credentials. Avoid committing real passwords or sensitive connection details to a public repository.

### 5. Configure Apache Tomcat

1. Open the Servers view in Eclipse.
2. Add an Apache Tomcat 9 server.
3. Associate the project with the server.
4. Start the server.

### 6. Run the Application

Right-click the project and select:

**Run As → Run on Server**

Once deployed, access the application through the local Tomcat URL displayed by Eclipse.

## 🧩 Important Components

| File | Responsibility |
|:---|:---|
| `DBConnection.java` | Establishes Oracle database connectivity |
| `dao.java` | Handles database operations |
| `RegisterServlet.java` | Processes registration requests |
| `DisplayServlet.java` | Handles display-related requests |
| `index.html` | Application entry page |
| `display.jsp` | Dynamic result presentation |
| `web.xml` | Web application configuration |

## 🎯 Learning Outcomes

This project provides practical exposure to:

- Java web application development.
- JSP and Servlet integration.
- HTTP request and response handling.
- JDBC database connectivity.
- Oracle SQL and relational database concepts.
- DAO-based database access.
- Apache Tomcat deployment.
- Git and GitHub version control.

## 🚀 Future Enhancements

Some potential improvements for future versions:

- [ ] Patient management module.
- [ ] Doctor and staff management.
- [ ] Appointment scheduling.
- [ ] Patient record management.
- [ ] Authentication and role-based access.
- [ ] Improved dashboard and user interface.
- [ ] Form validation and exception handling.
- [ ] Enhanced database security.
- [ ] Search, filtering and reporting.

## 👨‍💻 Author

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=23&pause=1500&color=58A6FF&center=true&vCenter=true&width=450&height=45&lines=Hi+%F0%9F%91%8B%2C+I'm+Arnesh+Bera;Java+%26+Backend+Developer;AI%2FML+Enthusiast+%7C+GenAI+Builder" alt="Author Typing Animation" />

**Arnesh Bera**

Computer Science & Engineering Undergraduate

<br/>

[![GitHub](https://img.shields.io/badge/GitHub-bitwise--arnesh-181717?style=for-the-badge&logo=github)](https://github.com/bitwise-arnesh)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/arnesh-bera/)

</div>

## 📄 License

This project is intended for educational and learning purposes. No formal open-source license has been specified yet.

---

<div align="center">

**Built with Java, curiosity and a passion for learning.**

<br/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=500&size=15&pause=2000&color=58A6FF&center=true&vCenter=true&width=550&height=35&lines=Thanks+for+visiting+this+repository!;Keep+Learning.+Keep+Building.+Keep+Growing." alt="Footer Animation" />

<br/>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=120&section=footer&animation=fadeIn" width="100%" />

</div>
