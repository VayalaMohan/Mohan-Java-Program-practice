package com.thread.ex;

public class ProduceConsumeTest {
	
	public static void main(String[] args) {
		
		Product product = new Product();
		Thread produce = new Thread(product);		
		produce.start();		
		synchronized(produce) {
			
			try {
				produce.wait();
				System.out.println("Product size " + Product.productList.size());
				while(Product.productList.size() > 0) {		
					System.out.println("Consuming prodduct .."+ Product.productList.poll());
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
