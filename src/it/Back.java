package it;

public class Back {
	// can be called in the otjher package but using the extends only 
	protected void name1(){
		System.out.println("name of the back1");
		
	}
	  void name2() {
		System.out.println("name of the back 2 ");
		
	}
	public  static void main(String args [])
	{
		Back a = new Back();
		a.name1();
		a.name2();
	}

}
