package com.ayush.JavaCodes.linkedList;

public class LinkedList {

    private Node head;
    private Node tail;
    private int size;

    public LinkedList(){
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
        size++;
    }

    public void insertLast(int val){
        if(tail == null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }

    public void insert(int val , int index){
        if(index == 0){
            insertFirst(val);
        }

        if(index == size){
            insertLast(val);
        }

        Node temp = head;
        for(int i = 1 ; i < index ; i++){
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        size++;
    }

    public void insertRec(int val, int index){
        head = insertRec(val, index, head);
    }

    private Node insertRec(int val, int index, Node node){
        if(index == 0){
            Node temp = new Node(val, node);
            size++;
            return temp;
        }
        node.next = insertRec(val, index - 1, node.next);
        return node;
    }

    public int deleteFirst(){
        int val = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return val;
    }

    public int deleteLast(){
        if(size <= 1){
            return deleteFirst();
        }
        Node secondLast = getNode(size-2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;
    }

    public int deleteIndex(int index){
        if(index == 0){
            return deleteFirst();
        }
        if(index == size){
            return deleteLast();
        }

        Node prevNode = getNode(index - 1);
        int val = (prevNode.next).value;
        prevNode.next = (prevNode.next).next;
        size--;
        return val;
    }

    public Node getNode(int index){
        Node node = head;
        for(int i = 0 ; i < index ; i++){
            node = node.next;
        }
        return node;
    }

    public int getIndex(int val){
        Node node = head;
        int count = 0;
        while(node != null){
            if(node.value == val){
                return count;
            }
            node = node.next;
            count++;
        }
        return -1;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END!");
        System.out.println("The size of list is : " + size);
    }


    // Questions
    //LEETCODE_83
    public void removeDupes(){
        Node node = head;
        while(node.next != null){
            if(node.value ==  node.next.value){
                node.next = node.next.next;
            }else{
                node = node.next;
            }
        }
    }

    //LEETCODE_21

    public static LinkedList mergeLL(LinkedList first, LinkedList second){
        Node f = first.head;
        Node s = second.head;

        LinkedList ans = new LinkedList();

        while(f != null && s != null) {
            if (f.value < s.value) {
                ans.insertLast(f.value);
                f = f.next;
            } else {
                ans.insertLast(s.value);
                s = s.next;
            }
        }

            while( f != null){
                ans.insertLast(f.value);
                f = f.next;
            }

            while(s != null) {
                ans.insertLast(s.value);
                s = s.next;
            }
        return ans;
    }

    public void reverseRec(Node node){
        if(node == tail){
            head = tail;
            return;
        }

        reverseRec(node.next);
        tail.next = node;
        tail = node;
        tail.next = null;
    }


    private class Node {
        private int value;
        private Node next;

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

        public Node(int value) {
            this.value = value;
        }
    }
}
