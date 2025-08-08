package mohan.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LamdaSample {
	
	public static Comparator<String> Obj = new Comparator<String>() {
		@Override
		public int compare(String o1, String o2) {
			return o1.compareToIgnoreCase(o2);
		}
	};

	public static void main(String[] args) {

		List<String> students = new ArrayList<String>();
		students.add("Mahesh ");
		students.add("Suresh ");
		students.add("Ramesh ");
		students.add("Naresh ");
		students.add("Kalpesh ");
		
		//students.forEach(a -> System.out.println(a));		
		//students.forEach(System.out::println);
		//students.stream().forEach(a -> System.out.println(a));
		//students.stream().forEach(System.out::println);		
		//students.stream().forEachOrdered(a -> System.out.println(a));
		//students.stream().forEachOrdered(System.out::println);
		
		students.stream()
		.filter(s->s.contains("Ramesh"))
		.forEach(v-> System.out.println(v));
		
		students.sort((s1 ,s2) -> s1.compareTo(s2));

		
		//Collections.sort(names1, (s1, s2) -> s1.compareTo(s2));
		
		Map<String, Integer> items = new HashMap<>();
		items.put("A", 10);
		items.put("B", 20);
		items.put("C", 30);
		items.put("D", 40);
		items.put("E", 50);
		items.put("F", 60);
		
		/*items.forEach((key, value) -> {
			System.out.println("key "+ key +" value "+ value);			
		});*/
		
		
		
		
		

	}

}
