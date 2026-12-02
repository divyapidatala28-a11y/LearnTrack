package com.airtribe.learntrack.entity;

public class Student extends Person{
    private String batch;
    private boolean active;

    public Student(int id, String firstName,String lastName,String batch, boolean active,String email) {
        super(id,firstName,lastName,email);
        this.batch = batch;
        this.active = active;
    }

    @Override
    public String getDisplayName() {
           return "Student: " + super.getDisplayName();

    }


    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", id=" + id +
                ", active=" + active +
                ", batch='" + batch + '\'' +
                '}';
    }
}

