package com.core.program;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Program {
	
	public static void main(String[] args) {
		
		String name = "Mohan1990";
		Pattern pattern = Pattern.compile("^[A-Z]");
		Matcher match = pattern.matcher(name); 
		System.out.println(match.find());
		
	}

}
