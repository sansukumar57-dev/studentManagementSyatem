package org.example.StudentManagemet;

import java.util.List;
import java.util.Scanner;
import java.util.Optional;

public class Menu {
    private final Scanner scanner;
    private final StudentService service;
    private final InputValidator validator;
    private final FileManager fileManager;
    private final AISearchEngine aiEngine;
    private Thread autoSaveThread;
    private volatile boolean running = true;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.service = new StudentService();
        this.validator = new InputValidator(scanner);
        this.fileManager = new FileManager();
        this.aiEngine = new AISearchEngine();
        startAutoSave();
    }

    public void display() {
        while (true) {
            try {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. View Statistics");
                System.out.println("7. Export to File");
                System.out.println("8. Import from File");
                System.out.println("9. Find by Department");
                System.out.println("10. Exit");
                System.out.println("11. AI Smart Search");

                int choice = validator.getValidInt("Enter Choice: ");

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> service.viewStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> service.printStatistics();
                    case 7 -> exportToFile();
                    case 8 -> importFromFile();
                    case 9 -> findByDepartment();
                    case 10 -> exit();
                    case 11 -> aiSearch();
                    default -> System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                LoggerUtil.error("Unexpected error: " + e.getMessage());
                System.err.println("An unexpected error occurred. Please try again.");
                scanner.nextLine(); // Clear buffer
            }
        }
    }

    private void addStudent() {
        try {
            int id = validator.getValidInt("Enter ID: ");

            // Check if student exists
            Optional<Student> existing = service.findStudentOptional(id);
            if (existing.isPresent()) {
                System.out.println("Student with this ID already exists!");
                return;
            }

            String name = validator.getValidName("Enter Name: ");
            int age = validator.getValidAge("Enter Age: ");
            Department dept = validator.getValidDepartment("Enter Department: ");
            String email = validator.getValidEmail("Enter Email: ");

            Student student = new Student(id, name, age, dept, email);
            service.addStudent(student);

            // Demonstrate DTO
            StudentDTO dto = StudentDTO.fromStudent(student);
            System.out.println("Created DTO: " + dto);

        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }

    private void searchStudent() {
        try {
            int id = validator.getValidInt("Enter Student ID: ");
            Student student = service.searchStudent(id);
            System.out.println("Student found:");
            System.out.println(student);

            // Demonstrate Optional
            Optional<Student> opt = service.findStudentOptional(id);
            opt.ifPresentOrElse(
                    s -> System.out.println("Found via Optional: " + s.getName()),
                    () -> System.out.println("Not found via Optional")
            );

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateStudent() {
        try {
            int id = validator.getValidInt("Enter Student ID: ");

            // Check if student exists
            Student existing = service.searchStudent(id);
            System.out.println("Current details:");
            System.out.println(existing);

            String newName = validator.getValidName("Enter New Name: ");
            int newAge = validator.getValidAge("Enter New Age: ");
            String newEmail = validator.getValidEmail("Enter New Email: ");

            service.updateStudent(id, newName, newAge, newEmail);
            System.out.println("Student updated successfully.");

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            int id = validator.getValidInt("Enter Student ID: ");

            System.out.print("Are you sure? (Y/N): ");
            String confirm = scanner.nextLine().toUpperCase();

            if (confirm.equals("Y")) {
                service.deleteStudent(id);
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Deletion cancelled.");
            }

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void findByDepartment() {
        Department dept = validator.getValidDepartment("Enter Department: ");
        List<Student> students = service.getStudentsByDepartment(dept.name());

        if (students.isEmpty()) {
            System.out.println("No students found in " + dept);
        } else {
            System.out.println("Students in " + dept + " (" + students.size() + "):");
            students.forEach(System.out::println);
        }
    }

    private void exportToFile() {
        System.out.print("Enter filename (e.g., students.txt): ");
        String filename = scanner.nextLine();
        fileManager.exportToText(
                service.getStudentsByDepartment("ALL"),
                filename
        );
    }

    private void importFromFile() {
        System.out.println("Import from serialized file is automatic on startup.");
        System.out.println("To manually import, restart the application.");
    }

    private void aiSearch() {
        List<Student> allStudents = service.getStudentsByDepartment("ALL");

        if (allStudents.isEmpty()) {
            System.out.println("No students to search. Add students first.");
            return;
        }

        System.out.print("Enter search query (name, email, department, ID): ");
        String query = scanner.nextLine();

        List<AISearchResult> results = aiEngine.search(allStudents, query);

        if (results.isEmpty()) {
            System.out.println("No students matched \"" + query + "\".");
            List<String> suggestions = aiEngine.suggest(allStudents, query);
            if (!suggestions.isEmpty()) {
                System.out.println("Did you mean: " + String.join(", ", suggestions) + "?");
            }
            return;
        }

        System.out.println("\nAI ranked results for \"" + query + "\" (" + results.size() + "):");
        int rank = 1;
        for (AISearchResult result : results) {
            System.out.println(rank++ + ". " + result);
        }
    }

    private void startAutoSave() {
        autoSaveThread = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(30000); // Save every 30 seconds
                    fileManager.saveStudents(
                            service.getStudentsByDepartment("ALL"),
                            true
                    );
                } catch (InterruptedException e) {
                    break;
                } catch (Exception e) {
                    LoggerUtil.error("Auto-save error: " + e.getMessage());
                }
            }
        });
        autoSaveThread.setDaemon(true);
        autoSaveThread.start();
        LoggerUtil.info("Auto-save thread started");
    }

    private void exit() {
        System.out.println("Saving data before exit...");
        fileManager.saveStudents(service.getStudentsByDepartment("ALL"));

        running = false;
        try {
            autoSaveThread.interrupt();
            autoSaveThread.join(2000);
        } catch (InterruptedException e) {
            // Ignore
        }

        System.out.println("Thank you for using Student Management System!");
        scanner.close();
        System.exit(0);
    }
}