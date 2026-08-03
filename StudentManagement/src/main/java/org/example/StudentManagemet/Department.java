package org.example.StudentManagemet;

public enum Department {
    IT("Information Technology"),
    CS("Computer Science"),
    CT("Computer Technology"),
    CBS("Cyber Security"),
    BCA("Bachelor of Computer Application");

    private final String fullName;
    Department(String fullName){
        this.fullName=fullName;
    }
    public String getFullName(){
        return fullName;
    }
    @Override
    public String toString(){
        return name()+" ("+fullName +")";
    }
}
