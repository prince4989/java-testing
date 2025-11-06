package pOJO;

import java.util.ArrayList;

import Collection.List;

public class Callingprivate {
	
	public static void main(String[] args) {
		ArrayList<Privateclasspojocall>  a= new ArrayList();	
		// i want use the multple arraylist 
		Privateclasspojocall s = new Privateclasspojocall();
		s.setId(7654); 
		s.setMobile(98765432);
		s.setName("jhgfdsa");
		s.setPercentage(98765f);
		
		
//		System.out.println(s.getMobile());
//		System.out.println(s.getName());
//		System.out.println(s.getPercentage());
		
		
	   Privateclasspojocall  s1 =new Privateclasspojocall();
	   
	   s1.setId(8765432);
	   s1.setMobile(876543);
	   s1.setName("prince");
	   s1.setPercentage(6543f);
	   
	   a.add(s1);
	   a.add(s);
	   
	   
	   
	   for(Privateclasspojocall x:a) {
		   System.out.println(x.getMobile());
			System.out.println(x.getName());
			System.out.println(x.getPercentage());
	   }
		
		
		
		
		
	}

}
