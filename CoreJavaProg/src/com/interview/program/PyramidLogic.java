package com.interview.program;

/*Use Step Into (F5), 
Step Over (F6), 
Step Out (F7) or
Resume (F8) to next break point*/

public class PyramidLogic {
	
	static void getBalance() {
		System.out.print("getBalance ");
		getName();
	}
	
	static void getName() {
		System.out.print("getName ");
	}
	
	public static void main(String[] args) {
		
		int len = 5;
		for (int i = 0; i<len; i++) {
			
			for (int j = len - i; j>1; j--) {
				System.out.print(" ");
			}
			for (int k = 0; k<=i; k++) {
				System.out.print("* ");
				getBalance();
			}
			
			System.out.println(" ");
		}
	}

}



