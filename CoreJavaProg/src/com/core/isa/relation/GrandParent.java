package com.core.isa.relation;

public class GrandParent {
	
	static {
		System.out.println("GrandParent static");
	}
	
	GrandParent() {
		System.out.println("GrandParent Constructor");
	}
	
	void getM1() {
		System.out.println("GrandParent -gtM1");
	}
	
	void getM2() {
		System.out.println("GrandParent -gtM2");
	}

}
