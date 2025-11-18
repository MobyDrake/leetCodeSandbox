package com.example.util;

import java.util.LinkedList;
import java.util.List;

public class ListNode {
    public int val;
    public ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    public static ListNode of(List<Integer> values) {
        if (values.isEmpty()) {
            return null;
        }

        if (values.size() == 1) {
            return new ListNode(values.getFirst());
        }

        ListNode head = new ListNode(values.getFirst());
        ListNode current = head;
        for (int i = 1; i < values.size(); i++) {
            current.next = new ListNode(values.get(i));
            current = current.next;
        }
        return head;
    }

    public static List<Integer> getValues(ListNode listNode) {
        var resultList = new LinkedList<Integer>();

        while (listNode != null) {
            resultList.add(listNode.val);
            listNode = listNode.next;
        }

        return resultList;
    }

}
