/*
Ask the user for their name and their password. 
Do no let them go on until they enter the correct name
("user") and the correct password ("password").
*/

import java.util.Scanner;

public class LoginPassword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String login, pass;

        do {
            System.out.print("Login? ");
            login = scanner.nextLine();
            System.out.print("Password? ");
            pass = scanner.nextLine();
            
            if (!login.equals("user") || !pass.equals("password")) {
                System.out.println("Access denied");
            }
        }
        while(!login.equals("user") || !pass.equals("password"));
        
        System.out.println("Access granted");
        
    }
}

