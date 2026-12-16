/*
Ask the user for their name. 

If it does not start with "Mr. ", then add "Mr. / Mrs." 
at the beginning of it.

Display "Hello " and the edited name.
*/

import java.util.Scanner;

public class Starts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String name;
        
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
        
        if (! name.startsWith("Mr. "))
            name = "Mr./Mrs. " + name;
        
        System.out.println("Hello, " + name);
    }
}

