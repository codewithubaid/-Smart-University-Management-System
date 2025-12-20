package Managers;

import Models.Course;
import Models.Student;
import java.sql.*;

public class EnrollmentManager {
    private CourseManager courseManager;
    private PersonManager personManager;

    // Constructor keeps the same signature so main.java doesn't break
    public EnrollmentManager(CourseManager cm, PersonManager pm) {
        this.courseManager = cm;
        this.personManager = pm;
    }

    // Enroll a student -> SAVES TO DATABASE TABLE 'enrollment'
    public boolean enrollStudent(String studentId, String courseCode) {
        // 1. Validation (Optional but good for Viva): Check if Student & Course exist in DB
        Student s = personManager.findStudentById(studentId);
        Course c = courseManager.findCourseByCode(courseCode);

        if (s == null) {
            System.out.println("Error: Student " + studentId + " not found in DB.");
            return false;
        }
        if (c == null) {
            System.out.println("Error: Course " + courseCode + " not found in DB.");
            return false;
        }

        // 2. Insert into Enrollment Table
        String sql = "INSERT INTO enrollment (student_id, course_code, grade) VALUES (?, ?, 'NA')";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            stmt.setString(2, courseCode);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Database: Enrolled " + s.getName() + " in " + c.getTitle());
                return true;
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry code
                System.out.println("Student already enrolled: " + s.getName() + " in " + courseCode);
            } else {
                System.out.println("Enrollment Failed: " + e.getMessage());
            }
        }
        return false;
    }

    // Drop a student -> DELETES FROM DATABASE
    public boolean dropStudent(String studentId, String courseCode) {
        String sql = "DELETE FROM enrollment WHERE student_id = ? AND course_code = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            stmt.setString(2, courseCode);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Database: Dropped student " + studentId + " from " + courseCode);
                return true;
            } else {
                System.out.println("Record not found to drop.");
            }

        } catch (SQLException e) {
            System.out.println("Drop Failed: " + e.getMessage());
        }
        return false;
    }
}