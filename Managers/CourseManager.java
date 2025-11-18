package Managers;

import java.util.ArrayList;
import java.util.List;
import Models.*;

// Manages all courses
public class CourseManager {
    private List<Course> courses = new ArrayList<>();

    // Create and add a new course
    public Course createCourse(String code, String title, int creditHours, int capacity) {
        Course course = new Course(code, title, creditHours, capacity);
        courses.add(course);
        System.out.println("Created course: " + code + " - " + title);
        return course;
    }

    // Find a course by code
    public Course findCourseByCode(String code) {
        for (Course c : courses) {
            if (c.getCode().equals(code)) return c;
        }
        return null;
    }

    // Display all courses
    public void listAllCourses() {
        System.out.println("\n--- All Courses ---");
        for (Course c : courses) {
            System.out.println("  " + c.getCode() + " | " + c.getTitle() + " | Credits: " + 
                             c.getCreditHours() + " | Enrolled: " + c.getEnrolledCount() + "/" + c.getCapacity());
        }
    }

    // Get total number of courses
    public int getTotalCourses() {
        return courses.size();
    }
}
