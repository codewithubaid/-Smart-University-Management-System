package Managers;

import Models.Student;
import Models.Faculty;
import Models.Course;

// Manages grades for students
public class GradeManager {
    private PersonManager personManager;
    private CourseManager courseManager;

    public GradeManager(PersonManager pm, CourseManager cm) {
        this.personManager = pm;
        this.courseManager = cm;
    }

    // Faculty assigns a grade to a student
    public void assignGrade(String facultyId, String studentId, String courseCode, String grade) {
        Faculty faculty = personManager.findFacultyById(facultyId);
        Student student = personManager.findStudentById(studentId);
        Course course = courseManager.findCourseByCode(courseCode);
        
        if (faculty == null) {
            System.out.println("Error: Faculty not found.");
            return;
        }
        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }
        if (course == null) {
            System.out.println("Error: Course not found.");
            return;
        }
        
        student.addGrade(courseCode, grade);
    }

    // Display a student's grades
    public void displayStudentGrades(String studentId) {
        Student student = personManager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }
        student.printGrades();
    }

    // Calculate and display GPA for a student
    public void displayStudentGPA(String studentId) {
        Student student = personManager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: Student not found.");
            return;
        }
        System.out.println(student.getName() + "'s GPA: " + String.format("%.2f", student.calculateGPA()));
    }
}
