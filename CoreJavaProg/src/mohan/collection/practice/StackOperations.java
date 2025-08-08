package mohan.collection.practice;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class StackOperations {
	
	public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack); // Output: Stack: [10, 20, 30]

        int topElementPeek = stack.peek();
        System.out.println("Top element (peek): " + topElementPeek); // Output: Top element (peek): 30
        System.out.println("Stack after peek: " + stack); // Output: Stack after peek: [10, 20, 30]
        
        topElementPeek = stack.peek();
        System.out.println("Top element (peek): " + topElementPeek); // Output: Top element (peek): 30
        System.out.println("Stack after peek: " + stack); // Output: Stack after peek: [10, 20, 30]

        
        int topElementPop = stack.pop();
        System.out.println("Top element (pop): " + topElementPop); // Output: Top element (pop): 30
        System.out.println("Stack after pop: " + stack); // Output: Stack after pop: [10, 20]
        
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1); // Enqueue
        queue.offer(2);
        int element = queue.poll(); // Dequeue (returns 1)
        
        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(100);
        deque.offerFirst(1); // Add to front
        deque.offerLast(2);  // Add to rear
        System.out.println("deque: "+deque);
        int first = deque.pollFirst(); // Remove from front (returns 1)
        int last = deque.pollLast();  // Remove from rear (returns 2)
        System.out.println("deque deleted: "+deque);
        
        
    }

}
