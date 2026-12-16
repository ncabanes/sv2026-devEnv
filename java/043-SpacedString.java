/*
Ask the user for their name and display it 
with an extra blank space after each letter.
*/

import java.util.Scanner;

public class SpacedString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        for (int i = 0; i < name.length(); i++)
        {
            System.out.print(name.charAt(i) + " "); 
        }
        
        scanner.close();
    }
}
