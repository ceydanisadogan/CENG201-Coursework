# Lab 7 - Recursive Algorithms and Sorting Algorithms

## Exercise 1 - Reverse a Queue Using Two Queues and Recursion

Files: `LAB7_Exercise1/Node.java`, `Queue.java`, `ReverseQueueDemo.java`

Compile and run:

```bash
cd LAB7_Exercise1
javac *.java
java ReverseQueueDemo
```

The recursive method removes each value from Queue 1, recursively processes the remaining queue, and enqueues the removed value into Queue 2 while recursion returns.

**Question 1:** If `queue2.enqueue(value)` is placed before the recursive call, elements are inserted into Queue 2 in their original order, so the queue is not reversed.

**Question 2:** Time complexity is **O(n)** because each element is dequeued and enqueued once. The recursion uses **O(n)** call-stack space.

## Exercise 2 - Student Assignment Management System

Files: `LAB7_Exercise2/Student.java`, `StudentQueue.java`, `StudentDoublyList.java`, `Main.java`

Compile and run:

```bash
cd LAB7_Exercise2
javac *.java
java Main
```

The queue uses a singly linked list and FIFO order. The student records are stored in a doubly linked list with head and tail references. The list supports forward and backward traversal, insertion, search, grade update, deletion, Selection Sort, and Insertion Sort.

## Part D - Time Complexity

| Data structure / operation | Best case | Worst case |
|---|---:|---:|
| Queue - Enqueue (with rear) | O(1) | O(1) |
| Queue - Dequeue | O(1) | O(1) |
| Doubly Linked List - Insert at end (with tail) | O(1) | O(1) |
| Doubly Linked List - Search by ID | O(1) | O(n) |
| Doubly Linked List - Delete by ID | O(1) | O(n) |
| Selection Sort | O(n^2) | O(n^2) |
| Insertion Sort | O(n) | O(n^2) |

**Why do the sorting algorithms have different complexities?**

Selection Sort scans the remaining unsorted part to find the minimum element on every pass, regardless of the initial order. Therefore, its best and worst cases are both O(n^2).

Insertion Sort compares each element with the already sorted part. If the list is already sorted, each element needs only one comparison, so the best case is O(n). If the list is in reverse order, elements must move across the sorted part, giving O(n^2) in the worst case.
