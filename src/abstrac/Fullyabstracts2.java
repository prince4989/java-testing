package abstrac;

public class Fullyabstracts2  extends Floor implements  Fullyabstarcts ,Fully3 {
	@Override
	public void accnum(int num) {
		System.out.println("acc of the bank :"+num);
		
	}

	@Override
	public void name(String name) {
		System.out.println("name of the student :"+name);

		
	}
	 
	@Override
	public void mobile() {
		System.out.println("0987900");
	
		
	}

	@Override
	public void accname() {
		System.out.println("acc name u9gv9ad");
		
	}
	@Override
	public void studentname1() {
		System.out.println("student name ");
		
	}

	@Override
	public void studentname2() {
		System.out.println("anme of teh stydvev");
		
	}

	public static void main(String args[]) {
		Fullyabstracts2 a = new Fullyabstracts2();
		a.name("hjdbjbd");
		a.accnum(87654);
		a.accname();
		a.mobile();
	}

	
	

	

}
