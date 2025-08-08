package test.stack;

public class TestStack {

    int stack[] = new int[100];
    int top;

    public static void main(String[] args) {
        TestStack testStack = new TestStack();
        testStack.push(10);
        testStack.push(20);
        testStack.push(30);
        testStack.push(40);
        System.out.println(testStack.pop());//removes the element from stack and shoss
       System.out.println(testStack.peek());//just print the last top element
        System.out.println(testStack);
    }
    private int peek() {
        int data;
        data = stack[top-1];
        return data;
    }

    private int pop() {
        int data;
        top--;
        data =stack[top];

        return data;
    }

    private void push(int data) {
        stack[top] = data;
        top++;
    }
}
