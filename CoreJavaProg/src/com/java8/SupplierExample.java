package com.java8;

import java.util.function.Supplier;

public class SupplierExample {
	
	public static void main(String[] args) {
		
	  Supplier<String> s =() -> {
		  String res = "";
		  for (int i = 0; i < 6; i++) {
			  res = res + (int)(Math.random()* 10);
		  }
		  
		  return res;
	  }; 
	  
	  System.out.println(s.get());
		
	}

}
