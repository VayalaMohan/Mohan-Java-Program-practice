package com.oops;

import java.util.Scanner;

public class A {
	
	public static void main(String[] argh) {
		
		
		//Scanner in = new Scanner(System.in);
		//int t = in.nextInt();
		//for (int i = 0; i < t; i++) {
			int a = 5;//in.nextInt();
			int b = 3;//in.nextInt();
			int n = 5;//in.nextInt();
			if (b > 0 && n >= 1) {
				for (int k = 0; k < n; k++) {
					int result = 5;
					int sum = 0;
					for (int j = 0; j <= k; j++) {
						sum = (int) (Math.pow(2, j) * b);
						//System.out.println("sum"+sum);
						result = result + sum;
					}
					System.out.print(result + " ");
				}
				System.out.println();
			}

		//}
		//in.close();
	}
}
