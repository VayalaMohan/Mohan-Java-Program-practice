package com.teja;

public class B extends A {
	
	public static void gteAccount() {
		System.out.println("B");
		
	}
	public static void main(String[] args) {		
		A a = new B();
		a.gteAccount();
		//B b = new A();
		
	}

}
