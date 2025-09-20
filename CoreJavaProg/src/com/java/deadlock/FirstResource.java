package com.java.deadlock;

public class FirstResource {
	
	
	public synchronized void m1(SecondResource second) {
		
		try {
			System.out.println("Enter into FirstResource m1 {} ...");
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		second.m2();
		System.out.println("Exit from FirstResource m1 {} ...");
		
	}
	
    public synchronized void m2() {
		System.out.println("Enter into FirstResource m2 {} ...");
	}

}
