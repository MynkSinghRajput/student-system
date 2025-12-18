# Student Management System

A Full Stack Web Application built with Spring Boot and MySQL to manage student records efficiently. This system allows for the creation, retrieval, updating, and deletion (CRUD) of student data including personal details, department, and enrollment information.

## 🚀 Features
- **Add Student:** Register new students with details like Name, Address, Department, Contact, and Enrollment No.
- **View All Students:** Display a dynamic list of all registered students with "Badge" style department indicators.
- **Update Student:** Edit existing student details via a pre-filled form.
- **Delete Student:** Remove student records from the database with a confirmation prompt.
- **Responsive Design:** Clean and user-friendly interface using pure CSS.

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, JavaScript (Fetch API)
- **Build Tool:** Maven

## ⚙️ Setup & Installation

### 1. Backend Setup
1. Clone this repository.
2. Open the project in **IntelliJ IDEA** (or Eclipse).
3. Create a MySQL database named `student_db`:
   ```sql
   CREATE DATABASE student_db;

### Configure database credentials in src/main/resources/application.properties:

Properties

spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update

### 📸 Usage
Fill in the form fields at the top of the page.

Click Add Student to save.

Click Edit on any student card to modify details.

Click Delete to remove a record.

