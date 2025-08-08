package com.basic.prog;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.basic.prog.Product;

public class LambdaExpressionExamples {

	public static void main(String[] args) {

		List<Product> list = new ArrayList<>();
		list.add(new Product(1, "Samsung A5", 10));
		list.add(new Product(3, "Iphone 6S", 60));
		list.add(new Product(2, "Sony Xperia", 50)); 	
		list.add(new Product(4, "Nokia Lumia", 40));
		list.add(new Product(5, "Redmi4 ", 30));
		list.add(new Product(6, "Lenevo Vibe", 20));
		list.add(new Product(7, "Samsung A5", 10));

		// using lambda to filter data
		List<Product> filtered_data = list.stream().filter(p -> p.getCost() > 20000).collect(Collectors.toList());
		double sum = list.stream().filter(a-> a.getName().equalsIgnoreCase("Samsung A5")).mapToDouble(b-> b.getCost()).sum();
		//System.out.println("sum :" + sum);
		//allMatch && anymatch
		boolean isallMatch = list.stream().anyMatch(a-> a.getCost() == 10);
		//System.out.println(isallMatch);
		//builder
		Stream<String> builder = Stream.<String>builder().add("a").add("V").build();
		
	}
}
