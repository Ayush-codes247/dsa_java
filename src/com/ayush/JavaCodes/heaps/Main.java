package com.ayush.JavaCodes.heaps;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        Heap<Integer> heap = new Heap<>();

        heap.insert(24);
        heap.insert(45);
        heap.insert(21);
        heap.insert(19);
        heap.insert(98);
        heap.insert(42);
        heap.insert(75);
        heap.insert(2);

        ArrayList<Integer> list = heap.heapSort();
        System.out.println(list);
    }
}
