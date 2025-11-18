package com.example;

import com.example.util.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class WalkTree {

    public static List<Integer> walkTreeLeftToRight(TreeNode node) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<Integer> values = new ArrayList<>();
        queue.offer(node);
        while (!queue.isEmpty()) {
            TreeNode tempNode = queue.poll();
            values.add(tempNode.val);
            if (tempNode.left != null) {
                queue.offer(tempNode.left);
            }
            if (tempNode.right != null) {
                queue.offer(tempNode.right);
            }
        }
        return values;
    }
}
