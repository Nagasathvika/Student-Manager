package com.example.studentmanager;

public class Main {

    // Static Binding: Compile time method
    public static void printHeader() {
        System.out.println("=== Student Manager System ===");
    }

    public static void main(String[] args) {

        printHeader();  // static binding

        StudentManager manager = new StudentManager();

        // Creating objects normally
        Student s1 = new Student("John", 20, "ST100");
        Student s2 = new Student("Alice", 22, "ST200");

        manager.addStudent(s1);
        manager.addStudent(s2);

        manager.displayAll();

        // ====================================
        // UPCASTING (Child → Parent)
        // ====================================
        Person p1 = new Student("David", 21, "ST300");
        System.out.println("\nUpcasting Example:");
        p1.displayRole();  // dynamic binding → Student's method
        System.out.println(p1.toString());

        // ====================================
        // DOWNCASTING (Parent → Child)
        // ====================================
        System.out.println("\nDowncasting Example:");
        if (p1 instanceof Student) {
            Student s3 = (Student) p1;
            s3.studentSpecificMethod();   // Now accessible
        }

        // WRONG downcasting example (Explain only)
        Person p2 = new Person("Ghost", 100) {
            @Override
            public void displayRole() {
                System.out.println("Anonymous Person");
            }
        };

        // ❌ This causes ClassCastException:
        // Student wrong = (Student) p2;

        System.out.println("\nProgram Finished.");
    }
}
