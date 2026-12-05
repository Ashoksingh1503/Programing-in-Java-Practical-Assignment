First, create the database and table in MySQL:

CREATE DATABASE college;

USE college;

CREATE TABLE Student (
    grno INT PRIMARY KEY,
    name VARCHAR(100),
    marks DOUBLE
);

Add the MySQL Connector/J driver to your Java project. Then save this as JDBCStudentRecord.java:

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBCStudentRecord {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "your_password";

        Scanner input = new Scanner(System.in);

        System.out.print("Enter GR number: ");
        int grno = input.nextInt();
        input.nextLine(); // Consume the leftover newline

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter marks: ");
        double marks = input.nextDouble();

        String sql = "INSERT INTO Student (grno, name, marks) VALUES (?, ?, ?)";

        try (Connection connection =
                     DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, grno);
            statement.setString(2, name);
            statement.setDouble(3, marks);

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }

        input.close();
    }
}

