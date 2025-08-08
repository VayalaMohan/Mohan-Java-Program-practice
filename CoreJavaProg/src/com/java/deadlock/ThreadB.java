package com.java.deadlock;

public class ThreadB  {

	ThreadA thb;

	 void getV(ThreadA a) {
         a.getV(this);
	}

}
