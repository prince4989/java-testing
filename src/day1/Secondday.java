package day1;

public class Secondday extends Firstday {
	public void student3() {
		System.out.println("name of the 3 student ");
		
	}
	public void student4() {
		System.out.println("name of the 4 student ");
	}
	
	public static void main(String[] args) {
		
		Secondday a2 = new Secondday();
		a2.student4();
		a2.student1();// firstday class in  secondday without using  object but extends
		a2.name2();
	}

}
