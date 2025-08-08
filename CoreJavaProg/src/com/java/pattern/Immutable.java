package com.java.pattern;

public final class Immutable {
   
	private final int accno;
	private final String name;
	
	Immutable(int accno, String name) {
		this.accno = accno;
		this.name = name;
	}
	
	public int getAccno() {
		return this.accno;
	}
	public String getName() {
		return this.name;
	}
}
