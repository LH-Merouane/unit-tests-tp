package LineCoverageTest;

import org.example.AnagramCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo2Test {

    @Test
    void testNullFirst() {
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram(null, "abc"));
    }

    @Test
    void testNullSecond() {
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram("abc", null));
    }

    @Test
    void testDifferentLengths() {
        assertFalse(AnagramCorrection.isAnagram("ab", "abc"));
    }

    @Test
    void testIsAnagram() {
        assertTrue(AnagramCorrection.isAnagram("chien", "niche"));
    }

    @Test
    void testNotAnagram() {
        assertFalse(AnagramCorrection.isAnagram("hello", "world"));
    }
}