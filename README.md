# 🎓 Student Management System (Java + MySQL)

A console-based **Student Management System** developed using **Java** and **MySQL**. This project demonstrates CRUD (Create, Read, Update, Delete) operations with JDBC database connectivity and provides a simple login system for secure access.

It is an ideal academic project for Java beginners and college students learning database integration using JDBC.

---

## 📌 Features

- 🔐 User Login Authentication
- ➕ Add New Student
- 📋 View All Students
- 🔍 Search Student by ID
- ✏️ Update Student Details
- 🗑️ Delete Student Record
- 💾 MySQL Database Integration
- ⚡ JDBC Connectivity
- 🖥️ Menu-Driven Console Interface

---

## 🛠️ Technologies Used

- Java
- MySQL
- JDBC (Java Database Connectivity)
- VS Code / IntelliJ IDEA
- MySQL Connector/J

---

## 📂 Project Structure

```
student/
│
├── src/
│   ├── main.java
│   ├── DBConnection.java
│   ├── Login.java
│   ├── Student.java
│   └── StudentDAO.java
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
├── management.sql
├── README.md
└── requirements.txt
```

---

## ⚙️ Prerequisites

Before running the project, install:

- Java JDK 17 or later
- MySQL Server
- MySQL Workbench (Optional)
- VS Code or IntelliJ IDEA
- MySQL Connector/J

---

## 🚀 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/student-management-system.git
```

### 2. Import the Project

Open the project in VS Code or IntelliJ IDEA.

### 3. Create the Database

Open MySQL and execute the SQL file:

```
management.sql
```

### 4. Configure Database Credentials

Open:

```
src/DBConnection.java
```

Update:

```java
private static final String URL = "jdbc:mysql://localhost:3306/studentmanagement";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

### 5. Add JDBC Driver

Ensure the MySQL Connector JAR is inside the `lib` folder and referenced by your IDE.

### 6. Run the Project

Compile and run:

```
main.java
```

---

## 💻 Application Menu

```
====================================
      STUDENT MANAGEMENT SYSTEM
====================================

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
```

---

## 📸 Screenshots

You can add screenshots of:

- Login Screen
- Main Menu
- Add Student
- View Students
- Search Student
- Update Student
- Delete Student

---

## 🎯 Learning Outcomes

This project helps understand:

- Object-Oriented Programming (OOP)
- JDBC Connectivity
- SQL CRUD Operations
- Exception Handling
- Java Classes and Objects
- Database Integration
- Console-Based Application Development

---

## 🔮 Future Enhancements

- Java Swing GUI
- JavaFX Interface
- Password Encryption
- Student Attendance Module
- Student Marks Management
- Export Data to PDF/Excel
- Search by Name
- Dashboard with Statistics

---

## 👩‍💻 Author

**Supriya Tiwari**

B.Tech Computer Engineering Student

---

## 📜 License

This project is developed for educational and learning purposes.