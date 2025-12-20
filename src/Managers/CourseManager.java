package Managers;

import Models.Course;
import java.sql.*;
import java.util.ArrayList; // Kept just in case imports are needed

public class CourseManager {

    // --------------------------------------------------------
    // CREATE (Insert into DB)
    // --------------------------------------------------------
    public Course createCourse(String code, String title, int creditHours, int capacity) {
        // Matches Manual Requirement: INSERT Query [cite: 88, 109]
        String sql = "INSERT INTO courses (course_code, course_name, credits, capacity) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            stmt.setString(2, title);
            stmt.setInt(3, creditHours);
            stmt.setInt(4, capacity);

            stmt.executeUpdate();
            System.out.println("Database: Created course " + code);

        } catch (SQLException e) {
            if(e.getErrorCode() == 1062) {
                System.out.println("ℹCourse already exists in DB: " + code);
            } else {
                System.out.println("Error creating course: " + e.getMessage());
            }
        }
        // Return the object so main.java can use it immediately
        return new Course(code, title, creditHours, capacity);
    }

    // --------------------------------------------------------
    // READ (Select from DB)
    // --------------------------------------------------------
    public Course findCourseByCode(String code) {
        // Matches Manual Requirement: SEARCH
        String sql = "SELECT * FROM courses WHERE course_code = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Course(
                        rs.getString("course_code"),
                        rs.getString("course_name"),
                        rs.getInt("credits"),
                        rs.getInt("capacity")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Not found
    }

    public void listAllCourses() {
        // Matches Manual Requirement: SELECT
        String sql = "SELECT * FROM courses";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- All Courses (Fetched from Database) ---");
            while (rs.next()) {
                String code = rs.getString("course_code");
                String title = rs.getString("course_name");
                int credits = rs.getInt("credits");
                int cap = rs.getInt("capacity");
                // Note: Enrolled count would technically require a JOIN or separate query,
                // but for simple display, we just show the static info
                System.out.println("  " + code + " | " + title + " | Credits: " + credits + " | Cap: " + cap);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --------------------------------------------------------
    // UTILITY (Count)
    // --------------------------------------------------------
    public int getTotalCourses() {
        String sql = "SELECT COUNT(*) AS total FROM courses";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}