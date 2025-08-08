package com.thread.ex;

public class ThreadConcept extends Thread {
	
	public String name;
	public ThreadConcept(String name) {
		this.name = name;
	}
	//@Override
	public void run() {
		
		for (int i = 0; i <10; i++) {
			System.out.println(this.name + i + Thread.currentThread().getPriority());
			try {
				if(Thread.currentThread().isInterrupted()) {
					System.out.println("is Interupted");
				}
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("Interrupted");
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		ThreadConcept least = new ThreadConcept("Leat priority");
		ThreadConcept first = new ThreadConcept("first priority");
		first.start();
		first.interrupt();
		least.start();
		
	}

}
