package String;

import java.util.Arrays;

public class Methodsofstring {
	public static void main (String args[] ){
		
		
		String s = " myself prince i am from chennai ";
		String s1="myself prince i am from the chennai";
		
		
		int b = s.length();
		 boolean  a= s1.equals(s);
		 
		 System.out.println(b);
		 System.out.println(a);
		 
		 
		 
		 int c = s.indexOf("p");
		 System.out.println(c);
		 
		 boolean d = s.contains("myself");
		 System.err.println(d);
		 boolean f= s.isEmpty();
		 System.out.println(f);
		 
		 String[] e = s.split("prince");
	        System.out.println(Arrays.toString(e));
	        String[] g = s1.split("ch");
	        for (String x:g) {
	        	System.out.println(x);
				
			}
	        
	        
	        String n = s.replace("prince", "deepi");
	        System.out.println(n);
	        
	        char ch = s.charAt(9);
	        System.out.println(ch);
	        
	        
	        char[] m  = s.toCharArray();
	        for (char x:m){
	        	System.out.println(x);
	        	
	        }
	        
	        String k = s.substring(7, 13);
	  System.out.println(k);      
	        
		 
		 
//		 
		 for (int i=0;i<s.length();i++) {
			char har = s.charAt(i);
			 System.out.println(har);
		 }
		
		
	}

}
