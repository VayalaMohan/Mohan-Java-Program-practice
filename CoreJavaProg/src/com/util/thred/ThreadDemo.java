package com.util.thred;

public class ThreadDemo implements Runnable {
	
	public void run() {
		System.out.println("Thread...");
	}
	
	public static void main(String[] args) {
		
		/*Runnable thread = () -> {
			for(int i=0; i<4;i++) {
				System.out.println(i);
			}
		};*/
		
		ThreadDemo tt = new ThreadDemo();
		
		Thread t = new Thread(tt);
		t.start();
		
	}

}
