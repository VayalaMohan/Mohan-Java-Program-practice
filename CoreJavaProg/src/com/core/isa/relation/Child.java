package com.core.isa.relation;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Child extends Parent {

	public static int acc ;
	int b = 22;
	
	
	static {
		acc = 20;
		System.out.println(acc);
		//System.out.println(super.a);
	}
	
	{
		System.out.println("non static block 1"+super.b);
	}

	Child() throws Exception {
		
		//this(1000);
		//super(100);
		System.out.println(this.b);
		System.out.println("Constructor 1");
	}
	
    /*Child(int a){
		
		super(a);
		//System.out.println(this);
		System.out.println("Constructor 2"+ a);
	}*/
	public static void main(String arg[]) throws FileNotFoundException {
    
		Object obj = new String("Mohan");
		if(obj instanceof StringBuffer) {
		   //String s = (StringBuffer) obj;
		}
	}
	
    public static int sal ;
	
	static {
		sal = 70;
		System.out.println(sal);
	}
	
	{
		System.out.println("non static block 22"+super.b);
	}


}
