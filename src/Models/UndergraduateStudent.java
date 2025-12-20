package Models;

// Represents an undergraduate student
public class UndergraduateStudent extends Student {
    private int year;  // 1, 2, 3, or 4

    public UndergraduateStudent(String id, String name, String email, String phone, String program, int year) {
        super(id, name, email, phone, program);
        this.year = year;
    }

    public int getYear() { 
        return year; 
    }

    // Display undergraduate-specific info
    public void displayInfo() {
        System.out.println("Undergraduate Student: " + getName() + " | ID: " + getId() + 
                         " | Program: " + getProgram() + " | Year: " + year);
    }
}
