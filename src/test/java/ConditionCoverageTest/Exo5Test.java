package ConditionCoverageTest;

import org.example.RomanNumeralCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Conditions :
// C1: n < 1 → true/false
// C2: n > 3999 → true/false
// C3: i < symbols.length → true/false
// C4: n >= values[i] → true/false

public class Exo5Test {

    @Test
    void cond_nLessThan1_true() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(0));
    }

    @Test
    void cond_nGreaterThan3999_true() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(4000));
    }

    @Test
    void cond_forLoopComplete_whileTrue() {
        // i < length = true plusieurs fois, n >= values[i] = true
        assertEquals("MMIII", RomanNumeralCorrection.toRoman(2003));
    }

    @Test
    void cond_forLoopComplete_whileFalse() {
        // n >= values[i] = false (on skip des symboles)
        assertEquals("V", RomanNumeralCorrection.toRoman(5));
    }

    @Test
    void cond_complexNumber() {
        assertEquals("MCMXCIX", RomanNumeralCorrection.toRoman(1999));
    }
}