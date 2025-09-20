package com.oops;

public class A implements University{
	
	public static void getBal() {
		System.out.println("A getBal()");
	}
	
	 public void getSal() {
		 System.out.println("A getSal()");
	}
	
	public static void main(String[] args) {
		
		University.getBal();
		University u = new A();
		u.getSal();
		//u.getBal();
		
		A a =new A();
		a.getBal();
	}
}
