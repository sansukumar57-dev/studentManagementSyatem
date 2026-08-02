package org.example.StudentManagemet;

import java.util.Scanner;

public class Main {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        StudentService service=new StudentService();
        while(true){
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("Enter Choice :");
            int choice=sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter ID : ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();

                    service.addStudent(new Student(id,name,age));
                    break;

                case 2:
                    service.viewStudents();
                    break;
                case 3:
                    System.out.println("Enter ID : ");
                    int newId=sc.nextInt();
                    sc.nextLine();
                    Student student=service.searchStudent(newId);
                    if (student != null)
                        System.out.println(student);
                    else
                        System.out.println("Student not found.");

                    break;
                case 4:

                    System.out.print("Enter Student ID : ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age : ");
                    int newAge = sc.nextInt();

                    if (service.updateStudent(id, newName, newAge))
                        System.out.println("Student updated.");
                    else
                        System.out.println("Student not found.");

                    break;

                case 5:

                    System.out.print("Enter Student ID : ");
                    id = sc.nextInt();

                    if (service.deleteStudent(id))
                        System.out.println("Student deleted.");
                    else
                        System.out.println("Student not found.");

                    break;

                case 6:

                    System.out.println("Thank you.");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice.");
            }

        }
    }
}
