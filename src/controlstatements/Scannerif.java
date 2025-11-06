package controlstatements;

import java.util.Scanner;

public class Scannerif {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
	    System.out.println("the value is ");
	     int a =s.nextInt();
	    
	    
	    if (a>89) {
	    	System.out.println("the valus is num");
	    	if (a==99) {
	    		System.out.println("yhi sis the nested if");
				
			}
			
		}
	    else {
			System.out.println("the given is not num and not to the conditin" );
		}
	     
	    
	}

}

