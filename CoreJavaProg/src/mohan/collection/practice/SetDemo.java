package mohan.collection.practice;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
	
	  
	 public static void main(String arg[]) 
	 { 
		 
	 Set<String> hashSet = new LinkedHashSet<>();
    // Add elements to the HashSet
    hashSet.add("Apple");
    hashSet.add("Orange");
    hashSet.add("Apple");
    hashSet.add("Banana");
    hashSet.add("Orange");
    hashSet.add("Banana");
    hashSet.add("Apple"); // Adding duplicate element (will not be added)
    hashSet.add(null);    // HashSet allows one null element
    //hashSet.add(null);    // Adding another null (will not be added)
    // Print the HashSet (order is not guaranteed)
    //System.out.println("HashSet: " + hashSet);
    
    Comparator<String> comp = (String o1, String o2) -> (o1.compareTo(o2));
    
	  TreeSet<String> t = new TreeSet(new Comparator<String>() {

		@Override
		public int compare(String o1, String o2) {
			// TODO Auto-generated method stub
			return 0;
		}
	});
	  t.add("10"); 
	  t.add("5"); 
	  t.add("15"); 
	  t.add("20"); 
	  t.add("0"); 
	  //t.add(null);
	  System.out.println(t);
		 
	 /*TreeSet t = new TreeSet(new MyComparator()); 
	 t.add("chiru"); 
	 t.add("venky"); 
	 t.add("nagaruna"); 
	 t.add("balaiah"); 
	 t.add("saikumar"); 
	 t.add("suman"); 
	 System.out.println(t);*/
	 }

}
