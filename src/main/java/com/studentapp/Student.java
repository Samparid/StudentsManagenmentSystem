package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

    private String name;
    private int age;
    private String studentID;
    private List<String> courses;

    public Student(String name, int age, String studentID) {
        if (validateAge(age) && validateName(name) && validateStudentID(studentID)) {
            this.name = name;
            this.age = age;
            this.studentID = studentID;
            courses = new ArrayList<String>(); //Initialization of coursed!!
        }
    }

    private boolean validateStudentID(String studentID) {
        String studentIDRegex = "S-\\d+$";
        Pattern studentIDPattern = Pattern.compile(studentIDRegex);
        Matcher studentIDMacher = studentIDPattern.matcher(studentID);
        if (studentIDMacher.matches()) {
            return true;
        } else {
            System.err.println("Invalid Student ID..... Use the format eg S-1234");
            return false;
        }


    }

    public void enrollCourse(String course) {
        if (validateCourseName(course)) {
            if (!courses.contains(course)) {
                courses.add(course);
                System.out.println("Student is enroll to " + course + " successfully!!");
            } else {
                System.err.println("Student is already enrolled to the course " + course);
            }
        }
    }

    public void printStudentInfo() {
        System.out.println("============ Student Data ============");
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student ID: " + studentID);
        System.out.println("Enrolled for : " + courses);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentID='" + studentID + '\'' +
                ", courses=" + courses +
                '}';
    }

    //Validation Methods
    public boolean validateAge(int age) {
        if (age >= 19 && age <= 35) {
            return true;
        } else {
            System.err.println("Invalid age !! Student age needs to be between 19 and 35");
            return false;
        }
    }

    public boolean validateName(String name) {
        String nameRegex = "^[a-zA-Z\\s]+$";
        Pattern namePattern = Pattern.compile(nameRegex);
        Matcher nameMatcher = namePattern.matcher(name);
        if (nameMatcher.matches()) {
            return true;
        } else {
            System.err.println("Invalid name!! please enter alphabet only");
            return false;
        }
    }

    public boolean validateCourseName(String course) {
        if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
            return true;
        } else {
            System.err.println("Invalid course!! please select courses from the List!! [Java, DSA, DevOps]");
            return false;
        }
    }

    public String getName() {
        return name;
    }

    public String getStudentID() {
        return studentID;
    }
}
