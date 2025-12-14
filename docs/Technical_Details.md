# Technical Details

This document explains the technical aspects of the Student Information System,
including algorithms, data structures, and system architecture.

---

## 1. Algorithms Used

### 1.1 Menu Control Algorithm
- The application uses a `do-while` loop to repeatedly display the menu.
- A `switch-case` structure is used to execute user-selected operations.

This ensures the program continues running until the user chooses to exit.

---

### 1.2 Search Algorithm
- Linear Search is used to find a student by Student ID.
- The program iterates through the ArrayList of students and compares IDs.

Reason:
- Suitable for small to medium datasets
- Simple and efficient for this application

---

### 1.3 File Handling Algorithm
- Student data is saved using sequential file writing.
- Each student is stored as a single line in CSV format.
- On program start, the file is read line-by-line and data is loaded into memory.

---

## 2. Data Structures Used

### ArrayList<Student>
- Stores student objects dynamically
- Allows easy insertion, deletion, and iteration
- Provides flexibility compared to arrays

---

## 3. System Architecture

The project follows a layered architecture:

User Interface Layer
↓
Business Logic Layer
↓
Data Model Layer
↓
File Storage

---

### Layer Responsibilities

- UI Layer:
  Handles user interaction and menu navigation

- Business Logic Layer:
  Processes data and applies application rules

- Model Layer:
  Represents student data structure

- Storage Layer:
  Manages persistent storage using text files

---

## 4. Validation Techniques

- Age validation: Must be a positive integer
- Grade validation: Must be between 0 and 100
- Contact validation: Must contain exactly 10 digits

Validation is performed before storing or updating data.
