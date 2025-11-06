package Numberprogram;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = s.nextInt();
        
        int fact = 1;  // variable to store factorial result
        
        for (int i = 1; i <= a; i++) {  // loop should go from 1 to a
            fact = fact * i;
        }
        
        System.out.println("The factorial of " + a + " is: " + fact);
       
    }
}
