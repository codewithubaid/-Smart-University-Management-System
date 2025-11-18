package Main;

import Managers.*;
import Models.*;

public class main {
    public static void main(String[] args) {
        System.out.println("========== SMART UNIVERSITY MANAGEMENT SYSTEM ==========\n");

        // Initialize managers
        PersonManager personManager = new PersonManager();
        CourseManager courseManager = new CourseManager();
        EnrollmentManager enrollmentManager = new EnrollmentManager(courseManager, personManager);
        GradeManager gradeManager = new GradeManager(personManager, courseManager);

        // ===== CREATE STUDENTS =====
        System.out.println("--- Creating Students ---");
        Student student1 = new Student("S001", "Ali Ahmed", "ali@uni.edu", "0300-1111111", "BS Computer Science");
        Student student2 = new Student("S002", "Sara Khan", "sara@uni.edu", "0300-2222222", "BS Computer Science");
        Student student3 = new Student("S003", "Hassan Ali", "hassan@uni.edu", "0300-3333333", "BS Software Engineering");

        personManager.addStudent(student1);
        personManager.addStudent(student2);
        personManager.addStudent(student3);

        // ===== CREATE FACULTY =====
        System.out.println("\n--- Creating Faculty ---");
        Faculty professor1 = new Faculty("F001", "Dr. Ahmed", "ahmed@uni.edu", "0333-4444444", "Computer Science", 80000);
        Faculty professor2 = new Faculty("F002", "Dr. Fatima", "fatima@uni.edu", "0333-5555555", "Software Engineering", 75000);

        personManager.addFaculty(professor1);
        personManager.addFaculty(professor2);

        // ===== CREATE COURSES =====
        System.out.println("\n--- Creating Courses ---");
        Course course1 = courseManager.createCourse("CS101", "Introduction to Programming", 3, 30);
        Course course2 = courseManager.createCourse("CS201", "Data Structures", 3, 25);
        Course course3 = courseManager.createCourse("SE101", "Software Engineering Basics", 3, 20);

        // ===== ENROLL STUDENTS IN COURSES =====
        System.out.println("\n--- Enrolling Students ---");
        enrollmentManager.enrollStudent("S001", "CS101");
        enrollmentManager.enrollStudent("S002", "CS101");
        enrollmentManager.enrollStudent("S003", "SE101");
        enrollmentManager.enrollStudent("S001", "CS201");

        // ===== ASSIGN GRADES =====
        System.out.println("\n--- Assigning Grades ---");
        gradeManager.assignGrade("F001", "S001", "CS101", "A");
        gradeManager.assignGrade("F001", "S002", "CS101", "B");
        gradeManager.assignGrade("F002", "S003", "SE101", "A");
        gradeManager.assignGrade("F001", "S001", "CS201", "B+");

        // ===== DISPLAY GRADES AND GPA =====
        System.out.println("\n--- Student Grades and GPA ---");
        gradeManager.displayStudentGrades("S001");
        gradeManager.displayStudentGPA("S001");

        gradeManager.displayStudentGrades("S002");
        gradeManager.displayStudentGPA("S002");

        gradeManager.displayStudentGrades("S003");
        gradeManager.displayStudentGPA("S003");

        // ===== DISPLAY ALL INFORMATION =====
        System.out.println("\n--- Summary Information ---");
        personManager.listAllStudents();
        personManager.listAllFaculty();
        courseManager.listAllCourses();

        System.out.println("\n========== END OF PROGRAM ==========");
    }
}
