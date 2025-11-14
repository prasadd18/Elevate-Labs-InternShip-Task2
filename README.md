Student Management System (Java)

This project is a basic console-based Student Management System written in Java.  
It allows you to add, view, update, and delete student records using a simple menu-driven program.

Features
Add Student Enter student ID, name, and marks to save a new student.
View Students Display all students currently stored in the system.
Update Student Change the name and marks of a student by entering their ID.
Delete Student Remove a student record by entering their ID.
Exit Close the program.

How It Works
1. The program runs in a loop and shows a menu with options (Add, View, Update, Delete, Exit).
2. You choose an option by typing a number (1–5).
3. Based on your choice:
   Add Student Creates a new `Student` object and adds it to a list.
   View Students Prints all student details stored in the list.
   Update Student Finds a student by ID and updates their details.
   Delete Student Finds a student by ID and removes them from the list.
   Exit Stops the program
   
Code Structure
Student Class
Holds student details: ID, Name, and Marks.
Provides getter and setter methods.
toString() method to display student info neatly.

StudentManagementSystem Class
Contains a list (ArrayList) to store students.
Provides methods:
addStudents() add new student.
viewStudents() Show all students.
updateStudents() Update student details.
removeStudents()  Delete student.
Uses a Scanner for user input.
Runs a loop with a menu for operations.
