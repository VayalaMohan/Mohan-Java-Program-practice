package mohan.collection.practice;

import java.util.LinkedList;
import java.util.List;

public class ListUtil {
	
	public static void main(String[] args) {
		
		
        List<String> li2 = new LinkedList<>();
        li2.add("Java");
        li2.add("Python");
        li2.add("DSA");
        li2.add("Python");
        li2.add("python");
        
        li2.remove("Python");
        
        System.out.println("initial size() :"+li2.size() + "list: "+li2);
        
        
        
        
        
        
        
        
	}

}
