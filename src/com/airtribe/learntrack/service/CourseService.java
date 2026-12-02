package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {
    static ArrayList<Course> ListOfCourses=new ArrayList<>();
    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        InputValidator.validateNotBlank(courseName, "Course Name");
        InputValidator.validatePositiveId(durationInWeeks, "Duration");
        InputValidator.isValidName(description);
        String courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks, true);
        ListOfCourses.add(course);
        return course;
    }

    public void viewAllCourses(){
        for(Course c:ListOfCourses){
            System.out.println("List of Courses are;" +c);
        }
    }
    public Course getCourseById(String courseId) throws InvalidInputException, EntityNotFoundException {
        InputValidator.validateNotBlank(courseId, "Course ID");
        for (Course c : ListOfCourses) {
            if (c.getCourseId().equalsIgnoreCase(courseId)) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course not found with ID: " + courseId);
    }


    public void updateCourseStatus(String courseId, boolean isActive)
            throws InvalidInputException, EntityNotFoundException {

        Course course = getCourseById(courseId);

        // Check if the requested status is already the current status
        if (course.isActive() == isActive) {

            if (isActive) {
                throw new InvalidInputException(
                        "Course " + courseId + " is already active."
                );
            } else {
                throw new InvalidInputException(
                        "Course " + courseId + " is already deactivated."
                );
            }
        }

        course.setActive(isActive);

        if (isActive) {
            System.out.println("Course " + courseId +
                    " activated successfully.");
        } else {
            System.out.println("Course " + courseId +
                    " deactivated successfully.");
        }


     course.setActive(isActive);
        }
    }



