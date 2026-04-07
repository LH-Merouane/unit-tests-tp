package BranchCoverageTest;

import org.example.PalindromeCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo1Test {

    // Objectif : couvrir toutes les branches
    // Branches : (1) s==null, (2) s!=null, (3) while true, (4) while false,
    //            (5) charAt égaux, (6) charAt différents

    @Test
    void branch_nullInput() {
        assertThrows(NullPointerException.class, () -> PalindromeCorrection.isPalindrome(null));
    }

    @Test
    void branch_emptyString() {
        // while(i<j) faux dès le départ → return true directement
        assertTrue(PalindromeCorrection.isPalindrome(""));
    }

    @Test
    void branch_isPalindrome() {
        // while vrai, charAt égaux → continue jusqu'à return true
        assertTrue(PalindromeCorrection.isPalindrome("level"));
    }

    @Test
    void branch_isNotPalindrome() {
        // while vrai, charAt différents → return false
        assertFalse(PalindromeCorrection.isPalindrome("hello"));
    }

    @Test
    void branch_palindromeWithSpaces() {
        // Couvre le replaceAll avec espaces
        assertTrue(PalindromeCorrection.isPalindrome("Esope reste ici et se repose"));
    }
}