package mypack;

public class Student {
    private String name;       // Accessible only inside this class
    public int rollNumber;     // Accessible from other packages

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll number: " + rollNumber);
    }
}
