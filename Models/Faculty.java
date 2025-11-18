package Models;

// Represents a faculty member (professor or lecturer)
public class Faculty extends Person {
    private String department;
    private double salary;

    public Faculty(String id, String name, String email, String phone, String department, double salary) {
        super(id, name, email, phone);
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() { 
        return department; 
    }
    
    public double getSalary() { 
        return salary; 
    }

    // Assign a grade to a student
    public void assignGrade(String studentId, String courseCode, String grade) {
        System.out.println(getName() + " assigned grade " + grade + " to student " + studentId + " in " + courseCode);
    }

    // Hold office hours
    public void holdOfficeHours() {
        System.out.println(getName() + " is holding office hours.");
    }

    // Give a salary raise
    public void giveSalaryRaise(double amount) {
        salary += amount;
        System.out.println(getName() + " received salary raise: $" + amount + ". New salary: $" + salary);
    }

    // Display faculty info
    public void displayInfo() {
        System.out.println("Faculty: " + getName() + " | ID: " + getId() + " | Department: " + department);
        System.out.println("Email: " + getEmail() + " | Phone: " + getPhone() + " | Salary: $" + salary);
    }
}
