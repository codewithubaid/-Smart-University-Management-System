package Models;

import java.util.HashMap;
import java.util.Map;

// Represents a student
public class Student extends Person {
    private String program;
    private Map<String, String> grades = new HashMap<>();  // courseCode -> grade
    private double tuitionFee;

    public Student(String id, String name, String email, String phone, String program) {
        super(id, name, email, phone);
        this.program = program;
        this.tuitionFee = 5000.0;  // Default tuition fee
    }

    public String getProgram() { 
        return program; 
    }

    // Add a grade for a course
    public void addGrade(String courseCode, String grade) {
        grades.put(courseCode, grade);
        System.out.println(getName() + " received grade " + grade + " in " + courseCode);
    }

    // Get a specific grade
    public String getGrade(String courseCode) {
        return grades.getOrDefault(courseCode, "No grade");
    }

    // Calculate GPA (simple calculation: A=4.0, B=3.0, C=2.0, D=1.0, F=0.0)
    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        
        double total = 0.0;
        for (String grade : grades.values()) {
            switch (grade.toUpperCase()) {
                case "A": total += 4.0; break;
                case "B": total += 3.0; break;
                case "C": total += 2.0; break;
                case "D": total += 1.0; break;
                case "F": total += 0.0; break;
                default: total += 0.0;
            }
        }
        return total / grades.size();
    }

    // Display all grades
    public void printGrades() {
        System.out.println("\n--- " + getName() + "'s Grades ---");
        if (grades.isEmpty()) {
            System.out.println("  No grades yet");
        } else {
            grades.forEach((code, grade) -> System.out.println("  " + code + " : " + grade));
            System.out.println("  GPA: " + String.format("%.2f", calculateGPA()));
        }
    }

    // Get tuition fee
    public double getTuitionFee() {
        return tuitionFee;
    }

    // Display student info
    public void displayInfo() {
        System.out.println("Student: " + getName() + " | ID: " + getId() + " | Program: " + program);
        System.out.println("Email: " + getEmail() + " | Phone: " + getPhone());
    }
}
