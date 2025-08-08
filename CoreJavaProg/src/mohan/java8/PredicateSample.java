package mohan.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateSample {

	public static void main(String[] args) {
		
		Predicate<Integer> pre = (a) -> a <= 10;
		System.out.println(pre.test(20));
		System.out.println(pre.test(2));		
		Predicate<Integer> isString = (a) -> a < 15;		
		boolean issuccess = isString.and(pre).test(13);
		System.out.println(issuccess);
		List<Integer> rank = new ArrayList<>();
		rank.add(11);
		rank.add(10);
		rank.add(14);
		rank.add(10);
		rank.add(21);
		
		List<Integer> finalrank = rank.stream().filter(pre).collect(Collectors.toList());
	    System.out.println(finalrank);
		
	}

}
