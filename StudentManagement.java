import java.util.Scanner;

class Student {
    static final int SUBJECT_COUNT = 5;

    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    double calculatePercentage() {
        return calculateTotal() / (double) SUBJECT_COUNT;
    }

    void displayResult() {
        System.out.println("\nName: " + name);
        System.out.println("Total: " + calculateTotal() + " / 500");
        System.out.printf("Percentage: %.2f%%%n", calculatePercentage());
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        int[] marks = new int[Student.SUBJECT_COUNT];
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = input.nextInt();
        }

        Student student = new Student(name, marks);
        student.displayResult();

        input.close();
    }
}
