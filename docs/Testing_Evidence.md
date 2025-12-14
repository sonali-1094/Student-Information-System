# Testing Evidence and Validation

This document provides test cases and validation results
for the Student Information System.

---

## 1. Test Environment
- Operating System: Windows 10
- Java Version: JDK 8+
- Execution Mode: Command Prompt (CMD)

---

## 2. Functional Test Cases

### Test Case 1: Add Valid Student
Input:
- Student ID: S101
- Name: Sonali
- Age: 20
- Grade: 89.5
- Contact: 9876543210

Expected Result:
- Student added successfully
- Data saved to file

Actual Result:
- Student added successfully
- Data persisted in students.txt

Status: PASS

---

### Test Case 2: Invalid Age
Input:
- Age: -5

Expected Result:
- Validation error message
- Student not added

Actual Result:
- Invalid data message displayed
- Record rejected

Status: PASS

---

### Test Case 3: Invalid Grade
Input:
- Grade: 150

Expected Result:
- Validation error
- Data not saved

Actual Result:
- Validation failed
- Student record not added

Status: PASS

---

### Test Case 4: Search Existing Student
Input:
- Student ID: S101

Expected Result:
- Student details displayed

Actual Result:
- Correct student details shown

Status: PASS

---

### Test Case 5: Search Non-Existing Student
Input:
- Student ID: S999

Expected Result:
- Student not found message

Actual Result:
- Student not found message displayed

Status: PASS

---

### Test Case 6: Update Student Details
Input:
- Student ID: S101
- New Age: 21
- New Grade: 91.0
- New Contact: 9123456780

Expected Result:
- Student data updated
- File updated

Actual Result:
- Student updated successfully
- Changes saved

Status: PASS

---

## 3. Validation Summary

| Field | Rule | Result |
|------|------|--------|
| Age | Positive number | Enforced |
| Grade | 0–100 range | Enforced |
| Contact | 10 digits | Enforced |
| Student ID | Unique identifier | Enforced |

---

## 4. Conclusion

All functional and validation test cases were executed successfully.
The system behaves as expected under valid and invalid inputs.
