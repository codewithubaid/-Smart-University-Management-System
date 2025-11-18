package Models;

// Base class for all people in the university
public class Person {
    private String id;
    private String name;
    private String email;
    private String phone;

    public Person(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public String getPhone() { 
        return phone; 
    }
    
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email + ", Phone: " + phone);
    }
}
