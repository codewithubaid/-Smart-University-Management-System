package Models;

import interfaces.Researchable;

public class PhDStudent extends Student implements Researchable {
    private String researchArea;

    public PhDStudent(String id, String name, String email, String phone, String program, String researchArea) {
        super(id, name, email, phone, program);
        this.researchArea = researchArea;
    }

    public String getResearchArea() { return researchArea; }


    public void publishPaper(String title) {
        System.out.println(getName() + " published paper: " + title);
    }


    public void conductResearch(String topic) {
        System.out.println(getName() + " is researching: " + topic);
    }


    public void applyForGrant(String grantName) {
        System.out.println(getName() + " applied for grant: " + grantName);
    }


    public void register() {
        System.out.println("PhD Student " + getName() + " registered in research area: " + researchArea);
    }


    public String getRole() {
        return "PhD Student";
    }
}
