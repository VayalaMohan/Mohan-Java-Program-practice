package mohan.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ArrayLists {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("mohan","sri","latha","xx");
		Stream<String> stream = list.stream();
		stream.forEach(a-> System.out.print(a));
		stream.forEach(a-> System.out.print(a));		
	}

}
