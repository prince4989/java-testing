package Collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Setting {
	
	public static void main(String[] args) {
		
//		Set a= new HashSet();//this  don't allow the duplicate 
//		 Set a = new LinkedHashSet();
		
		Set <Integer> a = new TreeSet();
		a.add(7654);
//		a.add("johiguy");
		a.add(7654);
		a.add(87654);
		a.add(87654);
		System.out.println(a);
		
		
		 for (Integer num :a) {
	            System.out.println(num);
	        }

		boolean b = a.contains(7654);
		System.out.println(b);
		
		
	}

}
