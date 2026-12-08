package LinkedList;

import java.util.*;

// LeetCode #2130: Maximum Twin Sum of a Linked List (Medium)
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
public class MaximumTwinSumOfALinkedList {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public int pairSum(ListNode head) {
        ListNode temp=head;
        ArrayList<Integer> ans=new ArrayList<>();
        while(temp!=null){
            ans.add(temp.val);
            temp=temp.next;
        }
        int max=0;
        for(int i=0;i<ans.size()/2;i++){
            max=Math.max(max,ans.get(i)+ans.get(ans.size()-i-1));
        }
        return max;
    }
}
