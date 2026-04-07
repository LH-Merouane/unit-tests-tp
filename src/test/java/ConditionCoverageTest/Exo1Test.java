package ConditionCoverageTest;

import org.example.PalindromeCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo1Test {

    // Conditions :
    // C1: s == null          → true / false
    // C2: i < j              → true / false
    // C3: charAt(i)!=charAt(j) → true / false

    @Test
    void cond_sIsNull() {                          // C1=true
        assertThrows(NullPointerException.class, () -> PalindromeCorrection.isPalindrome(null));
    }

    @Test
    void cond_sIsNotNull_emptyString() {           // C1=false, C2=false (jamais entré)
        assertTrue(PalindromeCorrection.isPalindrome(""));
    }

    @Test
    void cond_whileTrue_charsEqual() {             // C2=true, C3=false (chars égaux)
        assertTrue(PalindromeCorrection.isPalindrome("aba"));
    }

    @Test
    void cond_whileTrue_charsDifferent() {         // C2=true, C3=true
        assertFalse(PalindromeCorrection.isPalindrome("abc"));
    }

    @Test
    void cond_singleChar() {                       // C2=false (longueur 1)
        assertTrue(PalindromeCorrection.isPalindrome("a"));
    }
}