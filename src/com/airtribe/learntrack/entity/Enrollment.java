package com.airtribe.learntrack.entity;

import java.time.LocalDate;

public class Enrollment {
  private int id;
  private int studentId;
  private  String courseId;
  private  LocalDate enrollmentDate;
  public enum Status {ACTIVE, COMPLETED, CANCELLED}
  private Status status;


    public Enrollment(int id, int studentId, String courseId, LocalDate enrollmentDate,Status status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status=Status.ACTIVE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", status=" + status +
                '}';
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status){
        this.status=status;
    }

}


