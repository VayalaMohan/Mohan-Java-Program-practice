package stack;

import java.util.*;

public class Suming {
    public static void main(String[] args) {

        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println(stack.peek());
        System.out.println(stack.pop());


        System.out.println(stack);
    }


    public static class Stack {

      int stack[] = new int[100];

      int top;

      public void push(int data) {
          stack[top] =data;
          top++;
      }

      public int peek(){
          int data;
          data = stack[top-1];
          return data;
      }


        public int pop() {
          top--;
          int data = stack[top];
          return data;
        }
    }

}
