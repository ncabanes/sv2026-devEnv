/*
Create a Java program that asks the user for a number from 1 to 10 and displays 
its name in English, followed by "even" or "odd." For example, if the user 
enters the number 5, your program should respond with "Five (odd)." If the user 
enters an invalid number (such as 14 or -5), it should respond with "I don't 
know that number." You may use either "if" or "switch" statements to handle the 
number names, at your discretion. The logic for determining whether a number is 
even or odd must be implemented twice within the same program: first using an 
"if" statement, and then using a "switch" statement.
*/

import java.util.Scanner;

public class NumberNameAndParity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name, parity;

        System.out.print("Enter a number from 1 to 10: ");
        int number = scanner.nextInt();

        if (number < 1 || number > 10) {
            System.out.println("I don't know that number.");
        }
        else {
            switch (number) {
                case 1: name = "One"; break;
                case 2: name = "Two"; break;
                case 3: name = "Three"; break;
                case 4: name = "Four"; break;
                case 5: name = "Five"; break;
                case 6: name = "Six"; break;
                case 7: name = "Seven"; break;
                case 8: name = "Eight"; break;
                case 9: name = "Nine"; break;
                case 10: name = "Ten"; break;
                default: name = ""; break; // Only to avoid "no value" comp. err.
            }


            // Parity + if, version 1
            if ((number == 2) || (number == 4) || (number == 6) 
                    || (number == 8) || (number == 10)) {
                parity = "even";
            } else {
                parity = "odd";
            }
            
            
            // Parity + if, version 2
            if (number % 2 == 0) {
                parity = "even";
            } else {
                parity = "odd";
            }
            
            System.out.println(name + " (" + parity + ").");

            // Parity + switch, version 1
            switch (number) {
                case 2:
                case 4:
                case 6:
                case 8:
                case 10:
                    parity = "even";
                    break;
                default:
                    parity = "odd";
                    break;
            }
            
            // Parity + switch, version 2
            switch (number % 2) {
                case 0:
                    parity = "even";
                    break;
                default:
                    parity = "odd";
                    break;
            }
            
            System.out.println(name + " (" + parity + ").");
        }

        scanner.close();
    }
}
