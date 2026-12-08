package LinkedList;

import java.util.*;

// LeetCode #61: Rotate List (Medium)
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class RotateList {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode rotateRight(ListNode head, int k) {
        if(k==0 || head==null || head.next==null){
            return head;
        }
        int size=0;
        ListNode temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        k=k%size;
        if(k==0){
            return head;
        }
        temp=head;
        int i=0;
        while(i<(size-k-1)){
            i++;
            temp=temp.next;
        }
        ListNode newHead=temp.next;
        ListNode prev=newHead;
        temp.next=null;
        temp=newHead;
        while(temp!=null){
            prev=temp;
            temp=temp.next;
        }
        prev.next=head;
        return newHead;
    }
}
