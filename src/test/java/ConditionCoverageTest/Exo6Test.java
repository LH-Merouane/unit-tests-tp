package ConditionCoverageTest;

import org.example.FizzBuzzCorrection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Conditions :
// C1: n < 1 → true/false
// C2: n % 15 == 0 → true/false
// C3: n % 3 == 0 → true/false
// C4: n % 5 == 0 → true/false

public class Exo6Test {

    @Test
    void cond_nInvalid_true() {   // C1=true
        assertThrows(IllegalArgumentException.class, () -> FizzBuzzCorrection.fizzBuzz(-1));
    }

    @Test
    void cond_divisibleBy15() {   // C2=true
        assertEquals("FizzBuzz", FizzBuzzCorrection.fizzBuzz(30));
    }

    @Test
    void cond_divisibleBy3Only() { // C2=false, C3=true
        assertEquals("Fizz", FizzBuzzCorrection.fizzBuzz(6));
    }

    @Test
    void cond_divisibleBy5Only() { // C2=false, C3=false, C4=true
        assertEquals("Buzz", FizzBuzzCorrection.fizzBuzz(20));
    }

    @Test
    void cond_notDivisible() {    // C2=false, C3=false, C4=false
        assertEquals("1", FizzBuzzCorrection.fizzBuzz(1));
    }
}