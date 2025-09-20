package com.core.isa.relation;

public class GrandParent {
	
	public int accno = 1;
	
	static {
		System.out.println("GrandParent static");
	}
	
	GrandParent() {
		System.out.println("No args GrandParent Constructor");
	}
	
	GrandParent(int a) {
		this();
		System.out.println("Param GrandParent Constructor" + a);
	}
	
	void getM1() {
		System.out.println("GrandParent -gtM1");
	}
	
	static void getM2() {
		System.out.println("GrandParent -gtM2");
	}

}
