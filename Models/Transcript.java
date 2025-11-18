package Models;

import java.util.HashMap;
import java.util.Map;

// Note: This class is now deprecated. Student class handles grades directly.
// Keeping it for backward compatibility only.
public class Transcript {
    private Map<String, String> grades = new HashMap<>();

    public void addGrade(String courseCode, String grade) {
        grades.put(courseCode, grade);
    }

    public Map<String, String> getGrades() {
        return new HashMap<>(grades);
    }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        double total = 0;
        int count = 0;
        for (String g : grades.values()) {
            switch (g.toUpperCase()) {
                case "A": total += 4.0; break;
                case "B": total += 3.0; break;
                case "C": total += 2.0; break;
                case "D": total += 1.0; break;
                default: total += 0.0;
            }
            count++;
        }
        return count == 0 ? 0.0 : total / count;
    }
}
