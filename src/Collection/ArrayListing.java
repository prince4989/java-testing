package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListing {
	public static void main(String[] args) {
		  ArrayList <Integer> a= new ArrayList();
		  
		  a.add(7658);
		  a.add(98765);
		   a.add(98765);
		   a.add(65432);
		   System.out.println(a);
		   
		   Collections.sort(a);
		   System.out.println(a);
		   Collections.reverse(a);
		   
		   System.out.println(a);
		  
		   
//		   
//		   Iterator <Integer> b=  a.iterator();
		  ListIterator<Integer> c= a.listIterator();
		   while (c.hasNext()) {
			System.out.println(c.next());
			
	}
		  
		   while(c.hasPrevious()){
			   System.out.println(c.previous());
			   
		   }
		   
		   
		   ArrayList b = new ArrayList();
		   
		   a.addAll(b );
		   b.add(987654);
		   System.out.println(b);
		  
				  
	}

}
