package com.java11;

import java.util.Optional;

public class StringUtil {
	
	public static void main(String[] args) {
		
		//isEmpty
		//isBlank
		String str = " ";
		System.out.println(str.isBlank());
		
		System.out.println(str.isEmpty());
		
		//Files Update
		//isEmpty
		Optional<String> opt = Optional.empty();
		if(opt.isEmpty()) {
			
		}
	}

}
