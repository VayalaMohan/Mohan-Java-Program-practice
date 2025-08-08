package com.basic.prog;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class BasicProgUtil {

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

	private static boolean getPrimeNumber() {
      int div = 2;
      int input = 12;
      while (input > div) {
    	  if (input % div == 0) {
    		  return false;    		  
    	  }
    	  div++;
      }
      return true;
		 
	}

	private static void getReverseNum(int value) {

		int resultValue = 0;
		int reverseValue = 0;
		while (value > 0) {

			reverseValue = value % 10;
			value = value / 10;
			resultValue = resultValue * 10 + reverseValue;

		}

		System.out.println(resultValue);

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

		if(getPrimeNumber()){
			System.out.println("Prime");
		} else {
			System.out.println("Not a prime number-");
		}
	}

}
