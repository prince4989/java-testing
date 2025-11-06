package constructor;

public class Defaultconstructor extends Floor {
	public  Defaultconstructor() {
		this("prince");
		
		System.out.println("name of the student");
		
	}
	
	
	public Defaultconstructor(String name) {
		this(93330);
		
		System.out.println("name "+ name );
	}
	
	public Defaultconstructor(int num) {
		super(876.f);///using the super here 
		System.out.println("num of the human" +num);
	}
	public static void main(String  args[]) {
		Defaultconstructor  va = new  Defaultconstructor();
//		Defaultconstructor  va1 = new  Defaultconstructor( "prince");
//		Defaultconstructor  va2 = new  Defaultconstructor( 9879);

		
		
		
	}

}