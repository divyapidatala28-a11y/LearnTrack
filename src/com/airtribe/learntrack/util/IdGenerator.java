package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter=0;
    private static int courseIdCounter=0;
    private static int enrollIdCounter=0;
    public static int getNextStudentId(){
        return studentIdCounter++;
    }
    public static String getNextCourseId(){
        courseIdCounter++;
        return String.format("C%02d",courseIdCounter);
    }
    public static int getNextEnrollId(){
        return enrollIdCounter++;
    }

}
