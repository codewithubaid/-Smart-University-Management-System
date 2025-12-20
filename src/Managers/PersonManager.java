package Managers;

import Models.Student;
import Models.Faculty;
import java.sql.*;
import java.util.ArrayList; // Kept only if other parts of your code mistakenly import it

public class PersonManager {

    // --------------------------------------------------------
    // STUDENT OPERATIONS (Database)
    // --------------------------------------------------------

    // Add a student -> SAVES TO DATABASE
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (id, name, email, phone, program) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, s.getId());
            stmt.setString(2, s.getName());
            stmt.setString(3, s.getEmail());
            stmt.setString(4, s.getPhone());
            stmt.setString(5, s.getProgram());

            stmt.executeUpdate();
            System.out.println("Database: Added student " + s.getName());

        } catch (SQLException e) {
            // Error 1062 is "Duplicate Entry" - expected if running main multiple times
            if(e.getErrorCode() == 1062) {
                System.out.println("ℹStudent already exists in DB: " + s.getName());
            } else {
                System.out.println("Error adding student: " + e.getMessage());
            }
        }
    }

    // Find student by ID -> LOADS FROM DATABASE
    public Student findStudentById(String id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Reconstruct the Student object from the DB data
                return new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("program")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Not found
    }

    // List all students -> READS FROM DATABASE
    public void listAllStudents() {
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n---All Students (Fetched from Database) ---");
            while (rs.next()) {
                System.out.println("  ID: " + rs.getString("id") + " | Name: " + rs.getString("name") + " | Program: " + rs.getString("program"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --------------------------------------------------------
    // FACULTY OPERATIONS (Database)
    // --------------------------------------------------------

    // Add faculty -> SAVES TO DATABASE
    public void addFaculty(Faculty f) {
        String sql = "INSERT INTO faculty (id, name, email, phone, department, salary) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getId());
            stmt.setString(2, f.getName());
            stmt.setString(3, f.getEmail());
            stmt.setString(4, f.getPhone());
            stmt.setString(5, f.getDepartment());
            stmt.setDouble(6, f.getSalary());

            stmt.executeUpdate();
            System.out.println("Database: Added faculty " + f.getName());

        } catch (SQLException e) {
            if(e.getErrorCode() == 1062) {
                System.out.println("Faculty already exists in DB: " + f.getName());
            } else {
                System.out.println("Error adding faculty: " + e.getMessage());
            }
        }
    }

    // Find faculty by ID -> LOADS FROM DATABASE
    public Faculty findFacultyById(String id) {
        String sql = "SELECT * FROM faculty WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Faculty(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // List all faculty -> READS FROM DATABASE
    public void listAllFaculty() {
        String sql = "SELECT * FROM faculty";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n---All Faculty (Fetched from Database) ---");
            while (rs.next()) {
                System.out.println("  ID: " + rs.getString("id") + " | Name: " + rs.getString("name") + " | Dept: " + rs.getString("department"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}