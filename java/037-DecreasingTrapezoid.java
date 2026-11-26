/*

Write a program that asks for a width (for the shorter base) and a height, as 
well as a character, and displays a trapezoid that decreases in size, like 
this:

Enter the desired shorter width: 5
Enter the desired height: 3
Enter the character: *

*********
 *******
  *****
*/

import java.util.Scanner;

public class DecreasingTrapezoid {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the desired shorter width: ");
        int shorterWidth = scanner.nextInt();

        System.out.print("Enter the desired height: ");
        int height = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the character: ");
        String symbol = scanner.nextLine();

        System.out.println();

        int spaces = 0;
        int chars = shorterWidth + 2 * (height - 1);

        for (int row = 1; row <= height; row++) {
            for (int s = 0; s < spaces; s++) {
                System.out.print(" ");
            }

            for (int c = 0; c < chars; c++) {
                System.out.print(symbol);
            }

            System.out.println();

            spaces++;
            chars -= 2;
        }

        scanner.close();
    }
}
