package com.ayush.JavaCodes.binaryTrees;

public class Main {
    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//        BinaryTree tree = new BinaryTree();
//        BinarySearchTree bst = new BinarySearchTree();
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        bst.populateSorted(arr);
//        bst.display();
//        tree.populate(scan);
//        tree.display();
        AVL tree = new AVL();
        for(int i = 0; i < 1000; i++){
            tree.insert(i);
        }
        System.out.println(tree.height());
    }
}
