package org.example.StudentManagemet;

public class Printer<T> {

    public void print(T object) {
        System.out.println("---------------------");
        System.out.println(object);
        System.out.println("---------------------");
    }

    public void printHeader(String header) {
        System.out.println("\n===== " + header + " =====");
    }
}