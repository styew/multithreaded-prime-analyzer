package threads;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

import PrimeCalculator.PrimeCalculator;


/**Class responsible for creating threads using Callable for multitasking returns*/
public class PrimeTask implements Callable<ArrayList<Integer>> {
    private int firstRangeNumber;
    private int endRangeNumber;
    private AtomicInteger counter;

    /**Class constructor**
     * @param firstRangeNumber first number in the sequence
     * @param endRangeNumber last number in the sequence
     * @param counter process monitoring thread counter**/
    public PrimeTask(int firstRangeNumber, int endRangeNumber, AtomicInteger counter) {
        this.firstRangeNumber = firstRangeNumber;
        this.endRangeNumber = endRangeNumber;
        this.counter = counter;
    }

    /**Main method that will create the thread task, calling the method that calculates all prime numbers
     * in the numerical sequence.
     * @return returns all prime numbers found in a list*/
    @Override
    public ArrayList<Integer> call() throws Exception {
        PrimeCalculator  primeCalculator= new PrimeCalculator();
        ArrayList<Integer> primeNumbers = primeCalculator.calculatePrimes(firstRangeNumber, endRangeNumber, counter);


        return primeNumbers;


    }
}
