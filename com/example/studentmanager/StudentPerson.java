package com.example.studentmanager;

public class StudentPerson extends Person {

	// Child constructor MUST call the parent constructor
    public StudentPerson(String name, int age) {
        super(name, age);   // Calls Person(name, age)
    }
    // Overriding method => dynamic binding (runtime polymorphism)
    @Override
    public void displayRole() {
        System.out.println("Role: Student (from StudentPerson)");
    }
}
