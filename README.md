# 🚀 Smart Employee Analytics System  
### Hybrid Spring Boot Architecture (JPA + JDBC)

A full-stack Java application showcasing a **Hybrid Data Access Layer**, combining:

- **Spring Data JPA (Hibernate)** for transactional write operations.
- **Spring JDBC (JdbcTemplate)** for fast and optimized analytical read queries.

This architecture gives the best of both worlds — **robust ORM features** and **raw SQL performance**.

---

## 💡 Why Hybrid Architecture?

Most applications rely on a single ORM.  
This system demonstrates how to scale performance cleanly:

### ✔ Command Side – JPA / Hibernate  
Used for:
- INSERT  
- UPDATE  
- DELETE  

Benefits:
- Entity lifecycle management  
- Automatic dirty checking  
- Strong transactional safety  

### ✔ Query Side – Spring JDBC  
Used for:
- Aggregation queries  
- GROUP BY / Statistical dashboards  
- Parameterized lookup queries  

Benefits:
- No Hibernate overhead  
- Faster for report-like queries  
- Full control over SQL

---

## 🛠️ Tech Stack

**Backend**
- Java 17  
- Spring Boot 3.3  
- Hibernate (JPA)  
- Spring JDBC  
- Maven  

**Database**
- MySQL 8.0

**Frontend**
- HTML5  
- CSS3  
- Vanilla JavaScript (Fetch API)

**Tools**
- IntelliJ IDEA  
- Postman  
- Lombok

---

## 📂 Project Structure

src/main/java/com/example/demo
├── controller # 🌐 REST endpoints (EmployeeController)
├── model # 📦 JPA Entities (Employee.java)
├── repository # 💾 Hibernate Data Interface (EmployeeRepository)
└── service # ⚙️ JDBC Services (AnalyticsService)

yaml
Copy code

---

## 🔌 API Endpoints

| Method | Endpoint | Description | Layer |
|---|---|---|---|
| POST | `/api/add` | Insert a new employee | JPA (Hibernate) |
| GET | `/api/stats` | Average salary per department | JDBC |
| GET | `/api/details/{id}` | Fetch employee by ID | JDBC (Prepared Query) |
| DELETE | `/api/delete/{id}` | Delete employee | JDBC |

---

## ⚙️ Setup & Installation

### 1️⃣ Prerequisites
- Java 17+
- MySQL 8+
- Maven

---

### 2️⃣ Database Configuration

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hcl_project?createDatabaseIfNotExist=true&useSSL=false
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
3️⃣ Running the Application
bash
Copy code
mvn spring-boot:run
Or run FirstspringApplication.java from your IDE.

4️⃣ Launch Frontend Dashboard
Navigate to the project’s frontend folder and open:

diff
Copy code
index.html
No web server required — it runs directly in the browser.

🧠 Key Concepts Demonstrated
✔ No-Arg Constructor & Reflection
A public empty constructor in Employee allows Hibernate and Jackson to:

Create objects via reflection

Populate values via setters

✔ SQL Injection Prevention
All JDBC queries use:

sql
Copy code
SELECT * FROM employee WHERE id = ?
Executed through PreparedStatement inside JdbcTemplate, preventing SQL injection.

✔ CORS Enabled
Frontend communicates with backend via:

java
Copy code
@CrossOrigin(origins = "*")
Allowing external HTML files to call REST APIs without browser errors.

👤 Author
Pratham
Aspiring Full-Stack Java Developer
Crafting scalable systems with clean and efficient architecture.

