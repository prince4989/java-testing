package Numberprogram;

import java.util.Scanner;

public class OddandEven {
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the value ");
		int num = s.nextInt();
		
		int a = num;
		for (int a1 = 0; a1 <=num ; a1++) {
			if (a1 % 2 ==0 )
			System.out.println("even : "+a1);
			else {
				System.out.println("odd : "+a1);
			}			
			
		}
	     
		 

		
		
	}

}
