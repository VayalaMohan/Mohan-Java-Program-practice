package com.thread.ex;

public class RunnableConcept implements Runnable {

	@Override
	public void run() {
		for (int i = 0; i <10; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i + Thread.currentThread().getName());
		}
		
	}
	
public static void main(String[] args) {
		
	RunnableConcept con = new RunnableConcept();	
	Thread thread = new Thread(con);
	thread.setName("Runnable");
	thread.start();
		for (int i = 11; i <20; i++) {
			try {
				Thread.sleep(150);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i + Thread.currentThread().getName());
		}
	}

}
