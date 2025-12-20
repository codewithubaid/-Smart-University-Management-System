package Managers;

import java.util.ArrayList;
import java.util.List;
import Models.*;

public class DepartmentManager {
    // Storing departments as Strings for the simplified version
    private List<String> departments = new ArrayList<>();

    public void createDepartment(String code, String name) {
        departments.add(code + " - " + name);
        System.out.println("Created department: " + code);
    }

    public void listDepartments() {
        System.out.println("\n--- Departments ---");
        for (String d : departments) {
            System.out.println("  " + d);
        }
    }
}