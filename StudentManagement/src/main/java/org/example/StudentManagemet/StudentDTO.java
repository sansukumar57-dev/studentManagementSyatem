package org.example.StudentManagemet;

public record StudentDTO (int id,String name,int age,Department department,String email){
    public StudentDTO{
        if (age <= 0 || age >= 25) {
            throw new IllegalArgumentException("Invalid age");
        }
    }
    public static StudentDTO fromStudent(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getDepartment(),
                student.getEmail()
        );
    }
}