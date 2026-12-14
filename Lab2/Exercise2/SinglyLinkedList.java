/**
 * SinglyLinkedList.java
 * Represents a singly linked list.
 * Your Name: Ceyda Nisa Doğan
 * Your Student ID: ___________________
 * Your Date: 14.12.2026
 */
public class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // Add a node to the end of the list.
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Display the linked list.
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Delete the middle node. For an even-sized list, delete the second middle.
    public void deleteMiddle() {
        if (head == null) {
            return;
        }

        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        if (count == 1) {
            head = null;
            return;
        }

        int middleIndex = count / 2;
        Node previous = head;
        for (int i = 0; i < middleIndex - 1; i++) {
            previous = previous.next;
        }
        previous.next = previous.next.next;
    }

    public Node getHead() {
        return head;
    }
}
