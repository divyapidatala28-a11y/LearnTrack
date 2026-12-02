package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static com.airtribe.learntrack.util.IdGenerator.getNextStudentId;

public class StudentService {
    public static ArrayList<Student> ListOfStudents=new ArrayList<>();
    public Student addStudent(String firstName, String lastName,String batch, String email)
            throws InvalidInputException {
        InputValidator.validateNotBlank(firstName, "First Name");
        InputValidator.validateNotBlank(email, "Email");
        InputValidator.validateNotBlank(lastName, "Last Name");
        InputValidator.validateNotBlank(batch, "Batch");
        InputValidator.isValidName(firstName);
        InputValidator.isValidName(lastName);
        InputValidator.isValidEmail(email);
        InputValidator.isValidBatch(batch);



       int stuId= getNextStudentId();
        Student student = new Student( stuId,firstName, lastName,batch,true,email);
        ListOfStudents.add(student);
        System.out.println("New student added successfully");
        return student;
    }
    public Student addStudent(String firstName, String lastName, String email)
            throws InvalidInputException {
        return addStudent(firstName, lastName,  "General",email);
    }

    public void displayStudents(){
        for(Student s:ListOfStudents){
            System.out.println("List of students are;" +s);
        }
    }

    // Overloaded search #1: Search by ID
    public Student searchStudent(int id) throws InvalidInputException, EntityNotFoundException {
        InputValidator.validatePositiveId(id, "Student ID");
        for (Student s : ListOfStudents) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }

    // Overloaded search #2: Search by First Name (method overloading example)
    public List<Student> searchStudent(String firstName) throws InvalidInputException {
        InputValidator.validateNotBlank(firstName, "First Name");
        List<Student> matches = new ArrayList<>();
        for (Student s : ListOfStudents) {
            if (s.getFirstName().equalsIgnoreCase(firstName.trim())) {
                matches.add(s);
            }
        }
        return matches;
    }

    public void updateStudent(int id, String newEmail, String newBatch)
            throws InvalidInputException, EntityNotFoundException {
        Student s = searchStudent(id);
        InputValidator.validateNotBlank(newEmail, "Email");
        InputValidator.validateNotBlank(newBatch, "Batch");
        InputValidator.isValidEmail(newEmail);
        InputValidator.isValidBatch(newBatch);
        s.setEmail(newEmail);
        s.setBatch(newBatch);
    }

    // Deactivate instead of deleting (active = false)
    public void removeStudent(int studentId,boolean isActive) throws InvalidInputException, EntityNotFoundException {
        Student student = searchStudent(studentId);

        // Check whether requested status is already the current status
        if (student.isActive() == isActive) {

            if (isActive) {
                throw new InvalidInputException(
                        "Student " + studentId + " is already active."
                );
            } else {
                throw new InvalidInputException(
                        "Student " + studentId + " is already deactivated."
                );
            }
        }

        // Update student status
        student.setActive(isActive);

        if (isActive) {
            System.out.println(
                    "Student " + studentId + " activated successfully."
            );
        } else {
            System.out.println(
                    "Student " + studentId + " deactivated successfully."
            );
        }
    }

}
