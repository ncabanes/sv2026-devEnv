/*
Ask the user for 5 marks. Display the highest one. 
(V2: sort the array first)
*/

import java.util.Scanner;
import java.util.Arrays;

public class Max2 {
    
    static final int AMOUNT = 5;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        float[] marks = new float[AMOUNT];
        for (int i = 0; i < AMOUNT; i++)
        {
            System.out.print("Enter mark #"+(i+1)+": ");
            marks[i] = scanner.nextFloat();
        }
        
        Arrays.sort(marks);
        
        System.out.println("Max = " + marks[AMOUNT-1]);
    }
}
