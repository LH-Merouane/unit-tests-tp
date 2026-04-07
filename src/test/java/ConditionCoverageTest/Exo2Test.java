package ConditionCoverageTest;

import org.example.AnagramCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo2Test {

    // Conditions :
    // C1: s1==null   → true/false
    // C2: s2==null   → true/false
    // C3: s1.length() != s2.length() → true/false
    // C4: i < s1.length() → true/false
    // C5: c != 0 → true/false

    @Test
    void cond_s1IsNull() { // C1=true
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram(null, "a"));
    }

    @Test
    void cond_s2IsNull() { // C1=false, C2=true
        assertThrows(NullPointerException.class, () -> AnagramCorrection.isAnagram("a", null));
    }

    @Test
    void cond_lengthsDiffer() { // C3=true
        assertFalse(AnagramCorrection.isAnagram("abc", "ab"));
    }

    @Test
    void cond_anagram_loopCompletes() { // C3=false, C4=true puis false, C5=false
        assertTrue(AnagramCorrection.isAnagram("abc", "cab"));
    }

    @Test
    void cond_notAnagram_countNonZero() { // C5=true
        assertFalse(AnagramCorrection.isAnagram("aab", "bbc"));
    }
}