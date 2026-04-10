package com.ayush.JavaCodes.binaryTrees;

public class AVL {
        public static class Node{
            private final int value;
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
        public int height(){
            return height(root);
        }
        private Node root;

        public AVL() {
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
            return rotate(node);
        }

        private Node rotate(Node node){
            //Left Heavy.
            if(height(node.left) - height(node.right)>1){
                if(height(node.left.left) - height(node.left.right)>0){
                    //Left-Left Case.
                    return rightRotate(node);
                }
                else{
                    node.left = leftRotate(node.left);
                    return rightRotate(node);
                }
            }
            if(height(node.left) - height(node.right) < -1){
                if(height(node.right.left) - height(node.right.right) <  0){
                    //Left-Left Case.
                    return leftRotate(node);
                }
                else{
                    node.right = rightRotate(node.right);
                    return leftRotate(node);
                }
            }
            return node;
        }

    private Node leftRotate(Node c) {
            Node p = c.right;
            Node t = p.left;

            c.right = t;
            p.left = c;

            c.height = Math.max(height(c.left), height(c.right)) + 1;
            p.height = Math.max(height(p.left), height(p.right)) + 1;
            return p;
    }

    private Node rightRotate(Node p) {
            Node c = p.left;
            Node t = c.right;

            c.right = p;
            p.left = t;
            p.height = Math.max(height(p.left), height(p.right)) + 1;
            c.height = Math.max(height(c.left), height(c.right)) + 1;
            return c;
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
