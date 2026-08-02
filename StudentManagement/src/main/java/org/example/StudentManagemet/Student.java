package org.example.StudentManagemet;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.regex.Pattern;

public class Student implements Comparable<Student>, Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
  private String name;
  private int age;
  private Department department;
  private String email;
  private LocalDateTime createdAt;
  public Student(int id, String name, int age, Department department, String email, LocalDateTime createdAt){

      this.id = id;
      this.name = name;
      this.age = age;
      this.department = department;
      this.email = email;
      this.createdAt = (createdAt != null) ? createdAt : LocalDateTime.now();
  }

  public Student(int id, String name, int age, Department department, String email){
      this(id, name, age, department, email, LocalDateTime.now());
  }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Invalid name format");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
       if(age>0&& age<25){this.age = age;}
       else{
           throw new IllegalArgumentException("Age must between less tan 25") ;
       }
    }



    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
       if(isValidEmail(email)){ this.email = email;}
       else{
           throw new IllegalArgumentException("Invalid email format");
       }
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    private boolean isValidName(String name){
      String regex="^[A-Za-z\\s]{2,50}$";
      return Pattern.matches(regex,name);
    }
    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(regex, email);
    }

    @Override
    public int compareTo(Student other){
      return this.name.compareTo(other.name);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return String.format(
                "ID: %d%nName: %s%nAge: %d%nDepartment: %s%nEmail: %s%nCreated: %s%n",
                id, name, age, department, email, createdAt
        );
    }


}
