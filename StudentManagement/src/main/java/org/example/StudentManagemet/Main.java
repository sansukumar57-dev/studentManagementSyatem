package org.example.StudentManagemet;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LoggerUtil.info("Student Management System Starting...");

        try {
            Menu menu = new Menu();
            menu.display();
        } catch (Exception e) {
            LoggerUtil.error("Fatal error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            LoggerUtil.info("Application shutting down");
        }
    }
}