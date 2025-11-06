package Numberprogram;

import java.util.Scanner;

public class Swapping {
	public static void main(String[] args) {
		//using third variable 
		Scanner s = new Scanner(System.in);
		System.out.println("enter  the value :");
		int a = s.nextInt();
		int b = s.nextInt();
		int c;
		System.out.println("enter the a :"+a);
	    System.out.println("enter the b :"+b);
	    c=a;
	    a=b;
	    b=c;
	    System.out.println("enter the a "+a);
	    System.out.println("enter the b:"+b);
	   //without using the third varibale 
	    int d = s.nextInt();
	    int e= s.nextInt();
	    System.out.println("value "+d);
	    System.out.println("value"+e);
	    d=d+e;
	    e=d-e;
	    d=d-e;
	    System.out.println("value"+d);
	    System.out.println("value"+e);
	    		
		
	}
	

}
