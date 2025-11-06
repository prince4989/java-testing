package Numberprogram;

import java.util.Scanner;

public class Palindrome {
public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	
	
	int n = s.nextInt();
	int c=n;
	
	int i ,j =0;
	while(n>0){
		i=n%10;
		j=(j*10)+i;
		n=n/10;
	}
	System.out.println("enter the palindrome"+j);

if( c==j ) {
	System.out.println("palindrome");
}
else {
	System.out.println("not a palindrome");
}
}
}
  