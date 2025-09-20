package com.core.compare.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingUtil {
	
	
	public static void main(String[] args) {
		
		List<Integer> listRanks = new ArrayList<>();
		listRanks.add(100);
		listRanks.add(10000);
		listRanks.add(10);
		listRanks.add(1);
		listRanks.add(10);
		
		Collections.sort(listRanks, Comparator.reverseOrder());
		
		listRanks.forEach(a-> System.out.println(a));
		
	}

}
