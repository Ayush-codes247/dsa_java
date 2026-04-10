package com.ayush.JavaCodes.binaryTrees;

public class BinarySearchTree {
    public static class Node{
        private int value;
        Node left;
        Node right;
        int height;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node left, Node right, int height) {
            this.value = value;
            this.left = left;
            this.right = right;
            this.height = height;
        }

        public int getValue() {
            return value;
        }
    }

    private Node root;

    public BinarySearchTree() {
    }
    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty(){
        return root == null;
    }

    public void display(){
        display(root, "Root node: ");
    }

    private void display(Node node, String info) {
        if(node == null){
            return;
        }
        System.out.println(info + node.getValue());
        display(node.left, "Left node of " + node.getValue() + ": ");
        display(node.right, "Right node of " + node.getValue()+ ": ");
    }

    public void insert(int value){
        root =  insert(value, root);
    }

    private Node insert(int value, Node node){
        if (node == null){
            node = new Node(value);
            return node;
        }
        if(value < node.getValue()){
            node.left = insert(value, node.left);
        }
        else if(value > node.getValue()){
            node.right = insert(value, node.right);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }
    public boolean balanced(){
        return balanced(root);
    }
    private boolean balanced(Node node){
        if(node == null){
            return true;
        }
        return Math.abs(height(node.left)- height(node.right))<=1 && balanced(node.left) && balanced(node.right);
    }
    public void populate(int[] nums){
        for (int num : nums) {
            insert(num);
        }
    }
    public void populateSorted(int[] nums){
        populateSorted(nums, 0, nums.length);
    }

    private void populateSorted(int[] nums, int start, int end) {
        if(start>=end){
            return;
        }
        int mid = (start+end)/2;
        this.insert(nums[mid]);
        populateSorted(nums, start, mid);
        populateSorted(nums, mid+1, end);
    }
}





