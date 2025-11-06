package Collection;

import java.util.HashMap;
import java.util.Map;

public class Wordcount {
	
	
	public static void main(String[] args) {
		
		String s = "name of the student";
		
		String [ ]  a= s.split(" ");
		
		Map<String ,Integer>  map =new HashMap<String ,Integer>();
		
		
		
		for (String x: a) {
			
			if(map.containsKey(x)) {
			
			Integer y = map.get(x);
			
			map.put(x, y+1);
			
			}

			else {
				 
				  map.put(x, 1);
				  
			}
			
		}
		
		
		
		System.out.println(map);
		
	}
	

}
