package com.github.mstepan.leetcode.medium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CombinationsTest {

    @Test
    void singleCombination() {
        assertEquals(List.of(List.of(1, 2, 3, 4)), Combinations.combine(4, 4));
    }

    @Test
    void returnsAllPairsInLexicographicOrder() {
        assertEquals(
                List.of(
                        List.of(1, 2),
                        List.of(1, 3),
                        List.of(1, 4),
                        List.of(2, 3),
                        List.of(2, 4),
                        List.of(3, 4)),
                Combinations.combine(4, 2));
    }

    @Test
    void smallestValidInput() {
        assertEquals(List.of(List.of(1)), Combinations.combine(1, 1));
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "21, 1", "3, 0", "3, 5", "4, 7"})
    void rejectsInvalidArguments(int n, int k) {
        assertThrows(IllegalArgumentException.class, () -> Combinations.combine(n, k));
    }
}
