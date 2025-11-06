package Exceptionsmethods;

import java.util.ArrayList;
import java.util.Scanner;

import Collection.List;

public class Errors {
	
	
	public static void main(String[] args) {
		
//		ArrayList s = new ArrayList();

		
		
//		s.add(876543);
//		s.add(6543);
//		 System.out.println(s.get(7));
//		
		
		
		
//		
//		String s ="prince";
//		System.out.println(s.charAt(9));
		
		
		
//		int a[] = {1,2,3,4,5,6};
//		System.out.println(a[9]);
		
//		
//		Scanner s = new Scanner(System.in);
//		int a = s.nextInt();
//		System.out.println(a);
		
		
		// for the catching the error 
		
	int a[] = {6,47,386,2};
	try {

	System.out.println(a[9]);
	
	 }
	catch(ArrayIndexOutOfBoundsException c){
		System.out.println("resolved");
		
	}
		
	}

}
