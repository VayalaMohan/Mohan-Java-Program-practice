package com.interview.program;

public class Factorial {
	
	//factorial
	public static void getFactorial(int number) {
		int result = 1;
		int input = number;
		while(input > 0) {			
			result  = result * input;
			input--;
		}
		
		System.out.printf("Factorial : INPUT :%d and RESULT :%d", number, result);
	}

	// remove duplicate from array
	public static void RemoveDuplicate() {

		int student[] = { 1, 1, 2, 2, 2, 3, 3 };
		int removeList[] = new int[student.length];
		int temp = 0;
		for (int i = 0; i < student.length -1; i++) {
			if(student[i] != student[i+1]) {
				removeList[temp] = student[i]; 
				temp++;
			}
		}
		removeList[temp] = student[student.length -1];
		for (int j = 0; j <= temp; j++) {
			System.out.println(removeList[j]);
		}
	}
	
	// remove duplicate from array
		public static void removeDuplicate() {

			int student[] = { 1, 1, 2, 2, 2, 3, 3 };
			int removeList[] = new int[student.length];
			int temp = 0;
			for (int i = 0; i < student.length -1; i++) {
				if(student[i] != student[i+1]) {
					removeList[temp] = student[i]; 
					temp++;
				}
			}
			removeList[temp] = student[student.length -1];
			for (int j = 0; j <= temp; j++) {
				System.out.println(removeList[j]);
			}
		}
	
	public static void main(String[] args) {
		
		RemoveDuplicate();
		removeDuplicate();
		String name = "Mohan";
		switch (name) { 	
		case "Mohan": System.out.println(name);
			break;
		case "Vayala": System.out.println(name);
		break;
		default:
			break;
		}
	}

}
