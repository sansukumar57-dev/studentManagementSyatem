package org.example.StudentManagemet;

import java.util.List;
import java.util.Optional;

public interface StudentOperations {
    void addStudent(Student student);
    void viewStudents();
    Student searchStudent(int id) throws StudentNotFoundException;
    boolean updateStudent(int id, String newName, int newAge, String newEmail)
            throws StudentNotFoundException;
    boolean deleteStudent(int id) throws StudentNotFoundException;
    List<Student> getStudentsByDepartment(String department);
    Optional<Student> findStudentOptional(int id);
    void printStatistics();
}