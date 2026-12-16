/*
Ask the user for 5 marks. 
Display the highest one.
*/

import java.util.Scanner;

public class Max1 {
    
    static final int AMOUNT = 5;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        float[] marks = new float[AMOUNT];
        for (int i = 0; i < AMOUNT; i++)
        {
            System.out.print("Enter mark #"+(i+1)+": ");
            marks[i] = scanner.nextFloat();
        }
        
        float max = marks[0];
        for (int i = 1; i < AMOUNT; i++)
        {
            if (marks[i] > max)
                max = marks[i];
        }
        
        System.out.println("Max = " + max);
    }
}
