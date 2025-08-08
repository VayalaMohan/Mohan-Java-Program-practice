package com.interview.program;

public class SortByTypes {
	
	public static void main(String[] args) {
		
		int[] rank = {7,3,4,6,9,2,7,5};
		int count = rank.length;
		int temp;
		for (int i = 0; i < count; i++) {
			for (int j = 1 + i; j < count; j++) {
				if (rank[i] > rank[j]) {
					
					temp = rank[j];
					rank[j] = rank[i];
					rank[i] = temp;
				}
			}
		}
		for(int ranks : rank) {
			System.out.println(ranks);
		}
	}

}
