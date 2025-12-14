# Code Structure Explanation

This document explains the structure of the Student Information System project
and the responsibility of each class.

---

## Project Directory Structure

Student-Information-System/
│
├── src/
│   ├── Student.java
│   ├── StudentManager.java
│   ├── ValidationUtils.java
│   └── StudentInformationSystem.java
│
├── docs/
│   ├── Project_Overview.md
│   ├── Setup_Installation.md
│   └── Code_Structure.md
│
├── test_data/
│   └── sample_students.txt
│
└── README.md

---

## Class Descriptions

### 1. Student.java
- Represents a student entity
- Stores student attributes:
  - studentId
  - name
  - age
  - grade
  - contact
- Contains methods to:
  - Display student details
  - Convert student data to and from file format

This class follows the **Model** concept in OOP.

---

### 2. StudentManager.java
- Acts as the business logic layer
- Manages a list of students using ArrayList
- Responsible for:
  - Adding students
  - Searching students by ID
  - Updating student details
  - Saving and loading student data from file

---

### 3. ValidationUtils.java
- Utility class containing static validation methods
- Validates:
  - Age (must be positive)
  - Grade (0–100 range)
  - Contact number (10 digits)
- Ensures data integrity before saving records

---

### 4. StudentInformationSystem.java
- Main class containing the main() method
- Provides a menu-driven user interface
- Handles user input using Scanner
- Calls methods from StudentManager to perform operations

This class acts as the **User Interface layer**.

---

## Design Approach
- The project follows **separation of concerns**
- Each class has a single responsibility
- Improves readability, maintainability, and scalability
