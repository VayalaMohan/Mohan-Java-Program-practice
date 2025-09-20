package com.thread.ex;

import java.util.LinkedList;
import java.util.Queue;

public class Product implements Runnable {

	public static Queue<String> productList = new LinkedList<>();
	private final Object lock = new Object();
	Thread thread;

	public void consume() throws InterruptedException {

		synchronized (this) {
			while (true) {
				if (productList.size() == 0) {
					System.out.println("Waiting to produce product ...");
					wait();
				} else {
					System.out.println("Consuming prodduct .." + productList.poll());
				}
				notify();
				// wait();
				// }
			}
		}
	}

	public void produce() throws InterruptedException {

		synchronized (this) {
			while (productList.size() == 0) {
				System.out.println("producing ...");
				Thread.sleep(2000);
				productList.add("Mango");
				productList.add("Orange");
				productList.add("Banana");
				productList.add("Pomogrante");
				System.out.println("Done and notified ...");
				// wait();
				this.notify();
				//

				// }
			}
		}

	}

	@Override
	public void run() {
		synchronized (this) {
			while (productList.size() == 0) {
				System.out.println("producing ...");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				productList.add("Mango");
				productList.add("Orange");
				productList.add("Banana");
				productList.add("Pomogrante");
				System.out.println("Done and notified ...");
				// wait();
				this.notify();
				//

				// }
			}
		}

	}

}
