package Models;

import java.util.ArrayList;
import java.util.List;

// Represents a course
public class Course {
    private String code;
    private String title;
    private int creditHours;
    private int capacity;
    private List<String> studentIds = new ArrayList<>();

    public Course(String code, String title, int creditHours, int capacity) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.capacity = capacity;
    }

    public String getCode() { 
        return code; 
    }
    
    public String getTitle() { 
        return title; 
    }
    
    public int getCreditHours() { 
        return creditHours; 
    }
    
    public int getCapacity() { 
        return capacity; 
    }
    
    public int getEnrolledCount() {
        return studentIds.size();
    }

    // Add a student if there is space
    public boolean addStudent(String studentId) {
        if (studentIds.size() < capacity && !studentIds.contains(studentId)) {
            studentIds.add(studentId);
            return true;
        }
        return false;
    }

    // Remove a student
    public void removeStudent(String studentId) {
        studentIds.remove(studentId);
    }

    public List<String> getStudentIds() {
        return new ArrayList<>(studentIds);
    }
    
    public void displayInfo() {
        System.out.println("Code: " + code + ", Title: " + title + ", Credits: " + creditHours + 
                           ", Capacity: " + capacity + ", Enrolled: " + studentIds.size());
    }
}
