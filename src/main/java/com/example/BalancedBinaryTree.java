package com.example;

import com.example.util.TreeNode;

public class BalancedBinaryTree {

    public static boolean isBalanced(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) {
            return true;
        }
        return isBalancedChildren(root) && isBalanced(root.left) && isBalanced(root.right);
    }

    private static boolean isBalancedChildren(TreeNode root) {
        return Math.abs(depth(root.left) - depth(root.right)) <= 1;
    }

    private static int depth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = 1 + depth(root.left);
        int rightDepth = 1 + depth(root.right);
        return Math.max(leftDepth, rightDepth);
    }
}
