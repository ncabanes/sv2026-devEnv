/*
Fitness

Chef wants to become fit for which he decided to walk to the office and return 
home by walking. It is known that Chef's office is X km away from his home.

If his office is open on 5 days in a week, find the number of kilometers Chef 
travels through office trips in a week.

Input Format

First line will contain T, number of test cases. Then the test cases follow.

Each test case contains of a single line consisting of single integer X.

Output Format

For each test case, output the number of kilometers Chef travels through office 
trips in a week.

Constraints
1≤T≤10
1≤X≤10

Sample 1:

Input

4
1
3
7
10

Output
 
10
30
70
100

Explanation:

Test case 1: The office is 1 km away. Thus, to go to the office and come back 
home, Chef has to walk 2 kms in a day. In a week with 5 working days, Chef has 
to travel 2⋅5=10 kms in total.
*/

// Solution by: Brian

import java.util.Scanner;

public class Fit
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();

        for (int i = 0; i < cases; i++)
        {
            int km = sc.nextInt();
            System.out.println(10 * km);
        }
    }
}
