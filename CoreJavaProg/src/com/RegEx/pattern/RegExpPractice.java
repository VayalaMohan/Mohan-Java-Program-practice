package com.RegEx.pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExpPractice {
	
	public static void main(String[] args) {
		
		/*
		 * String pattern = "[a-z-A-Z0-9]{1}"; Pattern p = Pattern.compile(pattern);
		 * Matcher match = p.matcher("cv"); if(match.find()) {
		 * System.out.println("Founds...");
		 * 
		 * } else { System.out.println("Doesn't find"); }
		 */
		
		
		System.out.println(Pattern.matches("\\d{5,10}+$", "123456789"));
	}

}
