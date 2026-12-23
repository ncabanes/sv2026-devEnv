/*
Counting in the sand

Input
The input will consist of different numbers greater than 0 and
that will never be greater than 1,000, each on a separate line.

The input ends with a 0, which should not be processed.

Output
For each number, its base-1 encoding should be written on a separate line.

Example input
1
4
6
0

Example output
1
1111
111111
*/

// Solution by: Carlos

import java.util.Scanner;

public class CountingInTheSand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        while (n != 0) {
            for (int i = 0; i < n; i++) {
                System.out.print('1');
            }
            System.out.println();

            n = sc.nextInt();
        }
    }
}
