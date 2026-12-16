/*
Ask the user for 10 floating point numbers. 
Then, display their average and the values over the average

V2: Using "length"
*/

import java.util.Scanner;

public class OverAverage2 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double[] data = new double[10];
        double sum = 0;
        double average;
        
        for (int i = 0; i < data.length; i++) {
            System.out.print("Enter data " + (i+1) + ": ");
            data[i] = sc.nextDouble();
            sum += data[i];
        }
        average = sum / data.length;
        System.out.println("Average = " + average);
        System.out.println("Over the average: ");
        
        for (double d: data) {
            if (d > average) {
                System.out.print(d + " ");
            }
        }
        
        
        
    }
}

