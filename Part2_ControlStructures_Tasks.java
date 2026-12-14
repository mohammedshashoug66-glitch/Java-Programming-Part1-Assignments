// Part 2: Control Structures & Loops Assignments (Page 35)
import java.util.Scanner;

public class Part2_ControlStructures_Tasks {
    public static void pattern1Stars() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    public static void pattern2Repeated() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) System.out.print(i);
            System.out.println();
        }
    }

    public static void pattern3Palindrome() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j);
            for (int j = i - 1; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }

    public static void pattern4Binary() {
        for (int i = 1; i <= 4; i++) {
            int bit = (i % 2 == 1) ? 1 : 0;
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(bit);
                bit = 1 - bit;
            }
            System.out.println();
        }
    }

    public static int reverseNumber(int num) {
        int sign = (num < 0) ? -1 : 1, n = Math.abs(num), rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return sign * rev;
    }

    public static void main(String[] args) {
        pattern1Stars();
        pattern2Repeated();
        pattern3Palindrome();
        pattern4Binary();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to reverse: ");
        System.out.println("Reversed: " + reverseNumber(input.nextInt()));
        input.close();
    }
}
