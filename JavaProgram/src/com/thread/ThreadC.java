package com.thread;

public class ThreadC implements Runnable {

	String name;
	public ThreadC(String name) {
		this.name = name;
	}
	
	@Override
	public void run() {
		
		System.out.println(this.name + "  ..Thraed Enter into ThreadC...");
		try {
			Thread.sleep(50);
			Product.profitCal();
			for(int i = 0; i < 5; i++) {
				//System.out.println(this.name + "  ..Thraed Enter into ThreadB..."+i);
			}
			
			System.out.println(this.name + "  ..Thraed exit into ThreadB...");
		} catch (InterruptedException e) {
			System.out.println("Error in ThreadB : "+ e.getMessage());
		}
		
	}
}
