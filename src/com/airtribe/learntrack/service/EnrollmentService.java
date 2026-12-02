package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;


public class EnrollmentService {
    public static ArrayList<Enrollment> Enrollments = new ArrayList<>();
    public void enrollStudentInCourse(int sid, String cid) throws EntityNotFoundException, InvalidInputException {

          validateStudentExists(sid);
          validateCourseExists(cid);

            for (Enrollment e : Enrollments) {
            if (e.getStudentId() == sid && e.getCourseId().equals(cid) && e.getStatus() == com.airtribe.learntrack.entity.Enrollment.Status.ACTIVE) {
                throw new InvalidInputException("Student is already actively enrolled in course: " + cid);
                //Exit immediately using throw new InvalidInputException(...) (or return;) inside the if block so the duplicate is never added.
            }


        }
        int newEnrollmentId = IdGenerator.getNextEnrollId();
        Enrollment enrollment = new Enrollment(
                newEnrollmentId,
                sid,
                cid,
                LocalDate.now(), // Use LocalDate.now().toString() if your entity stores date as String
                Enrollment.Status.ACTIVE
        );
        Enrollments.add(enrollment);
        System.out.println("New student enrollment in a course was done successfully");
    }

    public  ArrayList<String> viewAllEnrollments(int studentId) throws EntityNotFoundException {
        validateStudentExists(studentId);
        ArrayList<String> courses = new ArrayList<>();
        for (Enrollment e : Enrollments) {
            if (e.getStudentId() == studentId && e.getStatus() == com.airtribe.learntrack.entity.Enrollment.Status.ACTIVE) {
                courses.add(e.getCourseId());
              //  System.out.println("List of the courses in which student has enrolled are;" + e.getCourseId());
            }
        }
        System.out.println("List of the courses in which student has enrolled are" +courses);// e.getCourseId());
        return courses;
    }

    private void validateStudentExists(int studentId) throws EntityNotFoundException {
        for (Student s : StudentService.ListOfStudents) {
            if (s.getId() == studentId) {
                return;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + studentId);
    }

    private void validateCourseExists(String courseId) throws EntityNotFoundException {
        for (Course c : CourseService.ListOfCourses) {
            if (c.getCourseId().equals(courseId)) {
                return;
            }
        }
        throw new EntityNotFoundException("Course not found with ID: " + courseId);
    }

    public void updateEnrollmentStatus(int enrollmentId, Enrollment.Status newStatus) throws EntityNotFoundException {
        for (Enrollment e : Enrollments) {
            if (e.getId() == enrollmentId) {
                e.setStatus(newStatus);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId);
    }

}





