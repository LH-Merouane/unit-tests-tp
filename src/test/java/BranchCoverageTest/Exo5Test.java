package BranchCoverageTest;

import org.example.RomanNumeralCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo5Test {

    @Test
    void branch_nTooSmall() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(0));
    }

    @Test
    void branch_nTooLarge() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(4000));
    }

    @Test
    void branch_whileEntered_M() {
        // while(n >= 1000) → entre dans le while
        assertEquals("M", RomanNumeralCorrection.toRoman(1000));
    }

    @Test
    void branch_whileNotEntered_smallSymbols() {
        // passe sur plusieurs symboles sans entrer dans while
        assertEquals("I", RomanNumeralCorrection.toRoman(1));
    }

    @Test
    void branch_subtractiveForm() {
        assertEquals("CM", RomanNumeralCorrection.toRoman(900));
    }

    @Test
    void branch_repeatSymbol() {
        assertEquals("III", RomanNumeralCorrection.toRoman(3));
    }
}