package LineCoverageTest;

import org.example.PalindromeCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo1Test {

    // Objectif : exécuter chaque ligne au moins une fois

    @Test
    void testNullThrowsException() {
        // Couvre : if (s == null) + throw
        assertThrows(NullPointerException.class, () -> PalindromeCorrection.isPalindrome(null));
    }

    @Test
    void testSimplePalindrome() {
        // Couvre : toLowerCase, replaceAll, init i/j, while, charAt, i++, j--, return true
        assertTrue(PalindromeCorrection.isPalindrome("kayak"));
    }

    @Test
    void testNotPalindrome() {
        // Couvre : return false dans le while
        assertFalse(PalindromeCorrection.isPalindrome("hello"));
    }
}