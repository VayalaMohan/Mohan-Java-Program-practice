package com.interview.program;

import java.util.ArrayList;
import java.util.List;

public class FebonacciSerices {

	public static void main(String[] args) {

		int startValue = 0;
		int increment = 1;
		int max = 100;
		int sum = 0;

		List<Integer> febSeries = new ArrayList<Integer>();
		febSeries.add(increment);
		febSeries.add(startValue);
		while (increment + startValue < max) {

			sum = increment + startValue;
			startValue = increment;
			increment = sum;
			febSeries.add(sum);
		}
		
		System.out.println(febSeries);

	}
}
