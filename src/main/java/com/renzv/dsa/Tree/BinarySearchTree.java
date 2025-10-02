package com.renzv.dsa.Tree;


class BinarySearchTree {
    Node root;

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    public BinarySearchTree() {
        root = null;
    }

    public void insert(int data) {
        root = insertRec(root,data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data < root.data)
            root.left = insertRec(root.left, data);
        else if (data > root.data)
            root.right = insertRec(root.right, data);
        return root;
    }

    public void printPreOrder() {
        printPreOrderRec(root);
    }

    private void printPreOrderRec(Node root) {
        if (root != null) {
            System.out.print(root.data + ", ");
            printPreOrderRec(root.left);
            printPreOrderRec(root.right);
        }
    }

    public void printInOrder() {
        printInOrderRec(root);
    }

    private void printInOrderRec(Node root) {
        if (root != null) {
            printInOrderRec(root.left);
            System.out.print(root.data + ", ");
            printInOrderRec(root.right);
        }
    }

    public void printPostOrder() {
        printPostOrderRec(root);
    }

    private void printPostOrderRec(Node root) {
        if (root != null) {
            printPostOrderRec(root.left);
            System.out.print(root.data + ", ");
            printPostOrderRec(root.right);
        }
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        System.out.print("Pre Order: ");
        bst.printPreOrder();
        System.out.println();

        System.out.print("Post Order: ");
        bst.printPostOrder();
        System.out.println();

        System.out.print("In Order: ");
        bst.printInOrder();
        System.out.println();
    }
}


