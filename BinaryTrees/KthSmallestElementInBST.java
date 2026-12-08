package BinaryTrees;

import java.util.*;

// LeetCode #230: Kth Smallest Element in a BST (Medium)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class KthSmallestElementInBST {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    int count=0;
    public TreeNode helper(TreeNode root,int k){
        if(root==null){
            return null;
        }
        TreeNode left=helper(root.left,k);
        if(left!=null){
            return left;
        }
        count++;
        if(k==count){
            return root;
        }
        return helper(root.right,k);
    }

    public void helper2(TreeNode root,int k,PriorityQueue<Integer> queue){
        if(root==null){
            return;
        }
        helper2(root.left,k,queue);
        queue.add(root.val);
        if(queue.size()>k) queue.poll();
        helper2(root.right,k,queue);
    }
    public int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> queue=new PriorityQueue<>(Collections.reverseOrder());
        helper2(root,k,queue);
        return queue.peek();

        //return helper(root,k).val;
        
    }
}
