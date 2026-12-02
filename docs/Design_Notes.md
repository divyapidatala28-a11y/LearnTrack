#### 1. Why I used ArrayList instead of arrays

In StudentService, CourseService and EnrollmentService, I used ArrayList to store students, courses and 
enrollments instead of using normal Java arrays.
I chose ArrayList because the number of students, courses and enrollments can increase while using the 
application. With arrays, I would need to decide the size in advance and handle resizing manually 
if more records were added. ArrayList makes it easier to add new records using the add() method. 
I can also use for-each loops to search for students or courses by ID, check duplicate enrollments 
and filter active records.

Another reason is that I don't have to maintain separate index counters or check for 
empty null positions, as I would need to do with arrays.

For deactivating students and courses, I simply update their active field to false. 
The records remain in the list, so I don't need to remove or shift any elements.

#### 2. Where I used static and why

I used static in a few places where I wanted to share data or methods without creating objects.

* In StudentService, CourseService and EnrollmentService, I declared the lists as static. This allows 
the application to maintain one shared list of students, courses and enrollments during execution.

For example, EnrollmentService can access the student and course lists to check whether the required 
student and course exist before creating an enrollment.

* I also used static for the ID counters and methods in IdGenerator. This ensures that the IDs 
keep incrementing throughout the application, instead of starting again whenever a new object is created. 
I can call methods like IdGenerator.getNextStudentId() directly without creating an object.

* In InputValidator, I made methods like validateNotBlank(), validatePositiveId(), isValidName(), 
isValidEmail() and isValidBatch() static because they only validate the values passed to them. T
they don't need to maintain any object-specific data.

I also used an enum for Enrollment.Status, which contains ACTIVE, COMPLETED and CANCELLED. 
These enum constants can be accessed directly using Enrollment.Status.ACTIVE.

#### 3. Where I used inheritance and why

* I used inheritance to avoid writing the same code in multiple classes.
I created Person as a parent class with common fields like id, firstName, lastName and email. 
Both Student and Trainer extend Person because they share these fields.
* In the Student and Trainer constructors, I used super() to call the parent class constructor and 
initialize the common fields.
Student contains additional fields like batch and active, while Trainer contains a subject field. 
This way, each class only 
needs to maintain its own specific details.

* I also created custom exceptions named EntityNotFoundException and InvalidInputException by e
extending Exception.
These exceptions help me handle different errors in a better way. For example, if a student or
course is not found, I can throw an EntityNotFoundException. If the user enters invalid data, 
I can throw an InvalidInputException.
I handle these exceptions in Main using try-catch blocks, so the application can display appropriate 
error messages instead of stopping unexpectedly.

#### 4. Method Overriding and Method Overloading

I used both method overriding and method overloading in the project.

##### Method Overriding:

* Student and Trainer override the getDisplayName() method from the Person class.
In Student, I override the method to display the student name with the Student label. 
In Trainer, I display the trainer name along with the subject.

* I also used super.getDisplayName() inside these methods to reuse the display name logic from the 
parent class.

* I override the toString() method in Student to display student details in a readable format instead of showing the default object reference.

##### Method Overloading:

* In StudentService, I overloaded the addStudent() method.
One version accepts firstName, lastName, batch and email. Another version accepts firstName, 
lastName and email. The second version calls the first one and assigns "General" as the default batch.

This avoids repeating the same validation and ID generation logic.

* I also overloaded searchStudent() in two ways.

- searchStudent(int id) searches for a student using the student ID.
- searchStudent(String firstName) searches for students using their first name and returns a list of matching students.

This makes the methods easier to use depending on what information is available.