import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            while (true) {
                System.out.println("\n1. Insert");
                System.out.println("2. Display");
                System.out.println("3. Update marks");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");

                int choice = input.nextInt();

                switch (choice) {
                    case 1:
                        insertStudent(connection, input);
                        break;
                    case 2:
                        displayStudents(connection);
                        break;
                    case 3:
                        updateStudent(connection, input);
                        break;
                    case 4:
                        deleteStudent(connection, input);
                        break;
                    case 5:
                        System.out.println("Program ended.");
                        input.close();
                        return;
                    default:
                        System.out.println("Please choose 1 to 5.");
                }
            }

        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }

        input.close();
    }

    static void insertStudent(Connection connection, Scanner input)
            throws Exception {
        System.out.print("Enter GR number: ");
        int grno = input.nextInt();
        input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter marks: ");
        double marks = input.nextDouble();

        String sql = "INSERT INTO Student (grno, name, marks) VALUES (?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, grno);
            statement.setString(2, name);
            statement.setDouble(3, marks);

            System.out.println("Rows inserted: " + statement.executeUpdate());
        }
    }

    static void displayStudents(Connection connection) throws Exception {
        String sql = "SELECT grno, name, marks FROM Student";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                System.out.println(
                        result.getInt("grno") + " | "
                        + result.getString("name") + " | "
                        + result.getDouble("marks"));
            }
        }
    }

    static void updateStudent(Connection connection, Scanner input)
            throws Exception {
        System.out.print("Enter GR number to update: ");
        int grno = input.nextInt();

        System.out.print("Enter new marks: ");
        double marks = input.nextDouble();

        String sql = "UPDATE Student SET marks = ? WHERE grno = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, marks);
            statement.setInt(2, grno);

            System.out.println("Rows updated: " + statement.executeUpdate());
        }
    }

    static void deleteStudent(Connection connection, Scanner input)
            throws Exception {
        System.out.print("Enter GR number to delete: ");
        int grno = input.nextInt();

        String sql = "DELETE FROM Student WHERE grno = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, grno);

            System.out.println("Rows deleted: " + statement.executeUpdate());
        }
    }
}