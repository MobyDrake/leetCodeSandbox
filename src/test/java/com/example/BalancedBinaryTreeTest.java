package com.example;

import com.example.util.TreeNode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class BalancedBinaryTreeTest {

    /*
                  3
               9     20
              * *   15 7
     */
    @Test
    void isBalanced1() {
        //[3,9,20,null,null,15,7]

        TreeNode leftChild = new TreeNode(9, null, null);
        TreeNode rightChild = new TreeNode(20, new TreeNode(15), new TreeNode(7));
        TreeNode head = new TreeNode(3, leftChild, rightChild);
        assertThat(BalancedBinaryTree.isBalanced(head)).isTrue();
    }

    @Test
    void isBalanced2() {
        //[1,2,2,3,3,null,null,4,4]

        TreeNode leftChild = new TreeNode(2, new TreeNode(3, new TreeNode(4), new TreeNode(4)), new TreeNode(3));
        TreeNode head = new TreeNode(1, leftChild, new TreeNode(2));
        assertThat(BalancedBinaryTree.isBalanced(head)).isTrue();
    }

    @Test
    void isBalanced3() {
        //1,2,2,3,3,null,null,4,4

        TreeNode leftChild = new TreeNode(2, new TreeNode(3, new TreeNode(4), new TreeNode(4)), new TreeNode(3));
        TreeNode head = new TreeNode(1, leftChild, new TreeNode(2));
        assertThat(BalancedBinaryTree.isBalanced(head)).isTrue();
    }

    @Test
    void isBalanced4() {
        assertThat(BalancedBinaryTree.isBalanced(null)).isTrue();
    }
}