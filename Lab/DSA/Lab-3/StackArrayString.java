import java.util.Scanner;

public class StackArray {
    private char[] stack; // Store characters in stack 
    private int top;
    private int capacity;

    public StackArray(int size) {
        capacity = size;
        stack = new char[capacity]; // Holding charactersin a char array 
        top = -1;
    }

    public void push(char item) {
        if (isFull()) {
            System.out.println("Stack is full. Cannot push item " + item);
        } else {
            stack[++top] = item;
        }
    }

    public char pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop item.");
            return '\0'; 
        } else {
            return stack[top--];
        }
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        StackArray stack = new StackArray(input.length());

        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }
        
        System.out.print("Reversed string: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println(); 
    }
}