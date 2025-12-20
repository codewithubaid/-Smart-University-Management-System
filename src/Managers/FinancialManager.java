package Managers;

import java.sql.*;

public class FinancialManager {

    // Calculates tuition: $100 per credit hour for all enrolled courses
    public void generateStudentInvoice(String studentId) {
        String sql = "SELECT c.credits, c.course_name FROM enrollment e " +
                "JOIN courses c ON e.course_code = c.course_code " +
                "WHERE e.student_id = ?";

        System.out.println("\n--- FINANCE INVOICE: " + studentId + " ---");

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            int totalCredits = 0;
            boolean found = false;

            while (rs.next()) {
                found = true;
                int credits = rs.getInt("credits");
                String name = rs.getString("course_name");
                System.out.println("   Item: " + name + " (" + credits + " Cr) - $" + (credits * 50));
                totalCredits += credits;
            }

            if (found) {
                double totalFee = totalCredits * 50.0;
                System.out.println("   -----------------------------");
                System.out.println("   TOTAL TUITION DUE: $" + totalFee);
            } else {
                System.out.println("   (No enrollments found for billing)");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}