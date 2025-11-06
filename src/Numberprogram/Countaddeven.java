package Numberprogram;

import java.util.Iterator;
import java.util.Scanner;

public class Countaddeven {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the value :")	;
		int num = s.nextInt();
		int a=0;
		int b =0;
		int evensum=0;
		int oddsum=0;
	
		
		for( int i = 0;i<=num ;i++) {
			if(i%2==0) {
				
			System.out.println("even"+i);
			a++;
			evensum=evensum+i;
		
			
			}
				else {
			System.out.println("odd"+i);
//			
			b++;
			oddsum=oddsum+i;
		}
			
			
		}
		System.out.println("enter the total evencount:"+a);
		System.out.println("enter the total oddcount : "+b);
		System.out.println("enter the total evensum: "+evensum);
		System.out.println("enter the value odds sum:  "+oddsum);
		
		
	}

}
