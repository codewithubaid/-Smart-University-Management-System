package Models;

import java.util.ArrayList;
import java.util.List;

// Note: This class is now deprecated. Course class handles student enrollment directly.
// Keeping it for backward compatibility only.
public class EnrollmentRecord {
    private List<String> courses = new ArrayList<>();

    public void addCourse(String courseCode) {
        if (!courses.contains(courseCode)) courses.add(courseCode);
    }

    public void removeCourse(String courseCode) {
        courses.remove(courseCode);
    }

    public List<String> getCourses() {
        return new ArrayList<>(courses);
    }
}
