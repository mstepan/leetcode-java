package com.github.mstepan.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * 77. Combinations
 *
 * <p>https://leetcode.com/problems/combinations
 */
public class Combinations {

    public static List<List<Integer>> combine(int n, int k) {
        checkArgument(n >= 1 && n <= 20, "Incorrect value for 'n'");
        checkArgument(k >= 1 && k <= n, "Incorerct value for 'k'");

        List<List<Integer>> allResults = new ArrayList<>();

        generateRecursively(1, n, k, new ArrayList<>(k), allResults);

        return allResults;
    }

    private static void checkArgument(boolean condition, String errorMsg) {
        if (!condition) {
            throw new IllegalArgumentException(errorMsg);
        }
    }

    private static void generateRecursively(
            int cur, int n, int k, List<Integer> solution, List<List<Integer>> allResults) {

        if (solution.size() == k) {
            allResults.add(new ArrayList<>(solution));
            return;
        }

        if (cur > n) {
            return;
        }

        solution.addLast(cur);
        generateRecursively(cur + 1, n, k, solution, allResults);
        solution.removeLast();

        generateRecursively(cur + 1, n, k, solution, allResults);
    }

    public static void main(String[] args) throws Exception {

        int n = 4;
        int k = 2;
        var allCombinations = combine(n, k);

        for (var singleCombination : allCombinations) {
            System.out.println(singleCombination);
        }

        System.out.println("Combinations done...");
    }
}
