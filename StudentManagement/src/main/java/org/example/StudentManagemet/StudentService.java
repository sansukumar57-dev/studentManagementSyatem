package org.example.StudentManagemet;

import java.util.*;
import java.util.stream.Collectors;

public class StudentService implements StudentOperations {
    private final Map<Integer, Student> studentMap = new HashMap<>();
    private final List<Student> studentList = new ArrayList<>();
    private final Printer<Student> printer = new Printer<>();
    private final FileManager fileManager = new FileManager();

    public StudentService() {
        loadStudentsFromFile();
    }

    @Override
    public void addStudent(Student student) {
        if (studentMap.containsKey(student.getId())) {
            LoggerUtil.warn("Student with ID " + student.getId() + " already exists");
            System.out.println("Student ID already exists!");
            return;
        }

        studentMap.put(student.getId(), student);
        studentList.add(student);
        LoggerUtil.info("Added student: " + student.getName());
        System.out.println("Student added successfully.");

        // Auto-save after addition
        fileManager.saveStudents(studentList);
    }

    @Override
    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        // Using Stream API and Lambda
        System.out.println("\n===== All Students =====");
        studentList.stream()
                .sorted() // Using Comparable
                .forEach(printer::print);

        // Statistics
        printStatistics();
    }

    @Override
    public Student searchStudent(int id) throws StudentNotFoundException {
        Student student = studentMap.get(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    @Override
    public boolean updateStudent(int id, String newName, int newAge, String newEmail)
            throws StudentNotFoundException {
        Student student = searchStudent(id);

        student.setName(newName);
        student.setAge(newAge);
        student.setEmail(newEmail);

        LoggerUtil.info("Updated student: " + id);
        fileManager.saveStudents(studentList);
        return true;
    }

    @Override
    public boolean deleteStudent(int id) throws StudentNotFoundException {
        Student student = searchStudent(id);
        studentMap.remove(id);
        studentList.remove(student);

        LoggerUtil.info("Deleted student: " + id);
        fileManager.saveStudents(studentList);
        return true;
    }

    @Override
    public List<Student> getStudentsByDepartment(String department) {
        if (department == null || department.equalsIgnoreCase("ALL")) {
            return new ArrayList<>(studentList);
        }
        // Using Stream API and Lambda
        return studentList.stream()
                .filter(s -> s.getDepartment().name().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Student> findStudentOptional(int id) {
        // Using Optional
        return studentList.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    @Override
    public void printStatistics() {
        if (studentList.isEmpty()) {
            System.out.println("No statistics available.");
            return;
        }

        System.out.println("\n===== Statistics =====");

        // Count by department using Stream API
        Map<Department, Long> deptCount = studentList.stream()
                .collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));

        deptCount.forEach((dept, count) ->
                System.out.println(dept + ": " + count + " students"));

        // Age statistics using Stream API
        IntSummaryStatistics ageStats = studentList.stream()
                .mapToInt(Student::getAge)
                .summaryStatistics();

        System.out.println("Average Age: " + String.format("%.2f", ageStats.getAverage()));
        System.out.println("Youngest: " + ageStats.getMin());
        System.out.println("Oldest: " + ageStats.getMax());

        // Sort by age using Comparator
        System.out.println("\nStudents sorted by age:");
        studentList.stream()
                .sorted(Comparator.comparingInt(Student::getAge))
                .limit(5)
                .forEach(s -> System.out.println(s.getName() + " -  " + s.getAge()));
    }

    private void loadStudentsFromFile() {
        List<Student> loaded = fileManager.loadStudents();
        if (loaded != null && !loaded.isEmpty()) {
            studentList.clear();
            studentMap.clear();

            for (Student s : loaded) {
                if (!studentMap.containsKey(s.getId())) {
                    studentList.add(s);
                    studentMap.put(s.getId(), s);
                }
            }
            LoggerUtil.info("Loaded " + studentList.size() + " students from file");
            System.out.println("Loaded " + studentList.size() + " existing students.");
        }
    }
}
