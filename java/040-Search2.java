/*
Prepare an array with the number of days in each month 
(31, 28, 21, 30, …)
Ask the user for a number of days and answer if any
month has that number of days.
*/

import java.util.Scanner;

public class Search2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean found = false;
        
        byte[] daysInAMonth = { 31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31 };

        System.out.print("Enter number of days to search: ");
        byte days = scanner.nextByte();
        
        int i = 0; 
        while (i < daysInAMonth.length
            && ! found)
        {
            if (daysInAMonth[i] == days) {
                found = true;
            }
            i++;
        }
        
        if (found)
            System.out.println("Found");
        else
            System.out.println("Not found");
    }
}
