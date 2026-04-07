package BranchCoverageTest;

import org.example.QuadraticEquation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo4Test {

    // Branches : a==0, delta<0, delta==0, delta>0

    @Test
    void branch_aIsZero() {
        assertThrows(IllegalArgumentException.class, () -> QuadraticEquation.solve(0, 2, 1));
    }

    @Test
    void branch_deltaPositive_twoRoots() {
        double[] r = QuadraticEquation.solve(1, -5, 6); // delta=1
        assertEquals(3.0, r[0], 1e-9);
        assertEquals(2.0, r[1], 1e-9);
    }

    @Test
    void branch_deltaZero_oneRoot() {
        double[] r = QuadraticEquation.solve(1, -2, 1); // delta=0
        assertEquals(1.0, r[0], 1e-9);
    }

    @Test
    void branch_deltaNegative_noRoot() {
        assertNull(QuadraticEquation.solve(1, 0, 1)); // delta=-4
    }
}