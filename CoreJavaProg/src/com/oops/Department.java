package com.oops;

public abstract class Department {
	
	private static int branch;
	
	static {
		branch = 10;
	}
	
	Department() {
		
	}
	
	public static void main(String[] args) {
		
		Department de = new Department() {
		};
		System.out.println(de.branch);
	}
	

}
