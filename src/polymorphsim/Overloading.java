package polymorphsim;

public class Overloading {
	public void name(String name) {
		System.out.println("name of the student" +name );
		
		
	}
	public void name( String email, long mobile) {
		System.out.println("name of the sudent "  +email +" "+mobile );
		
		
	}
	public void name( String location ,float num) {
		
		System.out.println("name of the koaction " +location +" "+num);
	}
	public static void main(String args []) {
		Overloading a = new Overloading();
		a.name("prince");
		a.name("prince@gmail.com",987689);
		a.name("anna nagar", 987.65f);
		
	}

}
