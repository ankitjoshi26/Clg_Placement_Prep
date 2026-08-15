// Pascal's Triangle is a triangular arrangement where:

// Every row starts and ends with 1.
// Every middle element is the sum of the two elements directly above it.

// For 5 rows:

//         1
//        1 1
//       1 2 1
//      1 3 3 1
//     1 4 6 4 1

import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            // Print spaces
            for (int space = 0; space < n - i - 1; space++) {
                System.out.print(" ");
            }

            int value = 1;

            for (int j = 0; j <= i; j++) {
                System.out.print(value + " ");

                value = value * (i - j) / (j + 1);
            }

            System.out.println();
        }

        sc.close();
    }
}


// Time Complexity: O(n²)
// Space Complexity: O(1).