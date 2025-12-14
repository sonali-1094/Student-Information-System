# Setup and Installation Guide

This document explains how to install, configure, compile, and run the
Student Information System project.

---

## 1. System Requirements
- Operating System: Windows 10 or above
- Java Development Kit (JDK): Version 8 or higher
- Command Prompt (CMD)
- Git (optional, for GitHub)

---

## 2. Java Installation
1. Download JDK from:
   https://www.oracle.com/java/technologies/downloads/
2. Install JDK and follow on-screen instructions
3. Verify installation using CMD:

   java -version  
   javac -version

---

## 3. Project Setup
1. Download or clone the project repository
2. Extract the project folder
3. Open Command Prompt inside the project directory

Project structure:
Student-Information-System/
├── src/
├── docs/
├── test_data/
└── README.md

---

## 4. Compilation Steps
1. Navigate to source folder:

   cd src

2. Compile all Java files:

   javac *.java

---

## 5. Running the Application
1. Run the main class:

   java StudentInformationSystem

2. The menu-driven system will appear in the console

---

## 6. Data Storage
- Student data is stored in a text file (students.txt)
- File is created automatically on first run
- Data persists even after closing the program
