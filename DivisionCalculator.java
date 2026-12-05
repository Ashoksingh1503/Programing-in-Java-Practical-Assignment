import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter the first whole number: ");
            int first = input.nextInt();

            System.out.print("Enter the second whole number: ");
            int second = input.nextInt();

            int result = first / second;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (InputMismatchException e) {
            System.out.println("Please enter whole numbers only.");
        } catch (Exception e) {
            System.out.println("Something went wrong.");
        } finally {
            input.close();
            System.out.println("Division program finished.");
        }
    }
}
