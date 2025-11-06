package acessormodifier;

public class Static2 extends Static{
	public void name3() {
		System.out.println("name of the third student ");
		
	}
	public static void name4() {
		System.out.println("name of the 4 th student ");
		
	}
	public static void main(String[] args) {
		Static.name2();
		Static2.name4();
		
	}
	

}
