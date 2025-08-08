package com.java.pattern;

public class Singleton {

	private static Singleton SINGLETON = null;

	static {
		SINGLETON = new Singleton();
	}

   private Singleton() {
		
		SINGLETON = new Singleton();
	}

	public static Singleton getSingleton() {
		
		if (null == SINGLETON) {
			SINGLETON = new Singleton();
		}
	return SINGLETON;
	}
}
