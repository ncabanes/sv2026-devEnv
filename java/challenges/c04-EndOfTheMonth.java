/*
The end of the world doesn’t scare me; the end of the month does, because I can’t always make my income last until then. Expenses pile up, and I don’t know what else to do to stretch my meager salary.

I believe the first step toward improving my situation is to estimate how well—or how poorly—a given month might go, based on my projected income and expenses. I know how much money I have in the bank at the start, and I know how much that amount will change. Could you help me figure out whether I’ll still have money in the bank by the end of the month?

Input

The input begins with a number indicating how many test cases follow. Each test case consists of two numbers, −10,000 ≤ s, c ≤ 10,000, representing the balance in my bank account on the first day of the month and the estimated change (income minus expenses) over the course of the month, respectively.

Output

For each test case, output "SI" if I reach the end of the month with a balance greater than or equal to zero, and "NO" otherwise.

Example input

4
100 -10
-10 -100
-10 100
100 -1000

Example Output
 
SI
NO
SI
NO
*/

// Solution by: Carlos

import java.util.Scanner;

public class EndOfTheMonth {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x,s,c;
		x = sc.nextInt();
		for (int i = 0; i < x; i++)
		{
			s = sc.nextInt();
			c = sc.nextInt();
			if (s + c >= 0) {
				System.out.println("SI");
			}
			else {
					System.out.println("NO");
			}
		}
		sc.close();
	}
}

