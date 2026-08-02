package org.example.StudentManagemet;


import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String DATA_FILE = "students.dat";
    private static final String BACKUP_FILE = "students_backup.dat";

    // Serialization - Save using ObjectOutputStream
    public void saveStudents(List<Student> students) {
        saveStudents(students, false);
    }

    public void saveStudents(List<Student> students, boolean silent) {
        try {
            // Save to main file
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(DATA_FILE))) {
                oos.writeObject(students);
                if (!silent) {
                    LoggerUtil.info("Saved " + students.size() + " students to file");
                }
            }

            // Also save backup
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(BACKUP_FILE))) {
                oos.writeObject(students);
            }

        } catch (IOException e) {
            LoggerUtil.error("Error saving students: " + e.getMessage());
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    // Deserialization - Load using ObjectInputStream
    @SuppressWarnings("unchecked")
    public List<Student> loadStudents() {
        try {
            // Try main file first
            if (Files.exists(Paths.get(DATA_FILE))) {
                try (ObjectInputStream ois = new ObjectInputStream(
                        new FileInputStream(DATA_FILE))) {
                    List<Student> students = (List<Student>) ois.readObject();
                    LoggerUtil.info("Loaded " + students.size() + " students from file");
                    return students;
                }
            }

            // Try backup if main file doesn't exist
            if (Files.exists(Paths.get(BACKUP_FILE))) {
                try (ObjectInputStream ois = new ObjectInputStream(
                        new FileInputStream(BACKUP_FILE))) {
                    List<Student> students = (List<Student>) ois.readObject();
                    LoggerUtil.info("Loaded " + students.size() + " students from backup");
                    return students;
                }
            }

            return new ArrayList<>();

        } catch (IOException | ClassNotFoundException e) {
            LoggerUtil.error("Error loading students: " + e.getMessage());
            System.err.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Save as text file (CSV format)
    public void exportToText(List<Student> students, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("ID,Name,Age,Department,Email,Created");
            writer.newLine();

            for (Student s : students) {
                writer.write(String.format("%d,%s,%d,%s,%s,%s",
                        s.getId(), s.getName(), s.getAge(),
                        s.getDepartment().name(), s.getEmail(),
                        s.getCreatedAt()));
                writer.newLine();
            }

            LoggerUtil.info("Exported students to text file: " + filename);
            System.out.println("Data exported to " + filename);

        } catch (IOException e) {
            LoggerUtil.error("Error exporting to text: " + e.getMessage());
            System.err.println("Error exporting data: " + e.getMessage());
        }
    }
}