# Lab 2: Single Linked List

This lab contains two independent Java exercises. Each exercise has its own `Node.java` and `SinglyLinkedList.java`, so compile and run them from their respective directories.

## Exercise 1: Find Middle Node

```bash
cd Exercise1
javac *.java
java MiddleNodeDemo
```

The method counts the nodes, calculates `count / 2`, and traverses to that zero-based index. This returns the middle node for odd-sized lists and the second middle node for even-sized lists.

## Exercise 2: Delete Middle Node

```bash
cd Exercise2
javac *.java
java DeleteMiddleDemo
```

The method counts the nodes and finds the node immediately before the middle index. It bypasses the middle node by updating the previous node's `next` reference. An empty list is unchanged, and a one-node list becomes empty.
