package com.renzv.dsa.Tree;


class Node {
    int val; 
    Node left, right;

    public Node(int item) {
        val = item;
        left = right = null;
    }
}

public class TreeTraversal {
    Node root;

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.val + "->");
            inorder(root.right);
        }
    }

    void preorder(Node root) {
        if (root != null) {
            preorder(root.left);
            System.out.print(root.val + "->");
            preorder(root.right);
        }
    }

    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            System.out.print(root.val + "->");
            postorder(root.right);
        }
    }

    void printTree(Node root, int level, String prefix) {
        if (root != null) {
            System.out.println(" ".repeat(level * 4) + prefix + root.val);
            if (root.left != null || root.right != null) {
                printTree(root.left, level + 1, "L--- ");
                printTree(root.right, level + 1, "R--- ");
            }
        }
    }

    public static void main(String[] args) {
        TreeTraversal tree = new TreeTraversal();
        tree.root = new Node(1);
        tree.root.left = new Node(6);
        tree.root.right = new Node(8);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.println("Tree Structure:");
        tree.printTree(tree.root, 0, "Root: ");

        System.out.println("\nInorder traversal:");
        tree.inorder(tree.root);

        System.out.println("\nPreorder traversal:");
        tree.preorder(tree.root);

        System.out.println("\nPostorder traversal:");
        tree.postorder(tree.root);
    }
}