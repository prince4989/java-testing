package Collection;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;


public class collection {
	
	
public static void main(String[] args) {
	
	String s= "name of the student is prince ";
	char[] c = s.toCharArray();
	
	Map<Character, Integer> a= new HashMap<Character, Integer>();
	
	for(char x:c) {
		if (a.containsKey(x)) {
			Integer y = a.get(x);
			a.put(x, y+1);
			
			
			
			
		}
		else {
			a.put(x, 1);
		}
		
		
		
	}
	
	
	System.out.println(a);
	
	
}
}
