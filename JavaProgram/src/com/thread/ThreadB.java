package com.thread;

public class ThreadB implements Runnable {

	String name;
	public ThreadB(String name) {
		this.name = name;
	}
	
	@Override
	public void run() {
		
		System.out.println(this.name + "  ..Thraed Enter into ThreadB...");
		try {
			Thread.sleep(0);
			Product2.consumer();
			for(int i = 0; i < 5; i++) {
				//System.out.println(this.name + "  ..Thraed Enter into ThreadB..."+i);
			}
			
			System.out.println(this.name + "  ..Thraed exit into ThreadB...");
		} catch (InterruptedException e) {
			System.out.println("Error in ThreadB : "+ e.getMessage());
		}
		
	}
}
