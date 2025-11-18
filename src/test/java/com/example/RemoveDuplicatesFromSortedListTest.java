package com.example;

import com.example.util.ListNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesFromSortedListTest {

    @Test
    void deleteDuplicates1() {
        List<Integer> expectedValues = List.of(1, 2);
        ListNode targetNode = RemoveDuplicatesFromSortedList.deleteDuplicates(ListNode.of(List.of(1, 1, 2)));
        List<Integer> actualValues = ListNode.getValues(targetNode);

        assertThat(actualValues).isEqualTo(expectedValues);
    }

    @Test
    void deleteDuplicates2() {
        List<Integer> expectedValues = List.of(1, 2, 3);
        ListNode targetNode = RemoveDuplicatesFromSortedList.deleteDuplicates(ListNode.of(List.of(1, 1, 2, 3, 3)));
        List<Integer> actualValues = ListNode.getValues(targetNode);

        assertThat(actualValues).isEqualTo(expectedValues);
    }

    @Test
    void deleteDuplicates3() {
        List<Integer> expectedValues = List.of();
        ListNode targetNode = RemoveDuplicatesFromSortedList.deleteDuplicates(ListNode.of(List.of()));
        List<Integer> actualValues = ListNode.getValues(targetNode);

        assertThat(actualValues).isEqualTo(expectedValues);
    }
}