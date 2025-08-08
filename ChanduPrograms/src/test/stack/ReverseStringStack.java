package test.stack;
import java.util.Stack;
public class ReverseStringStack {
    public static void main(String[] args) {
        String s="sample";

        Stack<Character> stack = new Stack();
        char[] chars = s.toCharArray();
        for(char c:chars) {
            stack.push(c);
        }

        for(int i=0;i<s.length();i++) {
            chars[i]=stack.pop();
        }

        System.out.println(chars);
    }
}
