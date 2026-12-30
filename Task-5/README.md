Task 5 - Report Card Generator

Introduction

Report Card Generator is my fifth Java project for the Ascent Labs Internship.

I created this program to generate student report cards using data stored in a text file. It calculates total marks, percentage and assigns grades automatically.

Features

- Reads student details from a text file.
- Takes marks of five subjects for each student.
- Calculates total marks out of 500.
- Calculates student percentage.
- Assigns grades based on percentage.
- Validates marks between 0 and 100.
- Skips invalid student records.
- Generates a report in "report_card.txt".
- Handles file-related errors.

Java Concepts Used

- File Handling
- BufferedReader
- FileReader
- FileWriter
- PrintWriter
- Exception Handling
- Loops and Conditional Statements
- String Handling

Input File

The program reads student information from "students.txt".

Example:

Rahul,85,78,90,88,92
Amit,72,68,75,80,70
Priya,93,95,89,91,96

How to Run

1. Open the Task-5 folder in VS Code.

2. Make sure "students.txt" and "ReportCardGenerator.java" are in the same folder.

3. Open the terminal.

4. Compile the program:
   
   "javac ReportCardGenerator.java"

5. Run the program:
   
   "java ReportCardGenerator"

6. Open "report_card.txt" to view the generated reports.

What I Learned

While working on this project, I learned how to read data from a text file and write the results into another file. I also learned how to calculate total marks and percentages, assign grades and handle invalid records using exception handling.


