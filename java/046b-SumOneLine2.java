/*
Sum several numbers contained in a string (separated by blank spaces)

V2: "foreach"
*/

import java.util.Scanner;

public class SumOneLine2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String numbers;
        int sum = 0;
        
        System.out.print("Enter several numbers: ");
        numbers = scanner.nextLine();
        
        String[] parts = numbers.split(" ");
        for (String part: parts)
        {
            sum += Integer.parseInt( part );
        }
        
        System.out.println(sum);
    }
}

