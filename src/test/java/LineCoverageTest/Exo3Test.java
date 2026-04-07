package LineCoverageTest;

import org.example.BinarySearchCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo3Test {

    @Test
    void testNull() {
        assertThrows(NullPointerException.class, () -> BinarySearchCorrection.binarySearch(null, 5));
    }

    @Test
    void testFound() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(2, BinarySearchCorrection.binarySearch(arr, 5));
    }

    @Test
    void testNotFound() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(-1, BinarySearchCorrection.binarySearch(arr, 4));
    }

    @Test
    void testFirstElement() {
        int[] arr = {1, 3, 5};
        assertEquals(0, BinarySearchCorrection.binarySearch(arr, 1));
    }

    @Test
    void testLastElement() {
        int[] arr = {1, 3, 5};
        assertEquals(2, BinarySearchCorrection.binarySearch(arr, 5));
    }
}