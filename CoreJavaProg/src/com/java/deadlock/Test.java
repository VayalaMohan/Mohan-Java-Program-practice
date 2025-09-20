package com.java.deadlock;

public class Test implements Runnable {
	
	FirstResource first = new FirstResource();
	SecondResource second =  new SecondResource();
	public Test() {
		new Thread(this).start();
		first.m1(second);
	}
	public void run() {
		second.m1(first);
	}
		
	public static void main(String[] args) {
		new Test();
			
	}

}
