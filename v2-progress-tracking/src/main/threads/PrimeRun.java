package threads;

import divisionIntoThreads.DivisionIntoThreads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/**Class responsible for activating all threads and storing their values at the end of the code in a list*/
public class PrimeRun {
    /**Method responsible for activating threads and dividing tasks**
    * @param numberMax maximum value of the sequence
    * @param threadsCount number of threads
    * @return returns a list with the organized values of the prime numbers found*/
    public ArrayList<Integer> runMultiTask(int numberMax, int threadsCount) throws InterruptedException, ExecutionException {
        //preparation of lists of numerical sequences for the threads
        DivisionIntoThreads divider = new DivisionIntoThreads();
        List<int[]>listOfDivider = divider.taskDivision(numberMax,threadsCount);

        // ExecutorService for managing threads
        ExecutorService executor = Executors.newFixedThreadPool(threadsCount);

        //List to store the threads during execution
        ArrayList<Future<ArrayList<Integer>>> listOfTasks = new ArrayList<>();


        //Activate and start monitoring the threads
        AtomicInteger checkeProgress = new AtomicInteger(0);
        int totalNumbers = numberMax - 1;
        Thread monitor = new Thread(new ProgressThread(checkeProgress, totalNumbers));
        monitor.start();

        //activating the Threadsa
        for(int i = 0; i < threadsCount; i++) {
            int firstNumber = listOfDivider.get(i)[0];
            int secondNumber = listOfDivider.get(i)[1];
            PrimeTask primeTask = new PrimeTask(firstNumber, secondNumber, checkeProgress);
            listOfTasks.add(executor.submit(primeTask));
        }

        //Store values found from the threads in a list.
        ArrayList<Integer> allPrimes = new ArrayList<>();
        for (Future<ArrayList<Integer>> listPrime : listOfTasks) {
            allPrimes.addAll(listPrime.get()); //
        }

        executor.shutdown();

        //organizing the values found in ascending order
        Collections.sort(allPrimes);
        return allPrimes;
    }

}



