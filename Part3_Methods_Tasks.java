// Part 3: Methods Assignments (Page 44)
import java.util.Scanner;

public class Part3_Methods_Tasks {
    // Task 1: Fahrenheit to Celsius
    public static double toCelsius(double fahrenheit) {
        return (5.0 / 9.0) * (fahrenheit - 32);
    }

    // Task 2: Greatest Common Divisor (GCD)
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Task 3: MinFinder (modified from MaxFinder)
    public static double min(double n1, double n2, double n3) {
        double minimum = n1;
        if (n2 < minimum) minimum = n2;
        if (n3 < minimum) minimum = n3;
        return minimum;
    }

    // Task 4: Reverse digits of an integer
    public static int reverseDigits(int number) {
        int sign = (number < 0) ? -1 : 1, n = Math.abs(number), rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return sign * rev;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Fahrenheit: ");
        System.out.printf("Celsius: %.2f%n", toCelsius(input.nextDouble()));

        System.out.print("Enter two integers for GCD: ");
        System.out.println("GCD: " + gcd(input.nextInt(), input.nextInt()));

        System.out.print("Enter three numbers for MinFinder: ");
        System.out.println("Min: " + min(input.nextDouble(), input.nextDouble(), input.nextDouble()));

        System.out.print("Enter integer to reverse: ");
        System.out.println("Reversed: " + reverseDigits(input.nextInt()));
        input.close();
    }
}
