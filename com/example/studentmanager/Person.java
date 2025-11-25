package com.example.studentmanager;

public abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method (Abstraction + Dynamic binding)
    public abstract void displayRole();

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }

    // Encapsulation: Getter methods
    public String getName() { return name; }
    public int getAge() { return age; }
}
