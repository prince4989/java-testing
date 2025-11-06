package it;

public class Front  extends Back{
	
	//using the private  wont be able to call in other class r package 
	private  void namefront1() {
         System.out.println("name of the first front 1 ");
         
		
	}
	public void namefront2() {
		System.out.println("name of the second front ");
		
	}
   public static void main(String args []) {
	   Front a = new Front();
	   a.namefront1();
	   a.namefront2();
	   a.name1();
	   a.name2();
	   
	   
   }
}
