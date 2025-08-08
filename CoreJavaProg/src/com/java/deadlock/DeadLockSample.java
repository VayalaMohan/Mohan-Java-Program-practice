package com.java.deadlock;

public class DeadLockSample {
	
	public static Object OBJ1 = new Object();
	public static Object OBJ2 = new Object();
	

	public static class StringThread implements Runnable {

		@Override
		public void run() {
			synchronized (OBJ1) {
				System.out.println(Thread.currentThread().getName());
			
			synchronized (OBJ2) {
				System.out.println(Thread.currentThread().getName());
			}
			}
		}
	}
	
	public static class IntegerThread implements Runnable {

		@Override
		public void run() {
			synchronized (OBJ2) {
				System.out.println(Thread.currentThread().getName());
				try {
					Thread.sleep(10000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			synchronized (OBJ1) {
				System.out.println(Thread.currentThread().getName());
			}
			}
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("Start...");
		new Thread(new StringThread(), "StringThread").start();
		new Thread(new IntegerThread(), "IntegerThread").start();
		
		
		System.out.println("End....");
	}
}
