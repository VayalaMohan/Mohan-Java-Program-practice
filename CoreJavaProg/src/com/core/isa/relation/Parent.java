package com.core.isa.relation;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Parent extends GrandParent {
	
	public static int a =10;
	int b = 23;
	
	static {
		System.out.println("Parent static");
	}
	
	Parent() {
		//this(10);
		System.out.println("Parent Constructor");
	}
	
	/*Parent(int a) throws FileNotFoundException{
		//this();
		System.out.println("Parent parameter Constructor"+a);
	}*/
	void getM1() {
		System.out.println("Parent -gtM1");
	}
	
	void getM2() {
		System.out.println("Parent -gtM2");
	}
	
	public static void main(String[] args) throws FileNotFoundException{
		
		GrandParent p = new Parent();
		p.getM1();	
		
		/*Child c  = new Child();
		System.out.println(c.b);*/
		
		
		//Child pc = new Parent();
		
	}

}
