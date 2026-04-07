package LineCoverageTest;

import org.example.RomanNumeralCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo5Test {

    @Test
    void testInvalidTooLow() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(0));
    }

    @Test
    void testInvalidTooHigh() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralCorrection.toRoman(4000));
    }

    @Test
    void testSimple() {
        assertEquals("III", RomanNumeralCorrection.toRoman(3));
    }

    @Test
    void testSubtractive() {
        assertEquals("IV", RomanNumeralCorrection.toRoman(4));
    }

    @Test
    void testLarge() {
        assertEquals("MCMXCIX", RomanNumeralCorrection.toRoman(1999));
    }
}