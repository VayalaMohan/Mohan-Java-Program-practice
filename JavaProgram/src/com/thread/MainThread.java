package com.thread;

public class MainThread {
	
	public MainThread() {
		
	}
	public static void main(String[] args) {
		Thread t = new Thread(new ThreadA("VayalaA"));
		Thread t2 = new Thread(new ThreadB("VayalaB"));
		Thread t3 = new Thread(new ThreadC("VayalaC"));
		
		t.start();
		t2.start();
		t3.start();
		
		
		/*
		 * for(int i = 0; i < 5; i++) {
		 * System.out.println("  ..Main Thraed Enter into..."+i); }
		 */
	}

}
