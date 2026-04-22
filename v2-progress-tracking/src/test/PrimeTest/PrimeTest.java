package threads;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class PrimeTaskTest {

    @Test
    void testPrimeTaskSmallRange() throws Exception {
        AtomicInteger counter = new AtomicInteger(0);
        PrimeTask task = new PrimeTask(1, 10, counter);
        ArrayList<Integer> primes = task.call();

        assertEquals(Arrays.asList(2, 3, 5, 7), primes);
        assertEquals(10, counter.get());
    }

    @Test
    void testPrimeTaskBigRange() throws Exception {
        AtomicInteger counter = new AtomicInteger(0);
        PrimeTask task = new PrimeTask(1, 100, counter);
        ArrayList<Integer> primes = task.call();

        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41,
                43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97));

        assertEquals(expected, primes);
        assertEquals(100, counter.get());
    }

    @Test
    //The focus here is to view the counter. Specifically, this class doesn't monitor negative values, but another
    // class does monitor them.
    void testPrimeTaskNegativeRange() throws Exception {
        AtomicInteger counter = new AtomicInteger(0);
        PrimeTask task = new PrimeTask(-5, 1, counter);
        ArrayList<Integer> primes = task.call();

        assertEquals(new ArrayList<>(), primes);
        assertEquals(7, counter.get());
    }

    @Test
    void testPrimeTaskJustOneNumberPrime() throws Exception {
        AtomicInteger counter = new AtomicInteger(0);
        PrimeTask task = new PrimeTask(13, 13, counter);
        ArrayList<Integer> primes = task.call();

        assertEquals(Arrays.asList(13), primes);
        assertEquals(1, counter.get());
    }

}
