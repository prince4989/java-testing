package String;

public class Vowels {
	public static void main(String[] args) {
	
	
	String  s= "prince";
	String x =" ";
	String y="";
	int v=0;
	int n=0;
	
	for(int i =0; i<s.length();i++) {
		char a=s.charAt(i);
		if (a=='a'|| a=='e'|| a=='i'||  a=='o'||  a=='u') {
		
			v++;
			x=x+a;
			
		}
		else {

		n++;
			y =y+a;
			
		}
		
	}
  System.out.println(x);
	System.out.println(y);
	System.out.println("the count of the vowel: "+v +" the not a vowel count : "+n);
	
		
	}

}
