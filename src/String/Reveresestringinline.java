package String;

public class Reveresestringinline {

	public static void main(String[] args) {
		
		String s = "prince";
		String rev ="";
		
	   for (int i = s.length()-1; i >=0 ;i--) {
		   
		   char a = s.charAt(i);
		   rev = rev+a;
		   
		
		   
	}
	   
	   System.out.println(rev);
	}
}
