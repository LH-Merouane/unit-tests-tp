package LineCoverageTest;

import org.example.QuadraticEquation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo4Test {

    @Test
    void testAIsZero() {
        assertThrows(IllegalArgumentException.class, () -> QuadraticEquation.solve(0, 1, 1));
    }

    @Test
    void testTwoRoots() {
        double[] roots = QuadraticEquation.solve(1, -5, 6);
        assertNotNull(roots);
        assertEquals(2, roots.length);
    }

    @Test
    void testOneRoot() {
        double[] roots = QuadraticEquation.solve(1, -2, 1);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(1.0, roots[0], 1e-9);
    }

    @Test
    void testNoRoot() {
        double[] roots = QuadraticEquation.solve(1, 0, 1);
        assertNull(roots);
    }
}