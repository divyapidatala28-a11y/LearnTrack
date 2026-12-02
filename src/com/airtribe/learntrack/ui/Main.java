package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean running = true;

        while (running) {
            System.out.println("\n=== LearnTrack Console ===");
            System.out.println("1. Add Student (with Batch)");
            System.out.println("2. Add Student (Default Batch)");
            System.out.println("3. View All Students");
            System.out.println("4. Search Student by ID");
            System.out.println("5. Search Student by First Name");
            System.out.println("6. Update Student");
            System.out.println("7. Deactivate Student");
            System.out.println("8. Add New Course");
            System.out.println("9. View All Courses");
            System.out.println("10. Activate Course");
            System.out.println("11. Deactivate Course");
            System.out.println("12. Enroll Student in Course");
            System.out.println("13. View Enrollments for a Student");
            System.out.println("14. Mark Enrollment Completed");
            System.out.println("15. Mark Enrollment Cancelled");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        System.out.print("First Name: ");
                        String fName = scanner.nextLine().trim();
                        System.out.print("Last Name: ");
                        String lName = scanner.nextLine().trim();
                        System.out.print("Batch: ");
                        String batch = scanner.nextLine().trim();
                        System.out.print("Email: ");
                        String email = scanner.nextLine().trim();

                        studentService.addStudent(fName, lName, batch, email);
                        break;

                    case 2:
                        System.out.print("First Name: ");
                        String first = scanner.nextLine().trim();
                        System.out.print("Last Name: ");
                        String last = scanner.nextLine().trim();
                        System.out.print("Email: ");
                        String mail = scanner.nextLine().trim();

                        studentService.addStudent(first, last, mail);
                        break;

                    case 3:
                        studentService.displayStudents();
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int searchId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println(studentService.searchStudent(searchId));
                        break;

                    case 5:
                        System.out.print("Enter First Name: ");
                        String searchName = scanner.nextLine().trim();
                        System.out.println(studentService.searchStudent(searchName));
                        break;

                    case 6:
                        System.out.print("Enter Student ID: ");
                        int updateId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("New Email: ");
                        String newEmail = scanner.nextLine().trim();
                        System.out.print("New Batch: ");
                        String newBatch = scanner.nextLine().trim();

                        studentService.updateStudent(updateId, newEmail, newBatch);
                        System.out.println("Student updated.");
                        break;

                    case 7:
                        System.out.print("Enter Student ID: ");
                        int removeId = Integer.parseInt(scanner.nextLine().trim());
                        studentService.removeStudent(removeId,false);
                        System.out.println("Student deactivated.");
                        break;

                    case 8:
                        System.out.print("Course Name: ");
                        String courseName = scanner.nextLine().trim();
                        System.out.print("Description: ");
                        String desc = scanner.nextLine().trim();
                        System.out.print("Duration (weeks): ");
                        int weeks = Integer.parseInt(scanner.nextLine().trim());

                        courseService.addCourse(courseName, desc, weeks);
                        System.out.println("Course added successfully.");
                        break;

                    case 9:
                        courseService.viewAllCourses();
                        break;

                    case 10:
                        System.out.print("Enter Course ID: ");
                        String activateId = scanner.nextLine().trim();
                        courseService.updateCourseStatus(activateId, true);
                        System.out.println("Course activated.");
                        break;

                    case 11:
                        System.out.print("Enter Course ID: ");
                        String deactivateId = scanner.nextLine().trim();
                        courseService.updateCourseStatus(deactivateId, false);
                        break;

                    case 12:
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Course ID: ");
                        String cid = scanner.nextLine().trim();

                        enrollmentService.enrollStudentInCourse(sid, cid);
                        break;

                    case 13:
                        System.out.print("Student ID: ");
                        int viewSid = Integer.parseInt(scanner.nextLine().trim());
                        enrollmentService.viewAllEnrollments(viewSid);
                        break;

                    case 14:
                        System.out.print("Enrollment ID: ");
                        int compId = Integer.parseInt(scanner.nextLine().trim());
                        enrollmentService.updateEnrollmentStatus(compId, Enrollment.Status.COMPLETED);
                        System.out.println("Enrollment marked COMPLETED.");
                        break;

                    case 15:
                        System.out.print("Enrollment ID: ");
                        int cancId = Integer.parseInt(scanner.nextLine().trim());
                        enrollmentService.updateEnrollmentStatus(cancId, Enrollment.Status.CANCELLED);
                        System.out.println("Enrollment marked CANCELLED.");
                        break;

                    case 0:
                        running = false;
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 0-15.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a numeric value.");
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
