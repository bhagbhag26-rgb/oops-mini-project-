COURSE REGISTRATION & CLASH DETECTOR
Java OOP Console Project

REQUIREMENTS
- JDK 8 or later
- VS Code, IntelliJ IDEA, Eclipse or a terminal

HOW TO RUN
1. Extract the ZIP file.
2. Open a terminal in this folder.
3. Compile all Java files:
       javac *.java
4. Run:
       java Main

FEATURES
- View sample course catalogue and schedules.
- Enroll a student in a course.
- Detect overlapping course times.
- Check prerequisite completion before enrollment.
- Mark enrolled courses as completed.
- View enrolled and completed courses.

CUSTOM EXCEPTIONS
- ScheduleConflictException: thrown when the requested course overlaps
  with a course already enrolled by the student.
- PrerequisiteMissingException: thrown when the student has not completed
  the required prerequisite course.

SAMPLE TESTS
1. Enroll in OOP101: should succeed.
2. Enroll in JAVA203 before completing OOP101: prerequisite exception.
3. Enroll in OOP101, then JAVA203: schedule conflict exception.
4. Enroll in OOP101, mark it completed, then enroll in DSA201: should succeed.
5. Enroll in DBMS202 before completing DSA201: prerequisite exception.

OOP CONCEPTS
- Encapsulation: private fields in Course and Student.
- Abstraction: RegistrationSystem handles registration checks.
- Inheritance: custom exceptions extend Exception.
- Polymorphism: exception handling through separate catch blocks.
- Classes and objects: Course, Student and RegistrationSystem.

NOTE
This is an educational demonstration. The sample course catalogue and student
data are held in memory and reset when the program exits.
