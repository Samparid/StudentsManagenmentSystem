package com.studentapp;

import java.util.*;

public class Main {

    private static List<Student> studentList;

    private static Scanner scanner;

    public static void main(String[] args) {
        System.out.println("*********************** Student Management System ***********************");
        studentList = new ArrayList<>();
        scanner = new Scanner(System.in);
        while (true) {
            System.out.println("*********************** Welcome ***********************");
            System.out.println("Select an option...");
            System.out.println("1. Register a Student");
            System.out.println("2. Find Student with studentID");
            System.out.println("3. List All Student Information");
            System.out.println("4. List Student Information in Sorted Order");
            System.out.println("5: Exit");
            int option = scanner.nextInt();
            switch (option) {
                case 1:
                    enrollStudent(scanner);
                    break;
                case 2:
                    findStudentByID(scanner);
                    break;
                case 3:
                    printAllStudentData();
                    break;
                case 4:
                    sortByName();
                    break;
                case 5:
                    exit();
                    break;
                default:
                    System.out.println("Invalid option selected!...Enter between 1 to 5");

            }
        }
    }

    private static void exit() {
        System.out.println("Good Bye!!");
        System.exit(0);
    }

    private static void printAllStudentData() {
        if (!studentList.isEmpty()) {
            System.out.println("-------------------PRINTING ALL Student data---------------");
            for (Student student : studentList) {
                student.printStudentInfo();
            }
            System.out.println("------------------********************------------------");
        } else {
            System.err.println("Student List is Empty!!! No student record found!!!");
        }
    }

    private static void enrollStudent(Scanner scanner) {
        System.out.println("Enter the student Name");
        String studentName = scanner.next();
        System.out.println("Enter the student Age");
        int studentAge = scanner.nextInt();
        System.out.println("Enter the student ID");
        String studentID = scanner.next();
        Student newStudent = new Student(studentName, studentAge, studentID);
        studentList.add(newStudent);
        while (true) {
            System.out.println("Enter the course to be enrolled!!..Type done to Exit");
            String courseName = scanner.next();
            if (courseName.equalsIgnoreCase("done")) {
                break;
            }
            newStudent.enrollCourse(courseName);
        }
        newStudent.printStudentInfo();
    }

    private static void sortByName() {
        Comparator<Student> studentComparator = Comparator.comparing(Student::getName);
        Collections.sort(studentList, studentComparator);
        System.out.println(studentList);
    }

    public static void findStudentByID(Scanner scanner) {
        Student studentFound = null; //explicit initialization
        System.out.println("Enter the Student ID");
        String studentID = scanner.next();
        try {
            studentFound = studentList.stream().filter(student -> student.getStudentID().equalsIgnoreCase(studentID))
                    .findFirst().orElseThrow(() -> new RuntimeException("No data found"));
        } catch (RuntimeException e) {
            System.err.println("Student with id " + studentID + " not found");
        }
        studentFound.printStudentInfo();
    }
}
