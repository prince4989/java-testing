package polymorphsim;

public class Overridding extends Overloading {
	 @Override
	public void name(String location, float num) {
		System.out.println("name of the location"+location +" "+num);
	}
	 
	 public void name2(String name , int mobile) {
		 
		System.out.println("name of the student "+name +" "+mobile );
	}
	 
	 public static void main (String args[] ) {
		 Overridding a = new Overridding();
		 a.name("deepika" , 90.9f);
		 a.name2("master", 98709);
		 
	}
	 

}
