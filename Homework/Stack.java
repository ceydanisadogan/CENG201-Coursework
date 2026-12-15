public class Stack {
    private char[] array;
    private int top;

    public Stack(int capacity) {
        array = new char[capacity];
        top = -1;
    }

    public void push(char value) {
        if (top == array.length - 1) {
            throw new RuntimeException("Stack is full");
        }
        array[++top] = value;
    }

    public char pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return array[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
