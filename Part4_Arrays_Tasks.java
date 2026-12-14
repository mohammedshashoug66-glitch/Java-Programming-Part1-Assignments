// Part 4: Arrays Assignments (Page 54)
import java.util.Arrays;
import java.util.Scanner;

public class Part4_Arrays_Tasks {
    // Task 1: Copy one array to another
    public static int[] copyArray(int[] src) {
        int[] dest = new int[src.length];
        for (int i = 0; i < src.length; i++) dest[i] = src[i];
        return dest;
    }

    // Task 2: Simple Stack using an array
    static class ArrayStack {
        private final int[] data;
        private int top = -1;
        ArrayStack(int cap) { data = new int[cap]; }
        void push(int v) { if (top < data.length - 1) data[++top] = v; }
        int pop() { return top >= 0 ? data[top--] : -1; }
        int peek() { return top >= 0 ? data[top] : -1; }
    }

    // Task 3: Reverse an array
    public static void reverseArray(int[] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
        }
    }

    // Task 4: Search an element in an array
    public static int searchArray(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
        return -1;
    }

    // Task 5: Matrix Transpose
    public static void matrixTranspose(Scanner input) {
        System.out.print("Enter rows and columns: ");
        int r = input.nextInt(), c = input.nextInt();
        int[][] m = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) m[i][j] = input.nextInt();

        System.out.println("Transpose:");
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) System.out.print(m[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println("Copied: " + Arrays.toString(copyArray(nums)));

        ArrayStack stack = new ArrayStack(5);
        stack.push(10); stack.push(20);
        System.out.println("Stack peek: " + stack.peek() + ", pop: " + stack.pop());

        reverseArray(nums);
        System.out.println("Reversed: " + Arrays.toString(nums));
        System.out.println("Index of 30: " + searchArray(nums, 30));

        Scanner input = new Scanner(System.in);
        matrixTranspose(input);
        input.close();
    }
}
