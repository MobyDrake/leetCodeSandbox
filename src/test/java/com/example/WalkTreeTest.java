package com.example;

import com.example.util.TreeNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WalkTreeTest {

    @Test
    void walkTreeLeftToRight() {
        TreeNode node = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4,
                                new TreeNode(8), new TreeNode(9)),
                        new TreeNode(5,
                                new TreeNode(10,
                                        new TreeNode(13), null),
                                new TreeNode(11))),
                new TreeNode(3,
                        new TreeNode(6, new TreeNode(12), null),
                        new TreeNode(7)));
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13);
        assertEquals(expected, WalkTree.walkTreeLeftToRight(node));
    }
}