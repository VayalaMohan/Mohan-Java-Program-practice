package com.basic.concept;

public class AutoBoxUnBox {
	
	public static void main(String[] args) {
		
		int a = 0;
		Integer aa = 100;		
		Integer bb = Integer.valueOf(a);
		int b = aa.intValue();
		System.out.println(bb);
		System.out.println(b);
		
		
	}

}
