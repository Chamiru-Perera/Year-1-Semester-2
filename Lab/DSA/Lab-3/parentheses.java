import java.util.Scanner;

public class StackArray {
    private char[] stack;
    private int top;
    private int capacity;

    public StackArray(int size) {
        capacity = size;
        stack = new char[capacity];
        top = -1;
    }

    public void push(char item) {
        if (top == capacity - 1) {
            System.out.println("Stack is full.");
        } else {
            stack[++top] = item;
        }
    }

    public char pop() {
        if (top == -1) {
            return '\0';  
        } else {
            return stack[top--];
        }
    }

    public boolean isEmpty() { 
        return top == -1;
    }

    public boolean isBalanced(String str) {
        StackArray stack = new StackArray(str.length()); 

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
        
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false; 
                }

                char topChar = stack.pop(); 
                
                if ((ch == ')' && topChar != '(') ||
                    (ch == '}' && topChar != '{') ||
                    (ch == ']' && topChar != '[')) {
                    return false; 
                }
            }
        }

        return stack.isEmpty(); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a expression with parentheses:");
        String input = scanner.nextLine();

        StackArray stack = new StackArray(input.length());
        boolean result = stack.isBalanced(input);

        if (!result) {
            System.out.println("The expression has imbalanced parentheses.");
        }
    }
}