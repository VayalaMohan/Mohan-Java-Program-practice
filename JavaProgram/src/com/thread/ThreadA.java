package com.thread;

public class ThreadA implements Runnable {

	String name;
	public ThreadA(String name) {
		this.name = name;
	}
	
	@Override
	public void run() {
		
		System.out.println(this.name + "  ..Thraed Enter into ThreadA...");
		try {
			Thread.sleep(0);
			Product.consumer();
			for(int i = 0; i < 5; i++) {				
			}
			System.out.println(this.name + "  ..Thraed exit into ThreadA...");
		} catch (InterruptedException e) {
			System.out.println("Error in ThradA : "+ e.getMessage());
		}
		
	}

}
