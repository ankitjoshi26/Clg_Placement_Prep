package Numbers;

import java.util.Scanner;

public class LargestOfThreeUsingBinaryMinus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int largest;

        if (a - b >= 0 && a - c >= 0) {
            largest = a;
        } else if (b - a >= 0 && b - c >= 0) {
            largest = b;
        } else {
            largest = c;
        }

        System.out.println("Largest number = " + largest);

        sc.close();
    }
}