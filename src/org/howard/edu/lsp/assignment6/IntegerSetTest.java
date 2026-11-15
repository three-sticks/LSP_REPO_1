package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * Every test builds its own sets (no shared state) and follows Arrange-Act-Assert.
 */
public class IntegerSetTest {

    /** Helper: builds a new set containing the given values (not a test). */
    private static IntegerSet setOf(int... values) {
        IntegerSet s = new IntegerSet();
        for (int v : values) {
            s.add(v);
        }
        return s;
    }

    // ===== clear() =====

    /** Create a populated set; call clear(); assert that it is empty and its length is zero. */
    @Test
    public void testClearClearsPopulatedSet() {
        IntegerSet s = setOf(1, 2, 3);
        s.clear();
        assertTrue(s.isEmpty());
        assertEquals(0, s.length());
        assertFalse(s.contains(1));
        assertEquals("[]", s.toString());
    }

    /** Clear an already empty set; verify it remains empty. */
    @Test
    public void testClearClearsEmptySet() {
        IntegerSet s = new IntegerSet();
        s.clear();
        assertTrue(s.isEmpty());
        assertEquals(0, s.length());
        assertEquals("[]", s.toString());
    }

    // ===== length() =====

    /** Add repeated and unique integers; assert the number of distinct elements. */
    @Test
    public void testLengthCountsUniqueElements() {
        IntegerSet s = new IntegerSet();
        s.add(5);
        s.add(5);
        s.add(7);
        s.add(9);
        s.add(7);
        assertEquals(3, s.length());
    }

    /** Verify a new empty set has length zero. */
    @Test
    public void testLengthEmptySetLength() {
        assertEquals(0, new IntegerSet().length());
    }

    // ===== equals() =====

