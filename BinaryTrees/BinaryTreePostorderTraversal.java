package BinaryTrees;

import java.util.*;

// LeetCode #145: Binary Tree Postorder Traversal (Easy)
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
public class BinaryTreePostorderTraversal {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    public void fillList(TreeNode root,List<Integer> ans){
        if(root==null){
            return;
        }
        fillList(root.left,ans);
        fillList(root.right,ans);
        ans.add(root.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        fillList(root,ans);
        return ans;
    }
}
