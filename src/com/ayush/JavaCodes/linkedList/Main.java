package com.ayush.JavaCodes.linkedList;

public class Main {
    public static void main(String[] args) {
    LinkedList first = new LinkedList();
    LinkedList second = new LinkedList();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);
        first.insertLast(7);
        first.insertLast(9);
        first.insertLast(12);

        first.display();
        first.reverseRec(first.getNode(3));
        first.display();
//
//        second.insertLast(1);
//        second.insertLast(2);
//        second.insertLast(7);
//        second.insertLast(19);
//
//        LinkedList ans = LinkedList.mergeLL(first, second);
//        ans.display();

//        System.out.println(list.getIndex(19));

        DoublyLL dll = new DoublyLL();
        dll.insertFirst(12);
        dll.insertFirst(13);
        dll.insertFirst(11);

        dll.insert(13, 41);
        dll.insert(9 , 23);

        dll.insertLast(22);
        dll.insertLast(23);
        dll.insertLast(21);

//        dll.display();
//        dll.displayRev();
    }
}
