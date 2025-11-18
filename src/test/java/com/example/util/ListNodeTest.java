package com.example.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class ListNodeTest {

    @Test
    void of1() {
        List<Integer> expect = List.of(1, 1, 2);
        List<Integer> actual = ListNode.getValues(ListNode.of(expect));
        assertThat(actual).isEqualTo(expect);
    }

    @Test
    void of2() {
        List<Integer> expect = List.of(1,1,2,3,3);
        List<Integer> actual = ListNode.getValues(ListNode.of(expect));
        assertThat(actual).isEqualTo(expect);
    }
}