package Collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Mapsss {
	
	public static void main(String[] args) {
		
		
		Map<String,Integer> s = new HashMap();
		s.put("prince",7654);
		s.put("bhdubi",98765);
		s.put("hvh",987654);
		System.out.println(s);
		
		Set<String> key = s.keySet();
		System.out.println(key);
		
		Collection<Integer> value = s.values();
		System.out.println(value);
	    
		Set< Entry<String,Integer> > a =  s.entrySet();
		for( Entry<String,Integer>  x:a) {
			System.out.println(x.getKey());
			System.out.println(x);
			System.out.println(x.getValue());


		}

		
		
	}

}
