package com.core.isa.relation;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Parent extends GrandParent {
	
	public static int a =10;
	public int b =10;
	int $ = 23;
	float c = 2000;
	double d = 1000.0000d;
	
	static {
		System.out.println("Parent static");
	}
	
	Parent() {
		super(10);
		System.out.println("Parent Constructor : "+ super.accno);
		
	}
	
	/*Parent(int a) throws FileNotFoundException{
		//this();
		System.out.println("Parent parameter Constructor"+a);
	}*/
	void getM1() {
		System.out.println("Parent -gtM1");
	}
	
	public static void getM2() {
		System.out.println("Parent -gtM2");
	}
	
	public static void main(String[] args) throws FileNotFoundException{
		
		GrandParent p = new Parent();
		p.getM1();	
		p.getM2();
		
		/*Child c  = new Child();
		System.out.println(c.b);*/
		
		
		//Child pc = new Parent();
		
	}

}
