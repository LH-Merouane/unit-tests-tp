package ConditionCoverageTest;

import org.example.QuadraticEquation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Note README : ConditionCoverage == BranchCoverage pour QuadraticEquation
// (chaque branche a une seule condition simple)

public class Exo4Test {

    @Test
    void cond_aEqualsZero_true() {
        assertThrows(IllegalArgumentException.class, () -> QuadraticEquation.solve(0, 1, 1));
    }

    @Test
    void cond_aEqualsZero_false_deltaNegative() {
        assertNull(QuadraticEquation.solve(1, 0, 5));
    }

    @Test
    void cond_deltaEqualsZero_true() {
        double[] r = QuadraticEquation.solve(1, 2, 1);
        assertEquals(1, r.length);
    }

    @Test
    void cond_deltaGreaterThanZero() {
        double[] r = QuadraticEquation.solve(1, -3, 2);
        assertEquals(2, r.length);
    }
}