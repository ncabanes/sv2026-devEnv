/*
Hello World! (Acepta el Reto 116)

Write a program that prints as many "Hello World." messages as requested.

Input

The input consists of a single line containing a number n,
0 ≤ n ≤ 5, indicating how many messages to print.

Output

Each message will appear on a single line and will be the 
string "Hola mundo."

Example Input
3

Example Output
Hola mundo.
Hola mundo.
Hola mundo.
*/

// Solution by: Alicia

import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i=0;i<n;i++) {
            System.out.println("Hola mundo.");
        }
    }
}
