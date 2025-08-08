package com.java.deadlock;

public class ThreadA {
	
	ThreadB thb;
	
	 void getV(ThreadB b) {
		b.getV(this);
	}

}
