class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    void displayDetails() {
        System.out.println("Manager");
        super.displayDetails();
    }
}

class Developer extends Employee {
    Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    void displayDetails() {
        System.out.println("Developer");
        super.displayDetails();
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee manager = new Manager("Anita", 60000);
        Employee developer = new Developer("Rahul", 50000);

        manager.displayDetails();
        System.out.println();

        developer.displayDetails();
    }
}
