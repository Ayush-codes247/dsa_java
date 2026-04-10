package com.ayush.JavaCodes.linkedList;

public class DoublyLL {

    private Node head;
    private Node tail;
    private int size;

    private class Node{
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
            this.next = null;
            this.prev = null;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head != null) {
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        tail = head;
        node.next = null;
        if(head == null){
            node.prev = null;
            head = node;
            return;
        }
        while(tail.next != null){
            tail = tail.next;
        }
        node.prev = tail;
        tail.next = node;
    }

    public void insert(int after , int val){
        Node temp = getIndex(after);
        if(temp == null){
            System.out.println("No entry found for " + after);
            return;
        }
        Node node = new Node(val);

        node.next = temp.next;
        temp.next = node;
        node.prev = temp;
        if(node.next != null) {
            node.next.prev = node;
        }
    }

    public Node getIndex(int val){
        DoublyLL.Node node = head;
        while(node != null){
            if(node.value == val){
                return node;
            }
            node = node.next;
        }
        return null;
    }

    public void display(){
        Node node = head;
        tail = null;
        while(node != null){
            System.out.print(node.value + "<->");
            tail = node;
            node = node.next;
        }
        System.out.println("END!");
    }

    public void displayRev(){
        Node node = tail;
        while(node != null){
            System.out.print(node.value + "<->");
            node = node.prev;
        }
        System.out.println("END!");
    }


}
