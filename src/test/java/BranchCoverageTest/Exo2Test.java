package BranchCoverageTest;

import org.example.AnagramCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo2Test {

    // Branches : s1==null, s2==null, s1.length!=s2.length, boucle for,
    //            count[c]!=0, return true

    @Test
    void branch_s1Null() {
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram(null, "a"));
    }

    @Test
    void branch_s2Null() {
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram("a", null));
    }

    @Test
    void branch_differentLengths() {
        assertFalse(AnagramCorrection.isAnagram("abc", "ab"));
    }

    @Test
    void branch_isAnagram() {
        assertTrue(AnagramCorrection.isAnagram("listen", "silent"));
    }

    @Test
    void branch_notAnagram_sameLength() {
        // count[c] != 0 → return false
        assertFalse(AnagramCorrection.isAnagram("hello", "world"));
    }
}