// Part 1: Basics & Type Casting Assignments (Pages 14 & 22)
import java.util.Scanner;

public class Part1_Basics_Tasks {
    // Task 1 (Page 14): Type Casting Demo (fixed missing cast on line 12)
    public static void typeCastingDemo() {
        byte x;
        int a = 270;
        double b = 128.128;

        x = (byte) a;
        System.out.println("a and x: " + a + " " + x);
        a = (int) b;
        System.out.println("b and a: " + b + " " + a);
        x = (byte) b; // Fixed cast
        System.out.println("b and x: " + b + " " + x);
    }

    // Task 2 (Page 22): Sum, Product, Difference, Quotient of two integers
    public static void twoIntegersOperations(Scanner input) {
        System.out.print("Enter two integers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Quotient: " + (num2 != 0 ? ((double) num1 / num2) : "Undefined"));
    }

    // Task 3 (Page 22): Average of three integers
    public static void averageOfThree(Scanner input) {
        System.out.print("Enter three integers: ");
        int a = input.nextInt(), b = input.nextInt(), c = input.nextInt();
        System.out.println("Average: " + ((a + b + c) / 3.0));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        typeCastingDemo();
        twoIntegersOperations(input);
        averageOfThree(input);
        input.close();
    }
}
