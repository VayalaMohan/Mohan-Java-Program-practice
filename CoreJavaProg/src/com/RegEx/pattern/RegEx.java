package com.RegEx.pattern;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegEx {
	
	private static Object object;

	public static void main(String[] args) {
		
		//number -> \\d  && non number -> \\D
		//space  -> \\S  && non space  -> \\S
		//alphanumaric -> \\w and \\W
		//special character -> 
		// x-  -> only one, x? -> 0 or 1 time, x+ -> 1 or more time , x* -> 0 or more times.
		
		//email validation
		String string = "^[a-zA-Z1-9_.-]+@+synechron+.com$";
		Pattern pattern = Pattern.compile(string);
		Matcher matcher = pattern.matcher("mohan123@synechron.com");
		
		if(matcher.find()) {
			System.out.println("email Matching....");
		} else {
			System.out.println("email Not matching....");
		}
		
		//phone number validation
		String phonenumber = "^\\d{4}$";
		Pattern phonePattern = Pattern.compile(phonenumber);
		Matcher phoneMatcher = phonePattern.matcher("1235");
		
		if(phoneMatcher.find()) {
			System.out.println("Valid phone number....");
		} else {
			System.out.println("InValid phone number....");
		}
		
		//file name
		String fileName = "[a-zA-Z0-9]+[.]txt$";
		Pattern fileNamePattern = Pattern.compile(fileName);
		
		File file =  new File("C:\\File");
        String[] fileList =  file.list();		
		for(String filename: fileList) {
			Matcher fileNameMatcher = fileNamePattern.matcher(filename);
			if(fileNameMatcher.find()) {
				//System.out.println("Valid file : "+ filename);
			} else {
				//System.out.println("InValid file : "+ filename);
			}
		}
	
	}

}
