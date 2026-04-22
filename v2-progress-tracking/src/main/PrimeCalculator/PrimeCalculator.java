package PrimeCalculator;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**Class responsible for returning only the prime numbers of a numerical sequence in an array*/
public class PrimeCalculator {

    /**Method that checks which numbers are prime in a numerical sequence
     * @param valueMin smallest numerical value in the sequence
     * @param valueMax largest numerical value in the sequence
     * @param counter thread progress counter
     * @return Returns an array of the prime values found in the sequence*/
    public ArrayList<Integer> calculatePrimes(int valueMin, int valueMax, AtomicInteger counter) {
        // stores prime numbers
        ArrayList<Integer> primeNumberPackage = new ArrayList<>();
        for (int i = valueMin; i < valueMax + 1; i++) {
            counter.incrementAndGet();
            if(checkPrime(i)) {
                primeNumberPackage.add(i);
            }
        }
        return primeNumberPackage;
    }

    private boolean checkPrime(int value) {
        if(value<2){
            return false;
        }
        int sqrValue = (int)Math.sqrt(value);
        for (int i = 2; i <= sqrValue ; i++) {
            if (value % i == 0) {
                return false;
            }
        }
        return true;
    }
}
