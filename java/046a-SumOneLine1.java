/*
Sum several numbers contained in a string (separated by blank spaces)

V1: "for" + ".length"
*/

import java.util.Scanner;

public class SumOneLine1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String numbers;
        int sum = 0;
        
        System.out.print("Enter several numbers: ");
        numbers = scanner.nextLine();
        
        String[] parts = numbers.split(" ");
        for (int i = 0; i < parts.length; i++)
        {
            sum += Integer.parseInt( parts[i] );
        }
        
        System.out.println(sum);
    }
}

