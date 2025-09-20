package com.basic.prog;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.Vector;
public class DataStructureUtil {
	
	public static void main(String[] args) {
		
		List<String> arList = new ArrayList<String>();
		List<String> linList = new LinkedList<String>();
		Vector<String> vector = new Vector<String>();
		Stack<String> stack = new Stack<String>();
		Queue<String> queue = new LinkedList<String>();
		queue.peek();
	
		linList.add("ww1");
		linList.add("ww2");
		linList.add("ww3");
		linList.add("ww4");
		
		linList.add(2, "ww5");
		
		System.out.println(linList.get(2) + "size" + linList.size());
		
		
	}

}
