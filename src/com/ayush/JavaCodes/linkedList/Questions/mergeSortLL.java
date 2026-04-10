package com.ayush.JavaCodes.linkedList.Questions;

public class mergeSortLL {
    public ListNode sortList(ListNode head){
        if(head == null ||head.next == null){
            return head;
        }

        ListNode mid = getMiddle(head);

        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        return mergeLL(left, right);
    }
    public ListNode getMiddle(ListNode head){
      ListNode fast = head;
      ListNode slow = head;

      while(fast != null && fast.next != null){
          fast = fast.next.next;
          slow = slow.next;
      }
      return slow;
    }

    public ListNode mergeLL(ListNode l1, ListNode l2){
        ListNode dummyHead = new ListNode();
        ListNode tail = dummyHead;

        while(l1 != null && l2 != null){
            if(l1.val < l2.val){
                tail.next = l1;
                l1 = l1.next;
                tail = tail.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
                tail = tail.next;
            }
        }

        tail.next = (l1 != null) ? l1 : l2;

        return dummyHead.next;
    }


    public class ListNode {
        int val;
        ListNode next;

        ListNode() {

        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
