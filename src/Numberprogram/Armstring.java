package Numberprogram;

import java.util.Scanner;

public class Armstring {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n =s.nextInt();
		
		int i ,j =0;
		int a=n;
		while ( n>0){
			
			i = n%10;
			j=(i*i*i)+j;//depends on the code 
			
			n=n/10;
			
		}
		
		if (a==j) {
			System.out.println("this is a amstrong");
			
		}
		else {
			System.out.println("this not amstrong");
		}
		
	}
	

}
