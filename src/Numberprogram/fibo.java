package Numberprogram;

import java.util.Iterator;
import java.util.Scanner;

public class fibo {
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("enter the value ");
		int  a =s.nextInt();
		int b=0;  
		int c=1;
		int d ;
		for (int i = 0; i < a; i++) {
			d=b+c;
			System.out.println("enter the fibo::"+d);
			b=c;
			c= d ;
			
		}
		
		
	}

}
