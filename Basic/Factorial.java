// The factorial of a number n is the product of all positive integers from 1 to n.

// Formula: n! = n × (n-1) × ... × 2 × 1

// Example:
// 5! = 5 × 4 × 3 × 2 × 1 = 120

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }

        System.out.println("Factorial of " + num + " = " + factorial);

        sc.close();
    }
}


// Time Complexity: O(n)
// Space Complexity: O(1)