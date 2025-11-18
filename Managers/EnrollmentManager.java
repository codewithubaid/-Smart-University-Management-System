package Managers;

import Models.Course;
import Models.Student;

// Manages course enrollments
public class EnrollmentManager {
    private CourseManager courseManager;
    private PersonManager personManager;

    public EnrollmentManager(CourseManager cm, PersonManager pm) {
        this.courseManager = cm;
        this.personManager = pm;
    }

    // Enroll a student in a course
    public boolean enrollStudent(String studentId, String courseCode) {
        Student student = personManager.findStudentById(studentId);
        Course course = courseManager.findCourseByCode(courseCode);
        
        if (student == null) {
            System.out.println("Error: Student not found.");
            return false;
        }
        if (course == null) {
            System.out.println("Error: Course not found.");
            return false;
        }
        
        // Try to add student to course
        if (course.addStudent(studentId)) {
            System.out.println(student.getName() + " enrolled in " + courseCode);
            return true;
        } else {
            System.out.println("Error: Course is full or student already enrolled.");
            return false;
        }
    }

    // Drop a student from a course
    public boolean dropStudent(String studentId, String courseCode) {
        Student student = personManager.findStudentById(studentId);
        Course course = courseManager.findCourseByCode(courseCode);
        
        if (student == null || course == null) {
            System.out.println("Error: Student or course not found.");
            return false;
        }
        
        course.removeStudent(studentId);
        System.out.println(student.getName() + " dropped " + courseCode);
        return true;
    }
}
