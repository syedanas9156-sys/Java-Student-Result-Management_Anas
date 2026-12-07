package com.anas.studentresult;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("=== Student Result Management System ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addStudent(); break;
                    case "2": viewAllStudents(); break;
                    case "3": searchStudent(); break;
                    case "4": updateStudent(); break;
                    case "5": deleteStudent(); break;
                    case "0": running = false; break;
                    default: System.out.println("Please choose a valid option.");
                }
            } catch (SQLException ex) {
                System.out.println("Database error: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Add student result");
        System.out.println("2. View all results");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student result");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void addStudent() throws SQLException {
        String name = readRequired("Student name: ");
        String course = readRequired("Course: ");
        double marks = readMarks();
        studentDAO.addStudent(new Student(name, course, marks));
        System.out.println("Student result added successfully.");
    }

    private static void viewAllStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void searchStudent() throws SQLException {
        int id = readId();
        Student student = studentDAO.getStudentById(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() throws SQLException {
        int id = readId();
        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readRequired("New name: ");
        String course = readRequired("New course: ");
        double marks = readMarks();
        boolean updated = studentDAO.updateStudent(new Student(id, name, course, marks));
        System.out.println(updated ? "Student result updated." : "No changes made.");
    }

    private static void deleteStudent() throws SQLException {
        int id = readId();
        System.out.println(studentDAO.deleteStudent(id) ? "Student deleted." : "Student not found.");
    }

    private static String readRequired(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("This field cannot be empty.");
        return value;
    }

    private static int readId() {
        System.out.print("Student ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (id <= 0) throw new NumberFormatException();
            return id;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a positive numeric ID.");
        }
    }

    private static double readMarks() {
        System.out.print("Marks (0-100): ");
        try {
            double marks = Double.parseDouble(scanner.nextLine().trim());
            if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
                throw new NumberFormatException();
            }
            return marks;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Marks must be a number between 0 and 100.");
        }
    }
}
