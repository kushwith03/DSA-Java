package BinaryTrees;

import java.util.*;

// LeetCode #102: Binary Tree Level Order Traversal (Medium)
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
public class BinaryTreeLevelOrderTraversal {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    // public void fillList(TreeNode root,List<List<Integer>> ans){
    //     if(root==null){
    //         return;
    //     }
    //     Queue<TreeNode> queue=new LinkedList<>();
    //     queue.add(root);
    //     queue.add(null);
    //     List<Integer> currList=new ArrayList<>();
    //     while(!queue.isEmpty()){
    //         TreeNode curr=queue.poll();
    //         if(curr!=null){
    //             currList.add(curr.val);
    //             if(curr.left!=null) queue.add(curr.left);
    //             if(curr.right!=null) queue.add(curr.right);
    //         }else{
    //             if(queue.isEmpty()){
    //                 ans.add(currList);
    //                 break;
    //             }else{
    //                 ans.add(currList);
    //                 currList=new LinkedList<>();
    //                 queue.add(null);
    //             }
    //         }
    //     }
    // }
    public void fillList(TreeNode root,List<List<Integer>> ans){
        if(root==null){
            return;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        List<Integer> currList=new ArrayList<>();
        while(!queue.isEmpty()){
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode curr=queue.poll();
                if(curr!=null){
                    currList.add(curr.val);
                    if(curr.left!=null) queue.add(curr.left);
                    if(curr.right!=null) queue.add(curr.right);
                }
            }
            ans.add(currList);
            currList=new LinkedList<>();
        }
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        fillList(root,ans);
        return ans;
    }
}
