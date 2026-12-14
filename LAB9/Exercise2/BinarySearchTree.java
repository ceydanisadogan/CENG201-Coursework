import java.util.Scanner;

public class BinarySearchTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Insert a value into the BST.
    public static Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    // Find the smallest node in a subtree.
    public static Node findMin(Node node) {
        while (node != null && node.left != null) {
            node = node.left;
        }

        return node;
    }

    // Delete a node using the three BST deletion cases.
    public static Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            // Case 1: No children (leaf node).
            if (node.left == null && node.right == null) {
                return null;
            }

            // Case 2: Only a right child.
            if (node.left == null) {
                return node.right;
            }

            // Case 2: Only a left child.
            if (node.right == null) {
                return node.left;
            }

            // Case 3: Two children. Use the inorder successor.
            Node successor = findMin(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }

        return node;
    }

    // Left -> Root -> Right
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Root -> Left -> Right
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node root = null;

        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }

        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        // Case 1: Delete a leaf node.
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();
        root = delete(root, leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 2: Delete a node with one child.
        System.out.print("\n\nEnter a node with one child to delete: ");
        int oneChildValue = input.nextInt();
        root = delete(root, oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 3: Delete a node with two children.
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();
        root = delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        System.out.println("\n\nFinal BST:");
        System.out.print("Preorder: ");
        preorder(root);

        input.close();
    }
}
