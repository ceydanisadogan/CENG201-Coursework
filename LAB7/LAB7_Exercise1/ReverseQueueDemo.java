public class ReverseQueueDemo {

    public static void reverseQueue(Queue queue1, Queue queue2) {
        // Base case: all elements have been removed from queue1.
        if (queue1.isEmpty()) {
            return;
        }

        // Remove the front element.
        int value = queue1.dequeue();

        // Reverse the remaining elements first.
        reverseQueue(queue1, queue2);

        // Add the removed element after the recursive call.
        queue2.enqueue(value);
    }

    public static void main(String[] args) {
        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}
