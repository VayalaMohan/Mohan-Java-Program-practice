package com.interview.program;

public class singleton {
	private static singleton s= new singleton();
	private singleton(){
		
	}
	public static singleton getInstance(){
		return getInstance();
	}
	public void m1(){
		System.out.println("m1");
		
	}
	public void m2(){
		System.out.println("m2");
	}
	public void getM1() {
		// TODO Auto-generated method stub
		
	}

}
