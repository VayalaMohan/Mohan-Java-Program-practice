package com.thread;

public class Product2 {

	public synchronized static void consumer() {

		System.out.println("Enter into Product2 Consumer....");
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter into Product2 Consumer...." + i);
			try {
				Thread.sleep(0);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		Product.producer();
	}

	public synchronized static void producer() {

		System.out.println("Enter into Product2 producer....");
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter into Product2 producer...." + i);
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
