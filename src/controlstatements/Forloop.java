package controlstatements;

import java.util.Iterator;

public class Forloop {
    public static void main(String[] args) {
        int a = 9;
        int b=1;
        int c=2;
        int d=3;

//        for (int i = a; i >= 0; i--) {
//            System.out.println("the value " + i);
//        }
        
        //(initizalize/condition/increment)
        for (int i = a; i < 20; i++) {
        	System.out.println(" value"+i);
        	
        	for (int j = b; j < 20; j++) {
        		System.out.println("enter the value"+j);
				
			}
			
		}
        
		while(c<5) {
        	System.out.println("the value of  while"+c);
        	c++;
        }
		
		
		do {
			System.out.println("enter  do while");
			d++;
			
		}while(d<4);
   }
        
}
