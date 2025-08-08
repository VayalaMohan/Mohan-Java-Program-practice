package com.array;

import java.util.Arrays;
import java.util.PriorityQueue;

public class LargestKthElementInArray {
	
	private static int findKthLargestValue(int[] array, int kth) {
		
		Arrays.sort(array);		
		return array[array.length - kth];
	}
	
	private static int findKthLargestValueByPriorityQueu(int[] array, int kth) {
		
		PriorityQueue<Integer> queue = new PriorityQueue<>();
		for(int val: array) {
			queue.add(val);
			if(queue.size() > kth) {
				queue.poll();
			}
		}
		
		return queue.peek();
	}
	
	
	
	public static void main(String[] args) {
		
		int[] values = {3, 2, 1, 5, 6, 4};
		
		System.out.println(findKthLargestValueByPriorityQueu(values, 3));
		
		/*
		 * int k = 2; PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // Iterate
		 * through the array for (int num : values) { minHeap.add(num); // Add element
		 * to the heap // If heap size exceeds k, remove the smallest element (root) if
		 * (minHeap.size() > k) { minHeap.poll(); } } // The root of the min-heap will
		 * be the Kth largest element System.out.println(minHeap.peek());
		 */
	}

}
