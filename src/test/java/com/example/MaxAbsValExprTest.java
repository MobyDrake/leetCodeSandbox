package com.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class MaxAbsValExprTest {

    @Test
    void maxAbsValExpr() {
        assertThat(MaxAbsValExpr.maxAbsValExpr(new int[]{1, 2, 3, 4}, new int[]{-1, 4, 5, 6}))
                .isEqualTo(13);
        assertThat(MaxAbsValExpr.maxAbsValExpr(new int[]{1,-2,-5,0,10}, new int[]{0,-2,-1,-7,-4}))
                .isEqualTo(20);
    }
}