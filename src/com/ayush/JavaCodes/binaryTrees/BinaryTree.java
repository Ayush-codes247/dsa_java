package com.ayush.JavaCodes.binaryTrees;

import java.util.Scanner;

public class BinaryTree {
    public BinaryTree(){}

    private static class Node{
        private final int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    private Node root;

    //Insert Elements

    public void populate(Scanner scan){
        System.out.println("Enter the root element value");
        int value = scan.nextInt();
        root = new Node(value);
        populate(scan, root);
    }

    private void populate(Scanner scan, Node node){
        System.out.println("Do you want to enter left of " + node.value + "?");
        boolean left = scan.nextBoolean();
        if(left){
            System.out.println("Enter the value you wish to add: ");
            int value = scan.nextInt();
            node.left = new Node(value);
            populate(scan, node.left);
        }

        System.out.println("Do you want to enter right of " + node.value + "?");
        boolean right = scan.nextBoolean();
        if(right){
            System.out.println("Enter the value you wish to add: ");
            int value = scan.nextInt();
            node.right = new Node(value);
            populate(scan, node.right);
        }
    }

    public void display(){
        display(root, "");
    }

    private void display(Node node, String indent){
        if(node == null){
            return;
        }
        System.out.println(indent + node.value);
        display(node.left, indent + "\t");
        display(node.right, indent + "\t");
    }
}
