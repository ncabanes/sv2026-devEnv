/*
Write a program that asks the user for five double-precision real numbers and 
displays their maximum, minimum, sum, and average. Do not use arrays or five 
separate variables for the five numbers.

Then create a second version that asks for as many numbers as the user wants 
(the user will use the value 9999 to indicate they want to stop; this value 
should not be included in the program's data).
*/

import java.util.Scanner;

public class SeveralDoubles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double min = 0.0;
        double max = 0.0;
        double sum = 0.0;
        int count = 0;
        double current;

        do {
            System.out.print("Enter a double number (9999 to stop): ");
            current = scanner.nextDouble();

            if (current != 9999) {
                if (count == 0) {
                    min = current;
                    max = current;
                } else {
                    if (current < min) {
                        min = current;
                    }
                    if (current > max) {
                        max = current;
                    }
                }

                sum += current;
                count++;
            }
        } while (current != 9999);

        double average = sum / count;

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        scanner.close();
    }
}
