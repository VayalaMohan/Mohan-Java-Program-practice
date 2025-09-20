package com.java12;

import java.text.NumberFormat;

public class StringUtil {
	
	public static int getString(String value) {
		return 100;
	}
	
	public static void main(String[] args) {
		
		//indent
		String name = "Vayala Mohan senior developer";
		System.out.println("trim."+name.trim());
		System.out.println("indent2"+name.indent(5));
		System.out.println("indent-3"+name.indent(-3));
		System.err.println(name.transform(StringUtil::getString));
		
		NumberFormat nf = NumberFormat.getCompactNumberInstance();
		System.out.println(nf.format(1000));
	}

}
