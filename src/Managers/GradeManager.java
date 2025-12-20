package Managers;

import Models.Student;
import Models.Faculty;
import Models.Course;
import java.sql.*;

public class GradeManager {
    private PersonManager personManager;
    private CourseManager courseManager;

    public GradeManager(PersonManager pm, CourseManager cm) {
        this.personManager = pm;
        this.courseManager = cm;
    }

    // --------------------------------------------------------
    // UPDATE (Assign Grade in DB)
    // --------------------------------------------------------
    public void assignGrade(String facultyId, String studentId, String courseCode, String grade) {
        // 1. Verify Faculty exists (Security check)
        Faculty faculty = personManager.findFacultyById(facultyId);
        if (faculty == null) {
            System.out.println("Error: Faculty " + facultyId + " not found.");
            return;
        }

        // 2. Update the Grade in the Enrollment Table
        // Matches Manual Requirement: UPDATE query
        String sql = "UPDATE enrollment SET grade = ? WHERE student_id = ? AND course_code = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, grade);
            stmt.setString(2, studentId);
            stmt.setString(3, courseCode);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Database: Grade '" + grade + "' assigned to " + studentId + " for " + courseCode);
            } else {
                System.out.println("Error: Student is not enrolled in this course.");
            }

        } catch (SQLException e) {
            System.out.println("Grading Error: " + e.getMessage());
        }
    }

    // --------------------------------------------------------
    // READ (View Grades from DB)
    // --------------------------------------------------------
    public void displayStudentGrades(String studentId) {
        // Matches Manual Requirement: VIEW GRADES
        String sql = "SELECT course_code, grade FROM enrollment WHERE student_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\nTranscript for Student: " + studentId);
            boolean found = false;
            while (rs.next()) {
                found = true;
                String c = rs.getString("course_code");
                String g = rs.getString("grade");
                System.out.println("   Course: " + c + " | Grade: " + g);
            }
            if (!found) System.out.println("   (No grades found)");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --------------------------------------------------------
    // CALCULATE (GPA from DB Data)
    // --------------------------------------------------------
    public void displayStudentGPA(String studentId) {
        // Matches Manual Requirement: CALCULATE GPA
        String sql = "SELECT grade FROM enrollment WHERE student_id = ? AND grade != 'NA'";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            double totalPoints = 0.0;
            int count = 0;

            while (rs.next()) {
                String g = rs.getString("grade");
                totalPoints += convertGradeToPoints(g);
                count++;
            }

            if (count > 0) {
                double gpa = totalPoints / count;
                System.out.println("GPA for " + studentId + ": " + String.format("%.2f", gpa));
            } else {
                System.out.println("GPA for " + studentId + ": 0.00 (No graded courses)");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Helper for GPA
    private double convertGradeToPoints(String grade) {
        switch (grade.toUpperCase()) {
            case "A": return 4.0;
            case "B+": return 3.5;
            case "B": return 3.0;
            case "C+": return 2.5;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }
}