package com.example.studentmanager;

public class Student extends Person implements Identifiable {

    private String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    // Student-specific role
    @Override
    public void displayRole() {
        System.out.println("Role: Student");
    }

    // From interface
    @Override
    public String getId() {
        return studentId;
    }

    public void studentSpecificMethod() {
        System.out.println("Executing student-specific method.");
    }

    @Override
    public String toString() {
        return super.toString() + ", StudentID: " + studentId;
    }
}
