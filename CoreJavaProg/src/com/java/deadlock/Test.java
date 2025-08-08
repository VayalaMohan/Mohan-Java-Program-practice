package com.java.deadlock;

public class Test {
	
	public static void main(String[] args) {
		ThreadB b = new ThreadB();
		ThreadA a = new ThreadA();
		b.getV(a);
		System.out.println("Vayala Mohan");
		
	}

}
