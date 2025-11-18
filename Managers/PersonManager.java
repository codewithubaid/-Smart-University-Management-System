package Managers;

import java.util.ArrayList;
import java.util.List;
import Models.*;

// Manages all people (students and faculty)
public class PersonManager {
    private List<Student> students = new ArrayList<>();
    private List<Faculty> faculty = new ArrayList<>();

    // Add a student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Added student: " + student.getName());
    }

    // Add a faculty member
    public void addFaculty(Faculty member) {
        faculty.add(member);
        System.out.println("Added faculty: " + member.getName());
    }

    // Find student by ID
    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    // Find faculty by ID
    public Faculty findFacultyById(String id) {
        for (Faculty f : faculty) {
            if (f.getId().equals(id)) return f;
        }
        return null;
    }

    // Display all students
    public void listAllStudents() {
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            System.out.println("  " + s.getId() + " | " + s.getName() + " | " + s.getProgram());
        }
    }

    // Display all faculty
    public void listAllFaculty() {
        System.out.println("\n--- All Faculty ---");
        for (Faculty f : faculty) {
            System.out.println("  " + f.getId() + " | " + f.getName() + " | " + f.getDepartment());
        }
    }
}
