package com.java8;

public interface Repositary {

	void getFamily();

	default String getName() {
		return "Mohan";
	}
	
	static String getHome() {
		return "tc";
	}

}
