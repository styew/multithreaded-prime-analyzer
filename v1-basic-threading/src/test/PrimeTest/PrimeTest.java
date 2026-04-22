package threads;

import PrimeCalculator.PrimeCalculator;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PrimeTest {

    @Test
    void test10Range() {
        PrimeCalculator calc = new PrimeCalculator();
        ArrayList<Integer> primes = calc.calculatePrimes(1, 10);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 3, 5, 7));
        assertEquals(expected, primes);
    }

    @Test
    void testSinglePrime() {
        PrimeCalculator calc = new PrimeCalculator();
        ArrayList<Integer> primes = calc.calculatePrimes(11, 11);

        // 11 é primo
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(11));
        assertEquals(expected, primes);
    }

    @Test
    void testNoPrimes() {
        PrimeCalculator calc = new PrimeCalculator();
        ArrayList<Integer> primes = calc.calculatePrimes(14, 16);

        assertTrue(primes.isEmpty());
    }

    @Test
    void testNegativeRange() {
        PrimeCalculator calc = new PrimeCalculator();
        ArrayList<Integer> primes = calc.calculatePrimes(-5, 2);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2));
        assertEquals(expected, primes);
    }

    @Test
    void testLargeRange() {
        PrimeCalculator calc = new PrimeCalculator();
        ArrayList<Integer> primes = calc.calculatePrimes(90, 100);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(97));
        assertEquals(expected, primes);
    }
}
