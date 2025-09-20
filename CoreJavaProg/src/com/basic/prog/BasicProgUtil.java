package com.basic.prog;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class BasicProgUtil {
	
private static void getTriangle() {
	
	int len = 5;
	
	for(int i = 1; i <= len; i++) {
		
		for(int j = i; j < len; j++) {
			System.out.print(" ");
		}
        for(int k = len -i; k < len; k++) {
			System.out.print(" *");
		}
        System.out.println();
		
	}
	getReverseTriangle();
}

private static void getReverseTriangle() {
	
	int len = 5;
	
	for(int i = 0; i < len; i++) {
		
		for(int k = len -i; k < len; k++) {
			System.out.print(" ");
		}
		
		for(int j = i; j < len; j++) {
			System.out.print(" *");
		}
        
        System.out.println();
		
	}
} 
	
private static void sortingNumber() {
	int[] orgArray = {1,2,1,3};
	int len = orgArray.length;
	
	for(int i = 0; i < len -1; i++) {
		for(int j = 0; j < len -i -1; j++) {
			if(orgArray[j] > orgArray[j + 1]) {
				int tmp = orgArray[j + 1];
				orgArray[j + 1] = orgArray[j];
				orgArray[j] = tmp;				
			}
		}		
	}
	
	for(int i = 0; i< orgArray.length; i++) {
		System.out.println(orgArray[i]);
	}
	
}	
private static void removeDuplicateInArray() {
		
		int[] orgArray = {1,2,1,3,6,3,1};
		Arrays.sort(orgArray);
		int[] uniqueArray = new int[orgArray.length];
		int count = 0;
		for(int i = 0; i < orgArray.length -1; i++) {
			  if(orgArray[i] != orgArray[i+1]) {
				  uniqueArray[count++] = orgArray[i];
				  
			  }				
		}		
		uniqueArray[count++] = orgArray[orgArray.length -1];
		
		for(int i = 0; i < count; i++) {
			System.out.println(uniqueArray[i]);
		}
	}
	
	private static void removeDuplicateInArray2() {
		
		int[] orgArray = {1,2,1,3,6,3,1};
		//Arrays.sort(orgArray);
		boolean[] isDupArray = new boolean[orgArray.length];
		int[] uniqueArray = new int[orgArray.length];
		int count = 0;
		for(int i = 0; i < orgArray.length; i++) {
			if(isDupArray[i]) {
				continue;
			}			
			for(int j = i; j < orgArray.length -1; j++) {
				if(orgArray[i] == orgArray[j+1]) {
					isDupArray[j+1] = true;
				}		
			}		
		}
		
		for(int i = 0; i < orgArray.length; i++) {
			if(!isDupArray[i]) {	
				uniqueArray[count++] = orgArray[i];
			}
		}
		
		for(int i = 0; i < count; i++) {
			System.out.println(uniqueArray[i]);
		}
		
		
		
	}
	
	
	private static void getFactorial(int number) {
		
		int factorial = 1;
		while(number > 1) {
			factorial = factorial * number;
			number--;
		}
		
		System.out.println("Factorial number : " + factorial);
	}

	private void isEven() {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter number");
		int num = sc.nextInt();

		if (num % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("odd");
		}
	}

	private static boolean getPrimeNumber(int number) {
        
		 if(number <= 1) {
			 return false;
		 }
		 
		 for(int i =2; i <= Math.sqrt(number); i++) {
			 if(number % i == 0) {
				 return false;
			 }
		 }
		 
		 return true;
	}

	private static void getReverseNum(int value) {

		int reversed = 0;

        while (value != 0) {
            int digit = value % 10;       // get last digit
            reversed = reversed * 10 + digit; // append digit
            value = value /10;                 // remove last digit
        }

        System.out.println("Reversed Number: " + reversed);

	}
	
	private static void getReverseString(String value) {

		char[] array = value.toCharArray();
		int length = array.length;
		StringBuffer bf = new StringBuffer();
		for(int i = length; i > 0; i--) {
			bf.append(array[i -1]);			
		}
        System.out.println("Reversed String: " + bf.toString());

	}

	private static void getLargeNum() {

		int numbers[] = new int[]{32,43,53,54,32,65,63,88,43,23};
		int largeNum = numbers[0];
		for (int i = 1; i < numbers.length; i ++) {
			if (numbers[i] > largeNum) {
				largeNum = numbers[i];
			}
		}
		System.out.println(largeNum);
	}
	
	private static void reverseString() {
		
		Map<String, String> hMap = new HashMap<String, String>();
		hMap.put("1999", "Kalyan");
		hMap.put("299", "mohan");
		hMap.put("1111", "babu");
		
		Set<String> sets = hMap.keySet();
		for (String set : sets) {
			String value  = hMap.get(set);
			System.out.println(value);
			
		}
		
	}

	public static void main(String[] args) {

		getTriangle();
	}

}
