/*
Write a program that asks the user for five double-precision real numbers and 
displays their maximum, minimum, sum, and average. Do not use arrays or five 
separate variables for the five numbers.
*/

import java.util.Scanner;

public class FiveDoubles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        double current = scanner.nextDouble();

        double min = current;
        double max = current;
        double sum = current;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Enter number " + i + ": ");
            current = scanner.nextDouble();

            sum += current;
            if (current < min) {
                min = current;
            }
            if (current > max) {
                max = current;
            }
        }

        double average = sum / 5.0;

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        scanner.close();
    }
}
