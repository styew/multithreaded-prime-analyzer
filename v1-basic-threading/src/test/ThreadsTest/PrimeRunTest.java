package threads;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;

class PrimeRunTest {

    @Test
    void testRunMultiTaskSmallRange() throws InterruptedException, ExecutionException {
        PrimeRun runner = new PrimeRun();
        ArrayList<Integer> primes = runner.runMultiTask(10, 4);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 3, 5, 7));
        assertEquals(expected, primes);
    }

    @Test
    void testRunMultiTaskSinglePrime() throws InterruptedException, ExecutionException {
        PrimeRun runner = new PrimeRun();
        ArrayList<Integer> primes = runner.runMultiTask(10, 1);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2,3,5,7));
        assertEquals(expected, primes);
    }

    @Test
    void testRunMultiTaskNoPrimes() throws InterruptedException, ExecutionException {
        PrimeRun runner = new PrimeRun();
        ArrayList<Integer> primes = runner.runMultiTask(1, 1);

        assertTrue(primes.isEmpty());
    }

    @Test
    void testRunMultiTaskNegativeStart() throws InterruptedException, ExecutionException {
        PrimeRun runner = new PrimeRun();
        ArrayList<Integer> primes = runner.runMultiTask(-1, 1);

        assertTrue(primes.isEmpty());
    }

    @Test
    void testRunMultiTaskBig() throws InterruptedException, ExecutionException {
        PrimeRun runner = new PrimeRun();
        ArrayList<Integer> primes = runner.runMultiTask(100, 3);

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41,
                43, 47, 53, 59, 61, 67, 71,73, 79, 83, 89, 97));
        assertEquals(expected, primes);
    }
}
