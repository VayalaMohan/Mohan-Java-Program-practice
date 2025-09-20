package com.java.deadlock;

public class SecondResource {

	
public synchronized void m1(FirstResource first) {
		
		try {
			System.out.println("Enter into SecondResource m1 {} ...");
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		first.m2();
		System.out.println("Exit from FirstResource m1 {} ...");
		
	}
	
    public synchronized void m2() {
		System.out.println("Enter into SecondResource m2 {} ...");
	}
}
