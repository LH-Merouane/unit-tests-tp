package LineCoverageTest;

import org.example.FizzBuzzCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Exo6Test {

    @Test
    void testInvalid() {
        assertThrows(IllegalArgumentException.class, () -> FizzBuzzCorrection.fizzBuzz(0));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzzCorrection.fizzBuzz(15));
    }

    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzzCorrection.fizzBuzz(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzzCorrection.fizzBuzz(5));
    }

    @Test
    void testNumber() {
        assertEquals("7", FizzBuzzCorrection.fizzBuzz(7));
    }
}