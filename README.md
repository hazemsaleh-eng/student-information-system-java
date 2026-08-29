# 🎓 Student Information System - Java

A console-based **Student Information Management System** developed using **Java** and **Object-Oriented Programming (OOP)** principles.

The application allows users to manage students, courses, grades, statistics, and academic records through an interactive command-line interface.

This project was developed as part of my Java programming learning journey to practice OOP concepts, collections, file handling, exception handling, and data management.

---

## 🚀 Features

### 👨‍🎓 Student Management

- Add new students
- Display all students
- Search for a student by Student ID
- Update student information
- Delete students
- Prevent duplicate Student IDs
- Count registered students

### 📚 Course Management

- Add courses to students
- Assign grades to courses
- Prevent duplicate courses
- Display registered courses
- Update course grades
- Remove courses

### 📊 Academic Calculations

- Calculate simple course average
- Calculate weighted average based on credit hours
- Calculate total credit hours
- Determine Passed / Failed status

### 📈 Student Statistics

- Total number of students
- Number of students with grades
- Overall average
- Highest student average
- Lowest student average
- Number of passed students
- Number of failed students

### 🔃 Sorting

Students can be sorted by:

- Name
- Student ID
- Weighted average from highest to lowest
- Weighted average from lowest to highest

### 💾 Data Persistence

Student and course information is stored in:

```text
students.txt
```

The program automatically:

- Loads saved data when the application starts
- Saves student data when the user exits the application

This allows student records to remain available after restarting the program.

### 🛡️ Input Validation

The application includes validation for:

- Invalid numeric input
- Empty input
- Invalid ages
- Grades outside the range 0–100
- Duplicate Student IDs
- Duplicate Course IDs
- Missing students
- Missing courses

Exception handling is used to prevent the application from crashing when invalid input is entered.

---

## 🧠 Object-Oriented Programming Concepts

This project demonstrates several Java OOP concepts:

- Classes and Objects
- Encapsulation
- Inheritance
- Constructors
- Method Overriding
- Composition
- Object Relationships
- Getters and Setters

### Inheritance Relationship

```text
Person
   │
   └── Student
```

### Course Relationship

```text
Student
   │
   └── Enrollment
          │
          ├── Course
          └── Grade
```

---

## 🛠️ Technologies Used

- Java
- Eclipse IDE
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList
- File Handling
- Exception Handling

---

## 📂 Project Structure

```text
StudentInformationSystem
│
└── src
    └── studentmanagement
        │
        ├── Person.java
        ├── Student.java
        ├── Course.java
        ├── Enrollment.java
        ├── StudentManager.java
        ├── DataManager.java
        └── Main.java
```

---

## 📘 Class Responsibilities

| Class | Responsibility |
|---|---|
| `Person` | Stores common personal information |
| `Student` | Represents a student and manages enrollments |
| `Course` | Represents course information |
| `Enrollment` | Connects a course with a student's grade |
| `StudentManager` | Manages students, searching, sorting, and statistics |
| `DataManager` | Handles saving and loading data |
| `Main` | Provides the application menu and user interaction |

---

## ▶️ How to Run the Project

### Requirements

Make sure you have:

- Java JDK installed
- Eclipse IDE or another Java IDE

### Run Using Eclipse

1. Clone or download this repository.
2. Open Eclipse.
3. Import the project.
4. Open `Main.java`.
5. Right-click inside the file.
6. Select:

```text
Run As → Java Application
```

---

## 💻 Application Menu

When the application starts, the following menu is displayed:

```text
=================================
   Student Information System
=================================
1. Add Student
2. Display All Students
3. Search Student
4. Update Student
5. Delete Student
6. Student Count
7. Student Statistics
8. Sort Students
9. Add Course With Grade
10. Display Student Courses
11. Update Course Grade
12. Remove Course
0. Save and Exit
=================================
```

---

## 📝 Example

A student can be created with information such as:

```text
Name: Hazem Saleh
Age: 19
Student ID: STU001
```

A course can then be assigned:

```text
Course ID: CS101
Course Name: Java Programming
Credit Hours: 3
Grade: 90
```

The application can calculate:

```text
Total Credit Hours: 3
Simple Average: 90.00
Weighted Average: 90.00
Status: Passed
```

---

## 💾 Data Storage Format

Student data is stored locally in:

```text
students.txt
```

Example:

```text
STUDENT|STU001|Hazem Saleh|19
COURSE|STU001|CS101|Java Programming|3|90.0
```

The file is loaded automatically when the application starts.

---

## 🎯 Learning Objectives

Through this project, I practiced:

- Designing Java classes
- Working with objects
- Applying inheritance and encapsulation
- Managing collections using ArrayList
- Creating relationships between objects
- Implementing CRUD operations
- Searching and sorting data
- Calculating statistics
- Calculating weighted averages
- Handling invalid user input
- Working with files
- Structuring a Java project
- Writing maintainable and organized code

---

## 🔮 Future Improvements

Possible future improvements include:

- Graphical User Interface using JavaFX
- MySQL database integration
- JDBC database connectivity
- User authentication and login system
- GPA calculation
- Course management dashboard
- Student report generation
- Export reports to PDF or CSV
- Advanced search and filtering
- Unit testing with JUnit

---

## 👨‍💻 Author

**Hazem Saleh**

Smart Systems & Computer Engineering Student  
Java Programmer | Aspiring Software Developer

---

## ⭐ Support

If you find this project useful, feel free to give the repository a ⭐.

Feedback and suggestions are always welcome.
