package Managers;

import java.util.ArrayList;
import java.util.List;
import Models.*;

// Simplified: This manager is not used in the basic system
// For beginners, departments are not required
public class DepartmentManager {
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

        for (Department d : departments) System.out.println(d);
    }
}
