public class Queue {
    private char[] array;
    private int front;
    private int rear;
    private int size;

    public Queue(int capacity) {
        array = new char[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(char value) {
        if (size == array.length) {
            throw new RuntimeException("Queue is full");
        }

        rear = (rear + 1) % array.length;
        array[rear] = value;
        size++;
    }

    public char dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        char value = array[front];
        front = (front + 1) % array.length;
        size--;

        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
