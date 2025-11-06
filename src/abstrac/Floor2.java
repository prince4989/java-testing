package abstrac;

public  class Floor2 extends Floor {
	@Override
	public void studentname1() {
		System.out.println("name of the studen");
		
		
	}

	@Override
	public void studentname2() {
		System.out.println("name of the student");
		
		
	}
	public static void main(String args[]) {
		Floor2 a = new Floor2();
		a.studentname1();
		a.studentname2();
	}
	

}
