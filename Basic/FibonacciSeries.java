// The Fibonacci series is a sequence where each number is the sum of the previous two numbers.

// Example:

// 0 1 1 2 3 5 8 13 21 ...

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the range: ");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        sc.close();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)