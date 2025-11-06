
import models.*;

public class Main {
    public static void main(String[] args) {

        // Create Faculty
        Faculty f1 = new Faculty("F01", "Dr. Ahmed", "ahmed@uni.com", "1111", 80000, "Computer Science");

        // Create Courses
        UndergraduateCourse c1 = new UndergraduateCourse("CS101", "Intro to Programming", 3, 50, f1);
        GraduateCourse c2 = new GraduateCourse("CS501", "Advanced Algorithms", 4, 30, f1);

        // Create Student
        Student s1 = new Student("S01", "Ali", "ali@uni.com", "2222");

        // Create Department
        Department d1 = new Department("Computer Science");
        d1.assignFaculty(f1, f1);
        d1.offerCourse(c1);
        d1.offerCourse(c2);
        d1.showDepartmentInfo();

        // Enrollment and Grading
        EnrollmentSystem enrollSys = new EnrollmentSystem();
        GradeSystem gradeSys = new GradeSystem();

        enrollSys.enrollStudentInCourse(s1, c1);
        enrollSys.enrollStudentInCourse(s1, c2);
        s1.viewSchedule();

        gradeSys.assignGrade(s1, "CS101", "A");
        gradeSys.calculateGPA(s1);
    }
}
