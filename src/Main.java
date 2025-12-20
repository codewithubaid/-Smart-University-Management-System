package Main;

import Managers.*;
import Models.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== SMART UNIVERSITY SYSTEM - VIVA TEST SCRIPT ==========\n");

        // 1. INITIALIZE MANAGERS (Database Connections)
        PersonManager personManager = new PersonManager();
        CourseManager courseManager = new CourseManager();
        EnrollmentManager enrollmentManager = new EnrollmentManager(courseManager, personManager);
        GradeManager gradeManager = new GradeManager(personManager, courseManager);

        // ==========================================
        // TEST CASE 1: CREATE (INSERT)
        // Manual Requirement: Add Students, Faculty, Courses
        // ==========================================
        System.out.println("--- TEST 1: CREATING DATA (INSERT) ---");

        // Create Students
        Student s1 = new Student("S001", "Ali Ahmed", "ali@uni.edu", "0300-1111111", "BSCS");
        Student s2 = new Student("S002", "Sara Khan", "sara@uni.edu", "0300-2222222", "BSCS");
        personManager.addStudent(s1);
        personManager.addStudent(s2);

        // Create Faculty
        Faculty f1 = new Faculty("F001", "Dr. Ahmed", "ahmed@uni.edu", "0333-4444444", "CS", 80000);
        personManager.addFaculty(f1);

        // Create Courses
        Course c1 = courseManager.createCourse("CS101", "Intro to Programming", 3, 30);
        Course c2 = courseManager.createCourse("CS201", "Data Structures", 3, 25);

        System.out.println(">> Data Creation Complete.\n");

        // ==========================================
        // TEST CASE 2: READ (SELECT & SEARCH)
        // Manual Requirement: Search by ID, List All
        // ==========================================
        System.out.println("--- TEST 2: READING DATA (SELECT/SEARCH) ---");

        // List all
        personManager.listAllStudents();

        // Search specific
        System.out.print(">> Searching for S001... ");
        Student foundStudent = personManager.findStudentById("S001");
        if (foundStudent != null) {
            System.out.println("Found: " + foundStudent.getName());
        } else {
            System.out.println("Not Found.");
        }
        System.out.println("");

        // ==========================================
        // TEST CASE 3: ENROLLMENT (M:N RELATIONSHIP)
        // Manual Requirement: Enroll Student
        // ==========================================
        System.out.println("--- TEST 3: ENROLLMENT (INSERT JOIN) ---");
        enrollmentManager.enrollStudent("S001", "CS101"); // Ali in Intro
        enrollmentManager.enrollStudent("S001", "CS201"); // Ali in Data Structures
        enrollmentManager.enrollStudent("S002", "CS101"); // Sara in Intro
        System.out.println("");

        // ==========================================
        // TEST CASE 4: GRADING (UPDATE)
        //Manual Requirement: Update Grade
        // ==========================================
        System.out.println("--- TEST 4: ASSIGNING GRADES (UPDATE) ---");
        // Update the 'enrollment' table
        gradeManager.assignGrade("F001", "S001", "CS101", "A");
        gradeManager.assignGrade("F001", "S001", "CS201", "B+");
        gradeManager.assignGrade("F001", "S002", "CS101", "A-");

        // Verify Update
        gradeManager.displayStudentGrades("S001");
        gradeManager.displayStudentGPA("S001");
        System.out.println("");

        // ==========================================
        // TEST CASE 5: DELETION
        // Manual Requirement: Delete Record
        // ==========================================
        System.out.println("--- TEST 5: DELETION (DROP COURSE) ---");

        System.out.println(">> Attempting to drop S002 from CS101...");
        // This simulates a "Delete" operation on the enrollment table
        enrollmentManager.dropStudent("S002", "CS101");

        // Verify Deletion (Should show no grades or empty list for S002)
        gradeManager.displayStudentGrades("S002");

        // ===== FINANCE MODULE TEST =====
        FinancialManager financeManager = new FinancialManager();
        financeManager.generateStudentInvoice("S001");


        System.out.println("\n========== TEST SCRIPT COMPLETED ==========");
    }
}