    /** Identical elements in different insertion orders are equal. */
    @Test
    public void testEqualsIgnoresInsertionOrder() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 1, 2);
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    /** Equal length but different elements are not equal. */
    @Test
    public void testEqualsDetectsDifferentContents() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(1, 2, 4);
        assertEquals(a.length(), b.length());
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    /** Two separately constructed empty sets compare equal. */
    @Test
    public void testEqualsEmptySetsEqual() {
        IntegerSet a = new IntegerSet();
        IntegerSet b = new IntegerSet();
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    /** A set equals itself and differs from a set of another size. */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(1, 2);
        assertTrue(a.equals(a));
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    // ===== contains() =====

    /** contains() is true for a present element and false for an absent one. */
    @Test
    public void testContainsPresentAndAbsent() {
        IntegerSet s = setOf(10, 20, 30);
        assertTrue(s.contains(20));
        assertFalse(s.contains(25));
    }

    /** An empty set does not contain an arbitrary integer. */
    @Test
    public void testContainsEmptySetContainsNothing() {
        IntegerSet s = new IntegerSet();
        assertFalse(s.contains(0));
        assertFalse(s.contains(42));
    }

    // ===== largest() =====

    /** largest() returns the maximum across negative, zero, and positive values. */
    @Test
    public void testLargestNegativeAndPositiveValues() {
        IntegerSet s = setOf(-10, 0, 7, -3, 4);
        assertEquals(7, s.largest());

        IntegerSet negatives = setOf(-9, -2, -5);
        assertEquals(-2, negatives.largest());
    }

    /** largest() on an empty set throws IllegalStateException. */
    @Test
    public void testLargestEmptySetThrowsException() {
        IntegerSet s = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> s.largest());
    }

    // ===== smallest() =====

    /** smallest() returns the minimum across negative, zero, and positive values. */
    @Test
    public void testSmallestNegativeAndPositiveValues() {
        IntegerSet s = setOf(-10, 0, 7, -3, 4);
        assertEquals(-10, s.smallest());

        IntegerSet positives = setOf(9, 2, 5);
        assertEquals(2, positives.smallest());
    }

    /** smallest() on an empty set throws IllegalStateException. */
    @Test
    public void testSmallestEmptySetThrowsException() {
        IntegerSet s = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> s.smallest());
    }

    // ===== add() =====

    /** Add the same integer repeatedly; verify only one copy exists. */
    @Test
    public void testAddIgnoresDuplicates() {
        IntegerSet s = new IntegerSet();
        s.add(4);
        s.add(4);
        s.add(4);
        assertEquals(1, s.length());
        assertTrue(s.contains(4));
        assertEquals("[4]", s.toString());
    }

    /** Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented. */
    @Test
    public void testAddHandlesIntegerBoundaries() {
        IntegerSet s = new IntegerSet();
        s.add(Integer.MIN_VALUE);
        s.add(Integer.MAX_VALUE);
        s.add(0);
        assertEquals(3, s.length());
        assertTrue(s.contains(Integer.MIN_VALUE));
        assertTrue(s.contains(Integer.MAX_VALUE));
        assertTrue(s.contains(0));
        assertEquals(Integer.MIN_VALUE, s.smallest());
        assertEquals(Integer.MAX_VALUE, s.largest());
    }

    // ===== remove() =====

    /** Remove a present element; verify it is absent and others remain. */
    @Test
    public void testRemoveRemovesExistingElement() {
        IntegerSet s = setOf(1, 2, 3);
        s.remove(2);
        assertFalse(s.contains(2));
        assertTrue(s.contains(1));
        assertTrue(s.contains(3));
        assertEquals(2, s.length());
    }

    /** Remove an absent element; verify the set is unchanged. */
    @Test
    public void testRemoveIgnoresAbsentElement() {
        IntegerSet s = setOf(1, 2, 3);
        s.remove(99);
        assertEquals(3, s.length());
        assertEquals(setOf(1, 2, 3), s);
        assertEquals("[1, 2, 3]", s.toString());
    }

    // ===== union() =====

    /** union() contains all distinct elements from two overlapping sets. */
    @Test
    public void testUnionOverlappingSets() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4, 5);
        IntegerSet result = a.union(b);
        assertEquals(setOf(1, 2, 3, 4, 5), result);
        assertEquals(5, result.length());
    }

    /** union with an empty set and with the same object. */
    @Test
    public void testUnionEmptyAndSameOperand() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        assertEquals(setOf(1, 2, 3), a.union(empty));
        assertEquals(setOf(1, 2, 3), empty.union(a));
        assertEquals(setOf(1, 2, 3), a.union(a));
        assertTrue(empty.union(new IntegerSet()).isEmpty());
    }

    /** Inputs remain unchanged; modifying the result leaves inputs unchanged. */
    @Test
    public void testUnionDoesNotMutateInputs() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4, 5);
        IntegerSet result = a.union(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(3, 4, 5), b);

        result.add(100);
        result.remove(1);
        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(3, 4, 5), b);
    }

    // ===== intersect() =====

    /** Intersection contains exactly the shared elements. */
    @Test
    public void testIntersectOverlappingSets() {
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5, 6);
        IntegerSet result = a.intersect(b);
        assertEquals(setOf(3, 4), result);
        assertEquals(2, result.length());
    }

    /** Disjoint intersection is empty; self-intersection is unchanged. */
    @Test
    public void testIntersectDisjointAndSameOperand() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(7, 8, 9);

        assertTrue(a.intersect(b).isEmpty());
        assertEquals(setOf(1, 2, 3), a.intersect(a));
        assertEquals(setOf(1, 2, 3), a);
    }

    /** Modify the intersection result; both inputs remain unchanged. */
    @Test
    public void testIntersectIndependentResult() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(2, 3, 4);
        IntegerSet result = a.intersect(b);

        assertNotSame(a, result);
        assertNotSame(b, result);

        result.add(99);
        result.remove(2);

        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(2, 3, 4), b);
    }

    // ===== diff() =====

    /** A.diff(B) returns elements in A but not B, and direction matters. */
    @Test
    public void testDiffDirectionMatters() {
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5);

        assertEquals(setOf(1, 2), a.diff(b));
        assertEquals(setOf(5), b.diff(a));
        assertFalse(a.diff(b).equals(b.diff(a)));
    }

    /** Difference with an empty set and difference with itself. */
    @Test
    public void testDiffEmptyAndSameOperand() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        assertEquals(setOf(1, 2, 3), a.diff(empty));
        assertTrue(empty.diff(a).isEmpty());
        assertTrue(a.diff(a).isEmpty());
        assertEquals(setOf(1, 2, 3), a);
    }

    /** Modify the difference result; neither input changes. */
    @Test
    public void testDiffIndependentResult() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4);
        IntegerSet result = a.diff(b);

        assertEquals(setOf(1, 2), result);
        assertNotSame(a, result);
        assertNotSame(b, result);

        result.add(50);
        result.remove(1);

        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(3, 4), b);
    }

    // ===== complement() =====

    /** A.complement(B) returns elements in B but not A. */
    @Test
    public void testComplementReverseDifference() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(2, 3, 4, 5);

        IntegerSet result = a.complement(b);
        assertEquals(setOf(4, 5), result);
        assertEquals(b.diff(a), result);
        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(2, 3, 4, 5), b);
    }

    /** Complement with an empty receiver and with an empty argument. */
    @Test
    public void testComplementEmptyOperands() {
        IntegerSet empty = new IntegerSet();
        IntegerSet b = setOf(1, 2, 3);

        assertEquals(setOf(1, 2, 3), empty.complement(b));
        assertTrue(b.complement(new IntegerSet()).isEmpty());
        assertTrue(empty.complement(new IntegerSet()).isEmpty());
    }

    /** Modify the complement result; neither input changes. */
    @Test
    public void testComplementIndependentResult() {
        IntegerSet a = setOf(1, 2);
        IntegerSet b = setOf(2, 3, 4);
        IntegerSet result = a.complement(b);

        assertEquals(setOf(3, 4), result);
        assertNotSame(a, result);
        assertNotSame(b, result);

        result.add(77);
        result.remove(3);

        assertEquals(setOf(1, 2), a);
        assertEquals(setOf(2, 3, 4), b);
    }

    // ===== isSubsetOf() =====

    /** A proper subset is recognized. */
    @Test
    public void testIsSubsetOfProperSubset() {
        IntegerSet small = setOf(1, 2);
        IntegerSet big = setOf(1, 2, 3, 4);
        assertTrue(small.isSubsetOf(big));
        assertFalse(big.isSubsetOf(small));
    }

    /** A set with an element missing from the other set is not a subset. */
    @Test
    public void testIsSubsetOfNotSubset() {
        IntegerSet a = setOf(1, 2, 9);
        IntegerSet b = setOf(1, 2, 3, 4);
        assertFalse(a.isSubsetOf(b));
    }

    /** Equal sets are subsets of each other. */
    @Test
    public void testIsSubsetOfEqualSets() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 2, 1);
        assertTrue(a.isSubsetOf(b));
        assertTrue(b.isSubsetOf(a));
    }

    /** The empty set is a subset of a nonempty set, but not vice versa. */
    @Test
    public void testIsSubsetOfEmptyCases() {
        IntegerSet empty = new IntegerSet();
        IntegerSet nonEmpty = setOf(1, 2);
        assertTrue(empty.isSubsetOf(nonEmpty));
        assertFalse(nonEmpty.isSubsetOf(empty));
        assertTrue(empty.isSubsetOf(new IntegerSet()));
    }

    // ===== isDisjoint() =====

    /** Disjoint sets return true. */
    @Test
    public void testIsDisjointNoOverlap() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(4, 5, 6);
        assertTrue(a.isDisjoint(b));
        assertTrue(b.isDisjoint(a));
    }

    /** Overlapping sets return false. */
    @Test
    public void testIsDisjointOverlap() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4, 5);
        assertFalse(a.isDisjoint(b));
        assertFalse(b.isDisjoint(a));
    }

    /** Disjointness with an empty set and with the same nonempty object. */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();

        assertTrue(a.isDisjoint(empty));
        assertTrue(empty.isDisjoint(a));
        assertTrue(empty.isDisjoint(new IntegerSet()));
        assertFalse(a.isDisjoint(a));
    }

    // ===== symmetricDiff() =====

    /** Symmetric difference contains elements appearing in exactly one set. */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {
        IntegerSet a = setOf(1, 2, 3, 4);
        IntegerSet b = setOf(3, 4, 5, 6);
        IntegerSet result = a.symmetricDiff(b);
        assertEquals(setOf(1, 2, 5, 6), result);
        assertEquals(setOf(1, 2, 5, 6), b.symmetricDiff(a));
        assertFalse(result.contains(3));
        assertFalse(result.contains(4));
    }

    /** Symmetric difference of identical sets is empty. */
    @Test
    public void testSymmetricDiffIdenticalSets() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(1, 2, 3);
        assertTrue(a.symmetricDiff(b).isEmpty());
        assertTrue(a.symmetricDiff(a).isEmpty());
    }

    /** Behavior with an empty set and with disjoint sets. */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet empty = new IntegerSet();
        IntegerSet c = setOf(7, 8);

        assertEquals(setOf(1, 2, 3), a.symmetricDiff(empty));
        assertEquals(setOf(1, 2, 3), empty.symmetricDiff(a));
        assertEquals(setOf(1, 2, 3, 7, 8), a.symmetricDiff(c));
    }

    /** Modify the result; both input sets remain unchanged. */
    @Test
    public void testSymmetricDiffIndependentResult() {
        IntegerSet a = setOf(1, 2, 3);
        IntegerSet b = setOf(3, 4);
        IntegerSet result = a.symmetricDiff(b);

        assertEquals(setOf(1, 2, 4), result);
        assertNotSame(a, result);
        assertNotSame(b, result);

        result.add(500);
        result.remove(1);

        assertEquals(setOf(1, 2, 3), a);
        assertEquals(setOf(3, 4), b);
    }

    // ===== isEmpty() =====

    /** A newly constructed set is empty. */
    @Test
    public void testIsEmptyNewSet() {
        assertTrue(new IntegerSet().isEmpty());
    }

    /** A set with an element is not empty. */
    @Test
    public void testIsEmptyPopulatedSet() {
        assertFalse(setOf(1).isEmpty());
    }

    /** Clear a populated set and verify it is empty. */
    @Test
    public void testIsEmptyAfterClear() {
        IntegerSet s = setOf(1, 2, 3);
        assertFalse(s.isEmpty());
        s.clear();
        assertTrue(s.isEmpty());
    }

    // ===== toString() =====

    /** Elements appear in ascending numeric order regardless of insertion order. */
    @Test
    public void testToStringAscendingOrder() {
        IntegerSet s = setOf(10, -5, 3, 0, 100, 2);
        assertEquals("[-5, 0, 2, 3, 10, 100]", s.toString());
    }

    /** An empty set formats as []. */
    @Test
    public void testToStringEmptyFormatting() {
        assertEquals("[]", new IntegerSet().toString());
    }

    /** Comma-space formatting, brackets, and duplicate suppression. */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        IntegerSet s = new IntegerSet();
        s.add(3);
        s.add(1);
        s.add(3);
        s.add(2);
        s.add(1);
        assertEquals("[1, 2, 3]", s.toString());

        IntegerSet single = setOf(8, 8);
        assertEquals("[8]", single.toString());
    }
}
