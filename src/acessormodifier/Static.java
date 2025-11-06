package acessormodifier;

public class Static {
	private static void name1() {
		System.out.println("name of the student");
		
	}
	public static void name2() {
		System.out.println("name of the student 2");
		
	}
	public static void main(String[] args) {
		Static.name1();
		Static.name2();///if we use the static methofd we dodnt want tob craete a object
	}

}
