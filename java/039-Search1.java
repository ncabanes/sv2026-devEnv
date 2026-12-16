/*
Prepare an array with the number of days in each month 
(31, 28, 21, 30, …)

Ask the user for a number of days and answer how many
months have that number of days.
*/

import java.util.Scanner;

public class Search1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        byte count = 0;
        
        byte[] daysInAMonth = { 31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31 };

        System.out.print("Enter number of days to search: ");
        byte days = scanner.nextByte();
        
        for (int i = 0; i < daysInAMonth.length; i++)
        {
            if (daysInAMonth[i] == days)
                count++;
        }
        System.out.println("Found in "+count+ " months");
    }
}
