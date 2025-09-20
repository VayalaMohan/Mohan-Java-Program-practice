package com.oops;

public interface University {

	int branch = 10;
	
	public static void getBal() {
		System.out.println("University getBal()");
	}
	
	 public default void getSal() {
		 System.out.println("University getSal()");
	}
	
}
