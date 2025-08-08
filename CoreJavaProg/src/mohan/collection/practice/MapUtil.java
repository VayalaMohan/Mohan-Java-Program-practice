package mohan.collection.practice;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.TreeMap;

public class MapUtil {

	public static void main(String[] args) {
		
		/*Map<String, String> mapA = new HashMap<String, String>();
		
		mapA.put(null, "element 1");
		mapA.put("key1", "element 1");
		mapA.put("key2", "element 2");
		System.out.println(mapA);*/
		
       /*Map<String, String> mapB = new Hashtable<>();
		
       mapB.put("b", "element 1");
       mapB.put("z", "element 2");
       mapB.put("a", "element a");
	   System.out.println(mapB);*/
	   
	   Map<String, String> mapc = new TreeMap<>();
		
	   mapc.put(null, "element 1");
	   mapc.put("b", "element 1");
	   mapc.put("z", "element 2");
	   mapc.put("a", "element a");
	   System.out.println(mapc);
		
		
		/*mapA.remove("key3");
		System.out.println(mapA);
		//the way to iterate map
		Iterator<String> itr = mapA.keySet().iterator();
		
		while(itr.hasNext()) {
			
			String key = itr.next();
			String value = mapA.get(key);
			System.out.println("Key: "+key + "value : "+value);			
		}
		
		System.out.println("While loop done");
		for (String key : mapA.keySet()) {
			String value = mapA.get(key);
			
			System.out.println("Key: "+key + "value : "+value);
		}
		
		System.out.println("foreach loop done");
		
		for(Map.Entry<String, String> entry : mapA.entrySet()) {
			System.out.println("Key: "+ entry.getKey() + "value : "+ entry.getValue());
		}*/
		
	}
}
