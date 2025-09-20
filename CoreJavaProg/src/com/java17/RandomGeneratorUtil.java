package com.java17;

import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

public class RandomGeneratorUtil {
	
	public static void main(String[] args) {
		
		RandomGenerator RanGe = RandomGeneratorFactory.getDefault().create();
		System.out.println(RanGe.getClass());
		
		System.out.println(RanGe.nextInt(1000));
	}

}
