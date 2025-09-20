package com.basic.prog;

public class JavaProgPractice {

	// fibonacci series ....1,1,2,3,5...
	public static void getFebonacciSeries() {

		int fiboValue = 0;
		int previous = 0;
		int next = 1;
		int sum = 0;
		int fibseries = 100;
		System.out.println(previous);
		System.out.println(next);
		while(fibseries >= sum) {			
			fiboValue = previous + next;
			previous = next;
			next = fiboValue;
			sum += fiboValue;
			System.out.println(fiboValue);		
		}
		
	}

	public static void isPrimeNumber() {

		int input = 6;
		if (input == 2 || input == 3) {
			System.out.println("prime :" + input);
			return;
		}

		for (int i = 2; i <= Math.sqrt(input); i++) {

			if (input % i == 0) {

				System.out.println("Not prime number" + input);
				return;

			}
		}
		System.out.println("prime :" + input);

	}
	
	public static void getPalindrome() {
		
		String input = "Teet";
		char []array = input.toCharArray();
		StringBuilder sb = new StringBuilder();
		for (int i = array.length -1 ; i >= 0; i--) {
			sb.append(array[i]);		
		}
		
		if (input.equals(sb.toString())) {
			System.out.println("Palindrome" +  input);
		} else {
			System.out.println("Not palendrome" + input);
		}
		
		
	}
	
	public static boolean isPalindromString(String text){
	       String reverse = reverse(text);
	       if(text.equals(reverse)){
	           return true;
	       }
	     
	       return false;
	    }
	
	 public static String reverse(String input){
	        if(input == null || input.isEmpty()){
	            return input;
	        }
	       
	        return input.charAt(input.length()- 1) + reverse(input.substring(0, input.length() - 1));
	    }
	 
	 public static boolean factorial(int input){
	       
		   int result = 1;
		   while(input >= 1) {
			   result = result *  input;
			   input--;
			   
		   }
		   System.out.println(result);
		 
		 return false;
	       
	    }
	
	public static void main(String[] args) {
		getFebonacciSeries();
		//isPrimeNumber();
		//isPalindromString("mom");
		//factorial(5);
	}

}
