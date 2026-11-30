public class StudentDoublyList {

    private class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student == null) {
            return false;
        }

        student.grade = newGrade;
        return true;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        if (current == null) {
            System.out.println("No student records.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Extra traversal method to demonstrate the doubly linked list backwards.
    public void displayBackward() {
        Node current = tail;

        System.out.println("\nStudent Records (Backward):");

        if (current == null) {
            System.out.println("No student records.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node searchNode = current.next;

            while (searchNode != null) {
                if (searchNode.data.grade < minNode.data.grade) {
                    minNode = searchNode;
                }
                searchNode = searchNode.next;
            }

            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node previous = current.prev;

            while (previous != null
                    && previous.data.grade > previous.next.data.grade) {
                Student temp = previous.data;
                previous.data = previous.next.data;
                previous.next.data = temp;

                previous = previous.prev;
            }

            current = current.next;
        }
    }
}
