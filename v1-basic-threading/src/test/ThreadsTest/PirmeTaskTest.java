package threads;

import PrimeCalculator.PrimeCalculator;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PrimeTaskTest {

    @Test
    void testPrimeTaskCall() throws Exception {
        PrimeTask task = new PrimeTask(1, 10);
        ArrayList<Integer> primes = task.call();
        assertEquals(Arrays.asList(2,3,5,7), primes);
    }

}
