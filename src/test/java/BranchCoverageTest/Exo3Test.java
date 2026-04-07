package BranchCoverageTest;

import org.example.BinarySearchCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo3Test {

    // Branches : null, while(true/false), array[mid]==element,
    //            array[mid]<element (low=mid+1), array[mid]>element (high=mid-1)

    @Test
    void branch_null() {
        assertThrows(NullPointerException.class, () -> BinarySearchCorrection.binarySearch(null, 5));
    }

    @Test
    void branch_emptyArray_notFound() {
        int[] arr = {};
        assertEquals(-1, BinarySearchCorrection.binarySearch(arr, 5));
    }

    @Test
    void branch_elementFound_mid() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(2, BinarySearchCorrection.binarySearch(arr, 5));
    }

    @Test
    void branch_searchRight() {
        // array[mid] < element → low = mid+1
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(3, BinarySearchCorrection.binarySearch(arr, 7));
    }

    @Test
    void branch_searchLeft() {
        // array[mid] > element → high = mid-1
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, BinarySearchCorrection.binarySearch(arr, 1));
    }

    @Test
    void branch_notFound() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(-1, BinarySearchCorrection.binarySearch(arr, 6));
    }
}