package com.durgaIn.io;

public class StaticTest {

	int bal = 10;
	int BAL = 10;
	StaticTest() {
		this(10, 20);		
		System.out.println("constructer: "+this.bal);
	}
	
	StaticTest(int b, int c) {
		System.out.println(" parm constructer: "+b);
	}
	
	{
		System.out.println("before: " + bal);
		bal = 30;
		System.out.println("after :" + bal);
	}

	synchronized void getName() {
		synchronized (this) {
			
		}
		System.out.println("method: getName");
	}

	public static void main(String[] args) {
		System.out.println("main method");
		new StaticTest().getName();

	}

}
