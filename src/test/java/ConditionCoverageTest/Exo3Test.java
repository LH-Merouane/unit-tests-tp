package ConditionCoverageTest;

import org.example.BinarySearchCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// ConditionCoverageTest == BranchCoverageTest pour BinarySearch
// (conditions simples, pas de conditions composées)
// Mentionné dans README : les deux critères produisent les mêmes tests.

public class Exo3Test {

    @Test
    void cond_null() {
        assertThrows(NullPointerException.class, () -> BinarySearchCorrection.binarySearch(null, 1));
    }

    @Test
    void cond_whileFalse_immediately() {
        int[] arr = {};
        assertEquals(-1, BinarySearchCorrection.binarySearch(arr, 1));
    }

    @Test
    void cond_midEquals() {
        int[] arr = {5};
        assertEquals(0, BinarySearchCorrection.binarySearch(arr, 5));
    }

    @Test
    void cond_midLessThan() {
        int[] arr = {1, 3, 5, 7};
        assertEquals(3, BinarySearchCorrection.binarySearch(arr, 7));
    }

    @Test
    void cond_midGreaterThan() {
        int[] arr = {1, 3, 5, 7};
        assertEquals(0, BinarySearchCorrection.binarySearch(arr, 1));
    }
}