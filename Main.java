package com.example.studentmanager;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final StudentDAO STUDENT_DAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("   JAVA + MYSQL STUDENT MANAGER");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 0 -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (SQLException exception) {
                System.out.println("Database operation failed: " + exception.getMessage());
            }
        }
        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        String name = readText("Enter name: ");
        String email = readText("Enter email: ");
        String course = readText("Enter course: ");

        Student student = new Student(name, email, course);
        STUDENT_DAO.addStudent(student);
        System.out.println("Student added successfully. New ID: " + student.getId());
    }

    private static void viewAllStudents() throws SQLException {
        List<Student> students = STUDENT_DAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nStudent records:");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() throws SQLException {
        int id = readInt("Enter student ID: ");
        Student student = STUDENT_DAO.getStudentById(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Enter student ID to update: ");
        Student existing = STUDENT_DAO.getStudentById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readText("Enter new name: ");
        String email = readText("Enter new email: ");
        String course = readText("Enter new course: ");

        existing.setName(name);
        existing.setEmail(email);
        existing.setCourse(course);

        if (STUDENT_DAO.updateStudent(existing)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("No record was updated.");
        }
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Enter student ID to delete: ");
        System.out.println(STUDENT_DAO.deleteStudent(id)
                ? "Student deleted successfully."
                : "Student not found.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
