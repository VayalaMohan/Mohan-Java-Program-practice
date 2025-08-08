package com.str.Util;

public class StringUtil {
	
	public static void main(String[] args) {
		
		boolean flag = "abc".endsWith("d");
		System.out.println(flag);
		
		String formate = new String().format("String is %f and %f", 10f, 11f);
		
		System.out.println(formate);
	}

}
