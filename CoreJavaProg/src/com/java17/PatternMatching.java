package com.java17;

public class PatternMatching {
	
	public static String getName(String key) {

		return switch (key) {
		case "A" -> "Mohan";
		case "B" -> "Bharath";
		default -> "None";
		};
	}
	
	public static String getNameLegacy(String key) {
		
       String res = null;
	   switch (key) {
		case "A" : res = "Mohan";
		break;
		case "B" : res = "Bharath";
		break;
		default : res = "None";
		}
	   
	   return res;
	   
	}

}
