
import threads.PrimeRun;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        //Validation
        if(args.length < 2) {
            System.out.println("Java Main need <NumberMax> and <NumberOfThreads>");
            return;
        }

        //armazenando informacoes iniciais
        int numberMax = Integer.parseInt(args[0]);
        int threadsCount = Integer.parseInt(args[1]);

        //Validation
        if(numberMax < 2) {
            System.out.println("Erro: Max Number  >= 2.");
            return;
        }

        if(threadsCount <= 0) {
            System.out.println("Erro: Number of Threads muss > 0.");
            return;
        }

        if(threadsCount > numberMax - 1) {
            System.out.println("Erro: Number of threads cannot be > " + (numberMax - 1));
            return;
        }

        //activating the clock
        long startTime = System.currentTimeMillis();
        //start to run the threads
        PrimeRun primeRunThread = new PrimeRun();
        ArrayList<Integer> allPrimes = primeRunThread.runMultiTask(numberMax, threadsCount);
        //Turning off the clock and keeping track of time
        long endTime = System.currentTimeMillis();
        long elapsed = endTime - startTime;

        if(allPrimes.size() < 20) {
            System.out.println("Time: " + elapsed + " ms");
            System.out.println("Primes : " + allPrimes.subList(0, allPrimes.size()));
            System.out.println("Total of Primes: " + allPrimes.size());
        }else{
            System.out.println("Time: " + elapsed + " ms");
            System.out.println("20 first primes: " + allPrimes.subList(0, Math.min(20, allPrimes.size())));
            System.out.println("20 last primes: " + allPrimes.subList(Math.max(0, allPrimes.size()-20), allPrimes.size()));
            System.out.println("Total number of primes found: " + allPrimes.size());
    }}



}
