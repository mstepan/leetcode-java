package com.github.mstepan.leetcode.medium;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

public class PeekingIteratorTest {

    @Test
    public void cornerCase() {

        PeekingIterator it = new PeekingIterator(List.of(1, 2, 3, 4).iterator());

        assertTrue(it.hasNext());
        assertEquals(1, it.peek());
        assertEquals(1, it.peek());
        assertEquals(1, it.next());

        assertEquals(2, it.next());

        assertEquals(3, it.peek());
        assertEquals(3, it.peek());
        assertEquals(3, it.next());

        assertTrue(it.hasNext());

        assertEquals(4, it.peek());
        assertTrue(it.hasNext());
        assertEquals(4, it.next());

        assertFalse(it.hasNext());
    }

    @Test
    public void normalCases() {
        PeekingIterator it = new PeekingIterator(List.of(1, 2, 3).iterator());

        assertTrue(it.hasNext());
        assertEquals(1, it.next());

        assertEquals(2, it.peek());
        assertEquals(2, it.peek());
        assertTrue(it.hasNext());
        assertEquals(2, it.next());

        assertTrue(it.hasNext());
        assertEquals(3, it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
        assertThrows(NoSuchElementException.class, it::peek);
    }

    @Test
    public void throwsConcurrentModificationExceptionWhenCollectionModifiedDuringTraversal() {

        List<Integer> originalList = new ArrayList<>(List.of(1, 2, 3));

        PeekingIterator it = new PeekingIterator(originalList.iterator());

        assertTrue(it.hasNext());
        assertEquals(1, it.next());

        originalList.add(777);

        assertThrows(ConcurrentModificationException.class, it::next);
        assertThrows(ConcurrentModificationException.class, it::peek);
    }

    @Test
    public void nullIteratorThrowsException() {
        assertThrows(NullPointerException.class, () -> new PeekingIterator(null));
    }
}
