package org.example.StudentManagemet;
import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {
    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getValidInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                if (value > 0) {
                    scanner.nextLine(); // Clear buffer
                    return value;
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    public String getValidName(String prompt) {
        String regex = "^[A-Za-z\\s]{2,50}$";
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (Pattern.matches(regex, name)) {
                return name;
            } else {
                System.out.println("Invalid name. Use 2-50 letters and spaces only.");
            }
        }
    }

    public int getValidAge(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int age = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
                if (age > 0 && age < 150) {
                    return age;
                } else {
                    System.out.println("Age must be between 1 and 150.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public String getValidEmail(String prompt) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();
            if (Pattern.matches(regex, email)) {
                return email;
            } else {
                System.out.println("Invalid email format. Please try again.");
            }
        }
    }

    public Department getValidDepartment(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return Department.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid department. Available: IT, BCA");
            }
        }
    }
}