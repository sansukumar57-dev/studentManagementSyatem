package org.example.StudentManagemet;

import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> students=new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added Successfully ");
    }
    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("Student is not found.\n  ");
            return ;
        }
        for(Student student:students){
            System.out.println("".repeat(21));
            System.out.println(student);
        }
        System.out.println("---------------------");
    }

    public Student searchStudent(int id){
        for(Student student:students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
    public boolean updateStudent(int id,String newName,int newAge){
        Student student=searchStudent(id);
        if(student!=null){
            student.setName(newName);
            student.setAge(newAge);
            return true;
        }
        return false;
    }


    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

}
