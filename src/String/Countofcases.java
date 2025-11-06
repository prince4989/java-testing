
package String;

public class Countofcases {
	
   public static void main(String[] args) {
	  String s = "Prince.Kothadndan4989@gmail.com";
	  
	  String up="";
	  String low="";
	  int a =0;
	  int uppercase=0;
	  int lowercase=0;
	  int number=0;
	  int special=0;
	  
	  for (int i = 0; i < s.length(); i++) {
		  
		  
		 char x= s.charAt(i);
		 
		 if (x>='A' && x<='Z') {
			 uppercase++;
			 up=up+x;
		 }
	     else if (x>='a'&& x<='z') {
	    	 lowercase++;
	    	 low=low+x;
				 
				
			}
	     else if (x>=0&&x<=9) {
	    	 number++;
	    	 a=a+x;
	    	 
			
		}
	     else {
			special++;
		}
			 
			 
			
		}
		
	  System.out.println("upper :" +up);
	  System.out.println(low);
	  System.out.println(uppercase);
	  System.out.println(lowercase);
	  System.out.println(special);
	  System.out.println(number);
	  System.out.println(a);
	}
	  
	  	   
}


