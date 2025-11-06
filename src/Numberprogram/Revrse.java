package Numberprogram;

public class Revrse {
	public static void main(String[] args) {
	  int n=1234;
		  
		int i,j =0;
		while (n>0) {
			i =n%10;
			j = (j*10)+i;
			n =n/10;
		
			
		}
		System.out.println("reverse :"+j);

		
	}
	
	}

