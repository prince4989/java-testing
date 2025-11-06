package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class List {
	public static void main(String[] args) {
		ArrayList a = new ArrayList(); 
		
//		ArrayList<Integer> a = new ArrayList;  wrapper class for th integer 
		
		a.add(8765);
		a.add("name ");
		a.add("prince");
		a.add(87876);
		a.add(7654);
		a.add(678);
		System.out.println(a);
		
		
		a.add(4, "vinoth");
		System.out.println(a);
		
		
		int x= a.size();
		System.out.println(x);
		
		
		
		Object b = a.get(3);
		System.out.println(b);
		
		
		Object c = a.indexOf("prince");
		System.out.println(c);
		
		
		Object f = a.contains("prince");
		System.out.println(f);
		
		Object e = a.reversed();
		System.out.println(e);
		
		Object v = a.remove("prince");
		System.err.println(v);
		System.out.println(a);

		System.out.println(a);
		for (int i = 0; i <a.size(); i++) {
			System.out.println(a.get(i));
			
			
			
		}
	
		
	
	}

}
