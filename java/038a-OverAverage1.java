/*
Ask the user for 10 floating point numbers. 
Then, display their average and the values over the average

V1: Using a constant (static final)
*/

import java.util.Scanner;

public class OverAverage1 {
    
    static final int SIZE = 10;
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double[] data = new double[SIZE];
        double sum = 0;
        double average;
        
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Enter data " + (i+1) + ": ");
            data[i] = sc.nextDouble();
            sum += data[i];
        }
        average = sum / SIZE;
        System.out.println("Average = " + average);
        System.out.println("Over the average: ");
        
        for (double d: data) {
            if (d > average) {
                System.out.print(d + " ");
            }
        }
        
        
        
    }
}

