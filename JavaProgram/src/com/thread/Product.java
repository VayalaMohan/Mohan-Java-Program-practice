package com.thread;

public class Product {

	public static void consumer() {
		
		synchronized(Product.class) {
			for (int i = 0; i < 10; i++) {
				System.out.println("Enter into Product Consumer...." + i);
				try {
					Thread.sleep(0);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			
			Product2.producer();
		}
		
	}

	public synchronized static void producer() {

		System.out.println("Enter into producer....");
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter into producer...." + i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void profitCal() {

		System.out.println("Enter into profitCal....");
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter into profitCal...." + i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
