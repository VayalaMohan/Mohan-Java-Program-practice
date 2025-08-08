package com.file;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class ZipFileUtil {	

			
public static void main(String[] args) {
		
		List<String> arList = new ArrayList<String>();
		List<String> linList = new LinkedList<String>();
		Vector<String> vector = new Vector<String>();
		Stack<String> stack = new Stack<String>();
		stack.push("1");
		stack.push("2");
		
		stack.add("3");
		
		System.out.println(stack);
	
		Enumeration<String> env = vector.elements();
	}

}
