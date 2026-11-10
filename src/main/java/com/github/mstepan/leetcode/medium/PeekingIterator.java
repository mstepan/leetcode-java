package com.github.mstepan.leetcode.medium;

import java.util.Iterator;
import java.util.Objects;

/**
 * 284. Peeking Iterator
 *
 * <p>https://leetcode.com/problems/peeking-iterator/description
 */
class PeekingIterator implements Iterator<Integer> {

    private final Iterator<Integer> src;
    private Integer lastPeeked;

    public PeekingIterator(Iterator<Integer> srcIt) {
        src =
                Objects.requireNonNull(
                        srcIt, "Can't construct PeekingIterator fromn null 'srcIt' reference");
    }

    public Integer peek() {
        if (lastPeeked == null) {
            lastPeeked = src.next();
        }

        return lastPeeked;
    }

    @Override
    public Integer next() {
        if (lastPeeked == null) {
            return src.next();
        }

        Integer retValue = lastPeeked;
        lastPeeked = null;
        return retValue;
    }

    @Override
    public boolean hasNext() {
        return lastPeeked != null || src.hasNext();
    }
}
