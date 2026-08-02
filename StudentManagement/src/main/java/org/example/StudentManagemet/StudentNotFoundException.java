package org.example.StudentManagemet;

public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }

    public StudentNotFoundException(int id) {
        super("Student with ID " + id + " not found");
    }

    public StudentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
