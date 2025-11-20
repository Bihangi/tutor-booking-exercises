package com.stemlink.tutor;

public class Exercise1 {
    public static void main(String[] args) {
        System.out.println("Creating students...");
        Student s1 = new Student("Kasun Perera", "kasun@email.com");
        Student s2 = new Student("Pradeep Silva", "pradeep@email.com");
        Student s3 = new Student("Piyath Dias", "piyath@email.com");

        System.out.println("Student created: " + s1.getDetails());
        System.out.println("Student created: " + s2.getDetails());
        System.out.println("Student created: " + s3.getDetails());

        System.out.println("\nTotal students registered: " + Student.getTotalStudents());
    }
}

class Student {
    private final String studentId;
    private String name;
    private String email;

    private static int totalStudents = 0;
    private static int studentCounter = 1;

    public Student(String name, String email) {
        this.studentId = String.format("STU-%03d", studentCounter++);
        this.name = name;
        this.email = email;
        totalStudents++;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDetails() {
        return String.format("%s, %s, %s", studentId, name, email);
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}
