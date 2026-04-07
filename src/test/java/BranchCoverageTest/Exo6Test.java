package BranchCoverageTest;

import org.example.FizzBuzzCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo6Test {

    // Branches : n<1, n%15==0, n%3==0, n%5==0, else (return String)

    @Test
    void branch_invalid() {
        assertThrows(IllegalArgumentException.class, () -> FizzBuzzCorrection.fizzBuzz(0));
    }

    @Test
    void branch_fizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzzCorrection.fizzBuzz(15));
    }

    @Test
    void branch_fizz() {
        assertEquals("Fizz", FizzBuzzCorrection.fizzBuzz(9));
    }

    @Test
    void branch_buzz() {
        assertEquals("Buzz", FizzBuzzCorrection.fizzBuzz(10));
    }

    @Test
    void branch_number() {
        assertEquals("2", FizzBuzzCorrection.fizzBuzz(2));
    }
}