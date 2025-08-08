package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectionStreamExample {

	public static void main(String[] args) {
		
		List<Integer> rank  = new ArrayList<>();		
		rank.add(3);
		rank.add(134);
		rank.add(32);
		rank.add(13);
		rank.add(3);
		rank.add(30);
		
		rank.stream().map(n -> n * 2).forEach(System.out::println);
        
		Predicate<Integer> pre = a -> a > 30;
		
		List<Integer> list = rank.stream().filter(pre).collect(Collectors.toList());
		System.out.println("30 > "+list);
		
		Long countVal = rank.stream().filter(a -> a > 20).count();
		
		
		List<Integer> filetr = rank.stream().filter(a -> a>10).collect(Collectors.toList());
		System.out.println("Filter"+filetr);
		
		List<Integer> map = rank.stream().map(a-> a*4).collect(Collectors.toList());
		
		System.out.println("Map: "+map);
		Long count = rank.stream().filter(a -> a>30).count();
		
		//for each
		rank.forEach(ra -> {
			if (ra == 32) {
				System.out.println("Matched" + ra);
			}
		});
		// sorting
		rank.parallelStream().sorted((a, b) -> a.compareTo(b));
		
		rank.sort((e1, e2) -> e1.compareTo(e2));
		System.out.println("rank in order: "+rank);
		//count
		long countValue = rank.stream().filter(rk -> rk == 10).count();
		System.out.println("count : "+countValue);
		
		
		
	}
}
