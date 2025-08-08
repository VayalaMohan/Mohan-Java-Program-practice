package com.liaison.interview.pro;

import java.util.regex.Pattern;

public class LiaisonInterviewPrograms {
	
	public static void main(String[] args) {		
		
		//best approach    
		boolean isUpperCase = Character.isUpperCase("Moha".charAt(0));
		
		//approach 1
		if ("mohan".startsWith("Mohan".substring(0, 1).toUpperCase())) {
			System.out.println("Starts with Capital");			
		}
		//approach2
		String pattern = "^[A-Z]";
		boolean p = Pattern.matches(pattern, "Mohan");
        System.out.println(p);
        
        
	}

}
