package BinaryTrees;

// Computes the total sum of all node values in a binary tree recursively.
public class SumOfNodes {
    public static int sumOfNodes(TreeUtils.TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftSum = sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);
        return leftSum + rightSum + root.data;
    }
}
