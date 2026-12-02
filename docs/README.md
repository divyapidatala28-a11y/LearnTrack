#### LearnTrack – Student & Course Management System

A console-based Java application to manage students, courses, and course enrollments.

#### Features

Student Management: Add students with a specific batch or the default General batch, view all students, 
search by student ID or first name, update email and batch, and deactivate students.

Course Management: Add courses, view all courses, search courses by ID, and activate or deactivate courses.

Enrollment Management: Enroll students in courses, prevent duplicate active enrollments, view a 
student's active enrollments, and update enrollment status to COMPLETED or CANCELLED.

Input Validation: Validate user inputs using InputValidator.

Exception Handling: Handle invalid inputs and missing records using custom exceptions
(InvalidInputException and EntityNotFoundException).

#### Class Diagram:

```
                         +-------------------------------+
                         |            Person             |
                         +-------------------------------+
                         | # id: int                     |
                         | # firstName: String           |
                         | # lastName: String            |
                         | # email: String               |
                         +-------------------------------+
                         | + getDisplayName(): String    |
                         +-------------------------------+
                                         ^
                        +----------------+----------------+
                        | (extends)                       | (extends)
        +-------------------------------+ +-------------------------------+
        |            Student            | |            Trainer            |
        +-------------------------------+ +-------------------------------+
        | - batch: String               | | - subject: String             |
        | - active: boolean             | +-------------------------------+
        +-------------------------------+ | + getDisplayName(): String    |
        | + getDisplayName(): String    | +-------------------------------+
        | + toString(): String          |
        +-------------------------------+

+-----------------------------------+     +-----------------------------------+
|              Course               |     |            Enrollment             |
+-----------------------------------+     +-----------------------------------+
| - courseId: String                |     | - id: int                         |
| - courseName: String              |     | - studentId: int                  |
| - description: String             |     | - courseId: String                |
| - durationInWeeks: int            |     | - enrollmentDate: LocalDate       |
| - active: boolean                 |     | - status: Enrollment.Status       |
+-----------------------------------+     +-----------------------------------+
                                                            |
                                                            v (uses)
                                                  +-------------------+
                                                  | <<enumeration>>   |
                                                  | Enrollment.Status |
                                                  +-------------------+
                                                  | ACTIVE            |
                                                  | COMPLETED         |
                                                  | CANCELLED         |
                                                  +-------------------+

=====================================================================================
                              SERVICE & UTILITY LAYER
=====================================================================================

+-----------------------------------+     +-----------------------------------+
|          StudentService           |     |           CourseService           |
+-----------------------------------+     +-----------------------------------+
| + static ListOfStudents: List     |     | + static ListOfCourses: List      |
+-----------------------------------+     +-----------------------------------+
| + addStudent(...)                 |     | + addCourse(...)                  |
| + searchStudent(int)              |     | + getCourseById(String)           |
| + searchStudent(String)           |     | + updateCourseStatus(...)         |
| + updateStudent(...)              |     | + viewAllCourses()                |
| + removeStudent(...)              |     +-----------------------------------+
| + displayStudents()               |                       ^
+-----------------------------------+                       |
                  ^                                         |
                  +--------------------+--------------------+
                                       | (validates IDs against static lists)
                       +-------------------------------+
                       |       EnrollmentService       |
                       +-------------------------------+
                       | + static Enrollments: List    |
                       +-------------------------------+
                       | + enrollStudentInCourse(...)  |
                       | + viewAllEnrollments(int)     |
                       | + updateEnrollmentStatus(...) |
                       +-------------------------------+

+-----------------------------------+     +-----------------------------------+
|            IdGenerator            |     |          InputValidator           |
+-----------------------------------+     +-----------------------------------+
| + static getNextStudentId(): int  |     | + static validateNotBlank(...)    |
| + static getNextCourseId(): String|     | + static validatePositiveId(...)  |
| + static getNextEnrollId(): int   |     | + static isValidName(...)         |
+-----------------------------------+     | + static isValidEmail(...)        |
                                          | + static isValidBatch(...)        |
                                          +-----------------------------------+

+-----------------------------------------------------------------------------------+
| Custom Exceptions (extend java.lang.Exception):                                   |
|   - EntityNotFoundException                                                       |
|   - InvalidInputException                                                         |
+-----------------------------------------------------------------------------------+
```

